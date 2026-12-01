package com.taobao.alivfssdk.fresco.cache.disk;

import android.content.Context;
import android.taobao.windvane.jsbridge.api.d;
import androidx.annotation.Nullable;
import androidx.concurrent.futures.a;
import com.lazada.msg.ui.component.translationpanel.i;
import com.taobao.alivfssdk.config.AliVfsConfig;
import com.taobao.alivfssdk.fresco.binaryresource.BinaryResource;
import com.taobao.alivfssdk.fresco.cache.common.CacheErrorLogger;
import com.taobao.alivfssdk.fresco.cache.common.CacheEventListener;
import com.taobao.alivfssdk.fresco.cache.common.CacheKey;
import com.taobao.alivfssdk.fresco.cache.common.MultiCacheKey;
import com.taobao.alivfssdk.fresco.cache.common.NoEncryptionKey;
import com.taobao.alivfssdk.fresco.cache.common.WriterCallback;
import com.taobao.alivfssdk.fresco.common.disk.DiskTrimmable;
import com.taobao.alivfssdk.fresco.common.disk.DiskTrimmableRegistry;
import com.taobao.alivfssdk.fresco.common.internal.VisibleForTesting;
import com.taobao.alivfssdk.fresco.common.statfs.StatFsHelper;
import com.taobao.alivfssdk.fresco.common.util.SecureHashUtil;
import com.taobao.alivfssdk.utils.AVFSCacheLog;
import java.io.File;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import javax.annotation.concurrent.GuardedBy;
import javax.annotation.concurrent.ThreadSafe;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@ThreadSafe
public class DiskStorageCache implements FileCache, DiskTrimmable {
    private static final String SHARED_PREFS_FILENAME_PREFIX = "disk_entries_list";
    public static final int START_OF_VERSIONING = 1;
    private static final String TAG = "DiskStorageCache";
    private static final double TRIMMING_LOWER_BOUND = 0.02d;
    private static final long UNINITIALIZED = -1;
    private final CacheErrorLogger mCacheErrorLogger;
    private final CacheEventListener mCacheEventListener;

    @GuardedBy("mLock")
    private long mCacheSizeLastUpdateTime;
    private long mCacheSizeLimit;
    private final long mCacheSizeLimitMinimum;
    private final CacheStats mCacheStats;
    private long mDefaultCacheSizeLimit;
    private final EntryEvictionComparatorSupplier mEntryEvictionComparatorSupplier;
    private final long mLowDiskSpaceCacheSizeLimit;

    @GuardedBy("mLock")
    @VisibleForTesting
    final Set<String> mResourceIndex;
    private final StatFsHelper mStatFsHelper;
    private final DiskStorage mStorage;
    private static final long FUTURE_TIMESTAMP_THRESHOLD_MS = TimeUnit.HOURS.toMillis(2);
    private static final long FILECACHE_SIZE_UPDATE_PERIOD_MS = TimeUnit.MINUTES.toMillis(30);
    private final CountDownLatch mCountDownLatch = new CountDownLatch(1);
    private final Object mLock = new Object();

    @VisibleForTesting
    public static class CacheStats {
        private boolean mInitialized = false;
        private long mSize = -1;
        private long mCount = -1;

        public synchronized long getCount() {
            return this.mCount;
        }

        public synchronized long getSize() {
            return this.mSize;
        }

        public synchronized void increment(long j, long j2) {
            if (this.mInitialized) {
                this.mSize += j;
                this.mCount += j2;
            }
        }

        public synchronized boolean isInitialized() {
            return this.mInitialized;
        }

        public synchronized void reset() {
            this.mInitialized = false;
            this.mCount = -1L;
            this.mSize = -1L;
        }

        public synchronized void set(long j, long j2) {
            this.mCount = j2;
            this.mSize = j;
            this.mInitialized = true;
        }
    }

    public static class Params {
        public final long mCacheSizeLimitMinimum;
        public final long mDefaultCacheSizeLimit;
        public final long mLowDiskSpaceCacheSizeLimit;

        public Params(long j, long j2, long j3) {
            this.mCacheSizeLimitMinimum = j;
            this.mLowDiskSpaceCacheSizeLimit = j2;
            this.mDefaultCacheSizeLimit = j3;
        }
    }

    public DiskStorageCache(DiskStorage diskStorage, EntryEvictionComparatorSupplier entryEvictionComparatorSupplier, Params params, CacheEventListener cacheEventListener, CacheErrorLogger cacheErrorLogger, @Nullable DiskTrimmableRegistry diskTrimmableRegistry, final Context context, ExecutorService executorService) {
        this.mLowDiskSpaceCacheSizeLimit = params.mLowDiskSpaceCacheSizeLimit;
        long j = params.mDefaultCacheSizeLimit;
        this.mDefaultCacheSizeLimit = j;
        this.mCacheSizeLimit = j;
        this.mStatFsHelper = StatFsHelper.getInstance();
        this.mStorage = diskStorage;
        this.mEntryEvictionComparatorSupplier = entryEvictionComparatorSupplier;
        this.mCacheSizeLastUpdateTime = -1L;
        this.mCacheEventListener = cacheEventListener;
        this.mCacheSizeLimitMinimum = params.mCacheSizeLimitMinimum;
        this.mCacheErrorLogger = cacheErrorLogger;
        this.mCacheStats = new CacheStats();
        if (diskTrimmableRegistry != null) {
            diskTrimmableRegistry.registerDiskTrimmable(this);
        }
        this.mResourceIndex = new HashSet();
        executorService.execute(new Runnable() { // from class: com.taobao.alivfssdk.fresco.cache.disk.DiskStorageCache.1
            @Override // java.lang.Runnable
            public void run() {
                synchronized (DiskStorageCache.this.mLock) {
                    DiskStorageCache.this.maybeUpdateFileCacheSize();
                    DiskStorageCache.maybeDeleteSharedPreferencesFile(context, DiskStorageCache.this.mStorage.getStorageName());
                }
                DiskStorageCache.this.mCountDownLatch.countDown();
            }
        });
    }

    private BinaryResource endInsert(DiskStorage.Inserter inserter, CacheKey cacheKey, String str) throws IOException {
        BinaryResource binaryResourceCommit;
        synchronized (this.mLock) {
            binaryResourceCommit = inserter.commit(cacheKey, cacheKey);
            this.mResourceIndex.add(str);
            this.mCacheStats.increment(binaryResourceCommit.size(), 1L);
        }
        return binaryResourceCommit;
    }

    @GuardedBy("mLock")
    private void evictAboveSize(long j, CacheEventListener.EvictionReason evictionReason) throws IOException {
        try {
            Collection<DiskStorage.Entry> sortedEntries = getSortedEntries(this.mStorage.getEntries());
            long size = this.mCacheStats.getSize();
            long j2 = size - j;
            int i = 0;
            long j3 = 0;
            for (DiskStorage.Entry entry : sortedEntries) {
                if (j3 > j2) {
                    break;
                }
                long jRemove = this.mStorage.remove(entry);
                this.mResourceIndex.remove(entry.getId());
                if (jRemove > 0) {
                    i++;
                    j3 += jRemove;
                    CacheEventListener cacheEventListener = this.mCacheEventListener;
                    if (cacheEventListener != null) {
                        cacheEventListener.onEviction(new SettableCacheEvent().setResourceId(entry.getId()).setEvictionReason(evictionReason).setItemSize(jRemove).setCacheSize(size - j3).setCacheLimit(j));
                    }
                }
            }
            this.mCacheStats.increment(-j3, -i);
            this.mStorage.purgeUnexpectedResources();
        } catch (IOException e) {
            this.mCacheErrorLogger.logError(CacheErrorLogger.CacheErrorCategory.EVICTION, TAG, "evictAboveSize: " + e.getMessage(), e);
            throw e;
        }
    }

    @VisibleForTesting
    public static String getFirstResourceId(CacheKey cacheKey) {
        try {
            if (cacheKey instanceof MultiCacheKey) {
                return secureHashKey(((MultiCacheKey) cacheKey).getCacheKeys().get(0));
            }
            return cacheKey instanceof NoEncryptionKey ? cacheKey.toString() : secureHashKey(cacheKey);
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException(e);
        }
    }

    private static List<String> getResourceIds(CacheKey cacheKey) {
        try {
            ArrayList arrayList = new ArrayList();
            if (!(cacheKey instanceof MultiCacheKey)) {
                if (cacheKey instanceof NoEncryptionKey) {
                    arrayList.add(cacheKey.toString());
                    return arrayList;
                }
                arrayList.add(secureHashKey(cacheKey));
                return arrayList;
            }
            List<CacheKey> cacheKeys = ((MultiCacheKey) cacheKey).getCacheKeys();
            for (int i = 0; i < cacheKeys.size(); i++) {
                arrayList.add(secureHashKey(cacheKeys.get(i)));
            }
            return arrayList;
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException(e);
        }
    }

    private Collection<DiskStorage.Entry> getSortedEntries(Collection<DiskStorage.Entry> collection) {
        if (this.mEntryEvictionComparatorSupplier == null) {
            return collection;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() + FUTURE_TIMESTAMP_THRESHOLD_MS;
        ArrayList arrayList = new ArrayList(collection.size());
        ArrayList arrayList2 = new ArrayList(collection.size());
        for (DiskStorage.Entry entry : collection) {
            if (entry.getTimestamp() > jCurrentTimeMillis) {
                arrayList.add(entry);
            } else {
                arrayList2.add(entry);
            }
        }
        Collections.sort(arrayList2, this.mEntryEvictionComparatorSupplier.get());
        arrayList.addAll(arrayList2);
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void maybeDeleteSharedPreferencesFile(Context context, String str) {
        Context applicationContext = context.getApplicationContext();
        StringBuilder sb = new StringBuilder();
        sb.append(applicationContext.getFilesDir().getParent());
        String str2 = File.separator;
        i.b(sb, str2, "shared_prefs", str2, SHARED_PREFS_FILENAME_PREFIX);
        sb.append(str);
        File file = new File(d.b(sb.toString(), ".xml"));
        try {
            if (file.exists()) {
                file.delete();
            }
        } catch (Exception unused) {
            AVFSCacheLog.e(TAG, "Fail to delete SharedPreference from file system. ");
        }
    }

    private void maybeEvictFilesInCacheDir() throws IOException {
        synchronized (this.mLock) {
            try {
                boolean zMaybeUpdateFileCacheSize = maybeUpdateFileCacheSize();
                updateFileCacheSizeLimit();
                long size = this.mCacheStats.getSize();
                if (size > this.mCacheSizeLimit && !zMaybeUpdateFileCacheSize) {
                    this.mCacheStats.reset();
                    maybeUpdateFileCacheSize();
                }
                if (size > this.mCacheSizeLimit) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    long j = (this.mCacheSizeLimit * 9) / 10;
                    evictAboveSize(j, CacheEventListener.EvictionReason.CACHE_FULL);
                    AVFSCacheLog.d(TAG, "- evictAboveSize: desiredSize=" + j + ", elapsed=" + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @GuardedBy("mLock")
    public boolean maybeUpdateFileCacheSize() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.mCacheStats.isInitialized()) {
            long j = this.mCacheSizeLastUpdateTime;
            if (j != -1 && jCurrentTimeMillis - j <= FILECACHE_SIZE_UPDATE_PERIOD_MS) {
                return false;
            }
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        maybeUpdateFileCacheSizeAndIndex();
        long jCurrentTimeMillis3 = System.currentTimeMillis() - jCurrentTimeMillis2;
        StringBuilder sbA = a.a(jCurrentTimeMillis, "- maybeUpdateFileCacheSizeAndIndex: now=", ", elapsed=");
        sbA.append(jCurrentTimeMillis3);
        sbA.append("ms, thread=");
        sbA.append(Thread.currentThread());
        AVFSCacheLog.d(TAG, sbA.toString());
        this.mCacheSizeLastUpdateTime = jCurrentTimeMillis;
        return true;
    }

    @GuardedBy("mLock")
    private void maybeUpdateFileCacheSizeAndIndex() {
        long j;
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j2 = FUTURE_TIMESTAMP_THRESHOLD_MS + jCurrentTimeMillis;
        Set<String> hashSet = this.mResourceIndex.isEmpty() ? this.mResourceIndex : new HashSet<>();
        try {
            long size = 0;
            boolean z = false;
            long jMax = -1;
            int i = 0;
            int i2 = 0;
            int i3 = 0;
            for (DiskStorage.Entry entry : this.mStorage.getEntries()) {
                i++;
                size += entry.getSize();
                if (entry.getTimestamp() > j2) {
                    i2++;
                    j = jCurrentTimeMillis;
                    int size2 = (int) (((long) i3) + entry.getSize());
                    jMax = Math.max(entry.getTimestamp() - j, jMax);
                    i3 = size2;
                    z = true;
                } else {
                    j = jCurrentTimeMillis;
                    hashSet.add(entry.getId());
                }
                jCurrentTimeMillis = j;
            }
            if (z) {
                this.mCacheErrorLogger.logError(CacheErrorLogger.CacheErrorCategory.READ_INVALID_ENTRY, TAG, "Future timestamp found in " + i2 + " files , with a total size of " + i3 + " bytes, and a maximum time delta of " + jMax + "ms", null);
            }
            long j3 = i;
            if (this.mCacheStats.getCount() == j3 && this.mCacheStats.getSize() == size) {
                return;
            }
            Set<String> set = this.mResourceIndex;
            if (set != hashSet) {
                set.clear();
                this.mResourceIndex.addAll(hashSet);
            }
            this.mCacheStats.set(size, j3);
        } catch (IOException e) {
            this.mCacheErrorLogger.logError(CacheErrorLogger.CacheErrorCategory.GENERIC_IO, TAG, "calcFileCacheSize: " + e.getMessage(), e);
        }
    }

    private static String secureHashKey(CacheKey cacheKey) throws UnsupportedEncodingException {
        return AliVfsConfig.getInstance().useKeyEncryption() ? SecureHashUtil.makeSHA1HashBase64(cacheKey.toString().getBytes("UTF-8")) : cacheKey.toString();
    }

    private DiskStorage.Inserter startInsert(String str, CacheKey cacheKey) throws IOException {
        maybeEvictFilesInCacheDir();
        return this.mStorage.insert(str, cacheKey, cacheKey);
    }

    private void trimBy(double d) {
        synchronized (this.mLock) {
            try {
                this.mCacheStats.reset();
                maybeUpdateFileCacheSize();
                long size = this.mCacheStats.getSize();
                evictAboveSize(size - ((long) (d * size)), CacheEventListener.EvictionReason.CACHE_MANAGER_TRIMMED);
            } catch (IOException e) {
                this.mCacheErrorLogger.logError(CacheErrorLogger.CacheErrorCategory.EVICTION, TAG, "trimBy: " + e.getMessage(), e);
            }
        }
    }

    @GuardedBy("mLock")
    private void updateFileCacheSizeLimit() {
        if (this.mStatFsHelper.testLowDiskSpace(this.mStorage.isExternal() ? StatFsHelper.StorageType.EXTERNAL : StatFsHelper.StorageType.INTERNAL, this.mDefaultCacheSizeLimit - this.mCacheStats.getSize())) {
            this.mCacheSizeLimit = this.mLowDiskSpaceCacheSizeLimit;
        } else {
            this.mCacheSizeLimit = this.mDefaultCacheSizeLimit;
        }
    }

    @VisibleForTesting
    public void awaitIndex() {
        try {
            this.mCountDownLatch.await();
        } catch (InterruptedException unused) {
            AVFSCacheLog.e(TAG, "Memory Index is not ready yet. ");
        }
    }

    @Override // com.taobao.alivfssdk.fresco.cache.disk.FileCache
    public void clearAll() {
        synchronized (this.mLock) {
            try {
                this.mStorage.clearAll();
                this.mResourceIndex.clear();
            } catch (IOException e) {
                this.mCacheErrorLogger.logError(CacheErrorLogger.CacheErrorCategory.EVICTION, TAG, "clearAll: " + e.getMessage(), e);
            }
            this.mCacheStats.reset();
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0083 A[PHI: r9 r10
      0x0083: PHI (r9v5 int) = (r9v3 int), (r9v6 int) binds: [B:11:0x0052, B:13:0x0059] A[DONT_GENERATE, DONT_INLINE]
      0x0083: PHI (r10v3 long) = (r10v1 long), (r10v4 long) binds: [B:11:0x0052, B:13:0x0059] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.taobao.alivfssdk.fresco.cache.disk.FileCache
    public long clearOldEntries(long j) {
        long j2;
        long jMax;
        long j3;
        synchronized (this.mLock) {
            try {
                try {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    Collection<DiskStorage.Entry> entries = this.mStorage.getEntries();
                    long size = this.mCacheStats.getSize();
                    int i = 0;
                    long j4 = 0;
                    jMax = 0;
                    for (DiskStorage.Entry entry : entries) {
                        try {
                            long j5 = jCurrentTimeMillis;
                            long jMax2 = Math.max(1L, Math.abs(jCurrentTimeMillis - entry.getTimestamp()));
                            if (jMax2 >= j) {
                                long jRemove = this.mStorage.remove(entry);
                                this.mResourceIndex.remove(entry.getId());
                                if (jRemove > 0) {
                                    i++;
                                    j4 += jRemove;
                                    CacheEventListener cacheEventListener = this.mCacheEventListener;
                                    if (cacheEventListener != null) {
                                        j3 = size;
                                        cacheEventListener.onEviction(new SettableCacheEvent().setResourceId(entry.getId()).setEvictionReason(CacheEventListener.EvictionReason.CONTENT_STALE).setItemSize(jRemove).setCacheSize(j3 - j4));
                                    } else {
                                        j3 = size;
                                    }
                                } else {
                                    j3 = size;
                                }
                            } else {
                                j3 = size;
                                jMax = Math.max(jMax, jMax2);
                            }
                            jCurrentTimeMillis = j5;
                            size = j3;
                        } catch (IOException e) {
                            e = e;
                            j2 = jMax;
                            this.mCacheErrorLogger.logError(CacheErrorLogger.CacheErrorCategory.EVICTION, TAG, "clearOldEntries: " + e.getMessage(), e);
                            jMax = j2;
                        }
                    }
                    this.mStorage.purgeUnexpectedResources();
                    if (i > 0) {
                        maybeUpdateFileCacheSize();
                        this.mCacheStats.increment(-j4, -i);
                    }
                } catch (IOException e2) {
                    e = e2;
                    j2 = 0;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return jMax;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.mStorage.close();
    }

    @Override // com.taobao.alivfssdk.fresco.cache.disk.FileCache
    public List<String> getCatalogs(CacheKey cacheKey) {
        synchronized (this.mLock) {
            try {
                List<String> resourceIds = getResourceIds(cacheKey);
                if (resourceIds.size() <= 0) {
                    return null;
                }
                return this.mStorage.getCatalogs(resourceIds.get(0));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.taobao.alivfssdk.fresco.cache.disk.FileCache
    public long getCount() {
        return this.mCacheStats.getCount();
    }

    @Override // com.taobao.alivfssdk.fresco.cache.disk.FileCache
    public DiskStorage.DiskDumpInfo getDumpInfo() throws IOException {
        return this.mStorage.getDumpInfo();
    }

    @Override // com.taobao.alivfssdk.fresco.cache.disk.FileCache
    public Collection<DiskStorage.Entry> getEntries() throws IOException {
        return this.mStorage.getEntries();
    }

    @Override // com.taobao.alivfssdk.fresco.cache.disk.FileCache
    public BinaryResource getResource(CacheKey cacheKey) {
        BinaryResource resource;
        AVFSCacheLog.d(TAG, "- getResource: key=" + cacheKey + ", thread=" + Thread.currentThread());
        SettableCacheEvent cacheKey2 = new SettableCacheEvent().setCacheKey(cacheKey);
        try {
            synchronized (this.mLock) {
                try {
                    List<String> resourceIds = getResourceIds(cacheKey);
                    String str = null;
                    resource = null;
                    for (int i = 0; i < resourceIds.size(); i++) {
                        str = resourceIds.get(i);
                        cacheKey2.setResourceId(str);
                        resource = this.mStorage.getResource(str, cacheKey, cacheKey);
                        if (resource != null) {
                            break;
                        }
                    }
                    if (resource == null) {
                        CacheEventListener cacheEventListener = this.mCacheEventListener;
                        if (cacheEventListener != null) {
                            cacheEventListener.onMiss(cacheKey2);
                        }
                        this.mResourceIndex.remove(str);
                    } else {
                        CacheEventListener cacheEventListener2 = this.mCacheEventListener;
                        if (cacheEventListener2 != null) {
                            cacheEventListener2.onHit(cacheKey2);
                        }
                        this.mResourceIndex.add(str);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return resource;
        } catch (IOException e) {
            this.mCacheErrorLogger.logError(CacheErrorLogger.CacheErrorCategory.GENERIC_IO, TAG, "getResource", e);
            cacheKey2.setException(e);
            CacheEventListener cacheEventListener3 = this.mCacheEventListener;
            if (cacheEventListener3 != null) {
                cacheEventListener3.onReadException(cacheKey2);
            }
            return null;
        }
    }

    @Override // com.taobao.alivfssdk.fresco.cache.disk.FileCache
    public long getSize() {
        return this.mCacheStats.getSize();
    }

    @Override // com.taobao.alivfssdk.fresco.cache.disk.FileCache
    public boolean hasKey(CacheKey cacheKey) {
        synchronized (this.mLock) {
            if (hasKeySync(cacheKey)) {
                return true;
            }
            try {
                List<String> resourceIds = getResourceIds(cacheKey);
                for (int i = 0; i < resourceIds.size(); i++) {
                    String str = resourceIds.get(i);
                    if (this.mStorage.contains(str, cacheKey, cacheKey)) {
                        this.mResourceIndex.add(str);
                        return true;
                    }
                }
                return false;
            } catch (IOException unused) {
                return false;
            }
        }
    }

    @Override // com.taobao.alivfssdk.fresco.cache.disk.FileCache
    public boolean hasKeySync(CacheKey cacheKey) {
        synchronized (this.mLock) {
            try {
                List<String> resourceIds = getResourceIds(cacheKey);
                for (int i = 0; i < resourceIds.size(); i++) {
                    if (this.mResourceIndex.contains(resourceIds.get(i))) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.taobao.alivfssdk.fresco.cache.disk.FileCache
    public BinaryResource insert(CacheKey cacheKey, WriterCallback writerCallback) throws IOException {
        String firstResourceId;
        long jCurrentTimeMillis = System.currentTimeMillis();
        SettableCacheEvent cacheKey2 = new SettableCacheEvent().setCacheKey(cacheKey);
        CacheEventListener cacheEventListener = this.mCacheEventListener;
        if (cacheEventListener != null) {
            cacheEventListener.onWriteAttempt(cacheKey2);
        }
        synchronized (this.mLock) {
            firstResourceId = getFirstResourceId(cacheKey);
        }
        cacheKey2.setResourceId(firstResourceId);
        try {
            DiskStorage.Inserter inserterStartInsert = startInsert(firstResourceId, cacheKey);
            try {
                inserterStartInsert.writeData(writerCallback, cacheKey, cacheKey);
                BinaryResource binaryResourceEndInsert = endInsert(inserterStartInsert, cacheKey, firstResourceId);
                cacheKey2.setItemSize(binaryResourceEndInsert.size()).setCacheSize(this.mCacheStats.getSize()).setElapsed(System.currentTimeMillis() - jCurrentTimeMillis);
                CacheEventListener cacheEventListener2 = this.mCacheEventListener;
                if (cacheEventListener2 != null) {
                    cacheEventListener2.onWriteSuccess(cacheKey2);
                }
                if (inserterStartInsert.cleanUp()) {
                    return binaryResourceEndInsert;
                }
                AVFSCacheLog.e(TAG, "Failed to delete temp file");
                return binaryResourceEndInsert;
            } catch (Throwable th) {
                if (!inserterStartInsert.cleanUp()) {
                    AVFSCacheLog.e(TAG, "Failed to delete temp file");
                }
                throw th;
            }
        } catch (IOException e) {
            cacheKey2.setException(e);
            CacheEventListener cacheEventListener3 = this.mCacheEventListener;
            if (cacheEventListener3 != null) {
                cacheEventListener3.onWriteException(cacheKey2);
            }
            AVFSCacheLog.e(TAG, "Failed inserting a file into the cache", e);
            throw e;
        }
    }

    @Override // com.taobao.alivfssdk.fresco.cache.disk.FileCache
    public boolean isEnabled() {
        return this.mStorage.isEnabled();
    }

    @Override // com.taobao.alivfssdk.fresco.cache.disk.FileCache
    public boolean probe(CacheKey cacheKey) throws Throwable {
        String str;
        IOException e;
        String str2 = null;
        try {
            try {
                synchronized (this.mLock) {
                    try {
                        List<String> resourceIds = getResourceIds(cacheKey);
                        int i = 0;
                        while (i < resourceIds.size()) {
                            String str3 = resourceIds.get(i);
                            if (this.mStorage.touch(str3, cacheKey, cacheKey)) {
                                this.mResourceIndex.add(str3);
                                return true;
                            }
                            i++;
                            str2 = str3;
                        }
                        return false;
                    } catch (Throwable th) {
                        str = str2;
                        th = th;
                        try {
                            throw th;
                        } catch (IOException e2) {
                            e = e2;
                            CacheEventListener cacheEventListener = this.mCacheEventListener;
                            if (cacheEventListener != null) {
                                cacheEventListener.onReadException(new SettableCacheEvent().setCacheKey(cacheKey).setResourceId(str).setException(e));
                            }
                            return false;
                        }
                    }
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e3) {
            str = null;
            e = e3;
        }
    }

    @Override // com.taobao.alivfssdk.fresco.cache.disk.FileCache
    public boolean remove(CacheKey cacheKey) {
        synchronized (this.mLock) {
            try {
                List<String> resourceIds = getResourceIds(cacheKey);
                if (resourceIds.size() > 0) {
                    String str = resourceIds.get(0);
                    SettableCacheEvent cacheKey2 = new SettableCacheEvent().setCacheKey(cacheKey);
                    cacheKey2.setResourceId(str);
                    long jRemove = this.mStorage.remove(str, cacheKey);
                    this.mResourceIndex.remove(str);
                    cacheKey2.setItemSize(jRemove).setCacheSize(this.mCacheStats.getSize());
                    CacheEventListener cacheEventListener = this.mCacheEventListener;
                    if (cacheEventListener != null) {
                        cacheEventListener.onRemoveSuccess(cacheKey2);
                    }
                    return jRemove >= 0;
                }
            } catch (IOException e) {
                this.mCacheErrorLogger.logError(CacheErrorLogger.CacheErrorCategory.DELETE_FILE, TAG, "delete: " + e.getMessage(), e);
            }
            return false;
        }
    }

    public void setDefaultCacheSizeLimit(long j) {
        synchronized (this.mLock) {
            this.mDefaultCacheSizeLimit = j;
        }
    }

    @Override // com.taobao.alivfssdk.fresco.common.disk.DiskTrimmable
    public void trimToMinimum() {
        synchronized (this.mLock) {
            try {
                maybeUpdateFileCacheSize();
                long size = this.mCacheStats.getSize();
                long j = this.mCacheSizeLimitMinimum;
                if (j > 0 && size > 0 && size >= j) {
                    double d = 1.0d - (j / size);
                    if (d > TRIMMING_LOWER_BOUND) {
                        trimBy(d);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.taobao.alivfssdk.fresco.common.disk.DiskTrimmable
    public void trimToNothing() {
        clearAll();
    }
}
