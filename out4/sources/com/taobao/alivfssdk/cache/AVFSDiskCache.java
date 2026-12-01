package com.taobao.alivfssdk.cache;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.taobao.alivfsadapter.AVFSAdapterManager;
import com.taobao.alivfsadapter.AVFSSDKAppMonitor;
import com.taobao.alivfsadapter.MonitorCacheEvent;
import com.taobao.alivfssdk.fresco.binaryresource.BinaryResource;
import com.taobao.alivfssdk.fresco.cache.common.CacheErrorLogger;
import com.taobao.alivfssdk.fresco.cache.common.CacheEvent;
import com.taobao.alivfssdk.fresco.cache.common.CacheEventListener;
import com.taobao.alivfssdk.fresco.cache.common.CacheKey;
import com.taobao.alivfssdk.fresco.cache.common.NoEncryptionKey;
import com.taobao.alivfssdk.fresco.cache.common.PairCacheKey;
import com.taobao.alivfssdk.fresco.cache.common.WriterCallback;
import com.taobao.alivfssdk.fresco.cache.common.WriterCallbacks;
import com.taobao.alivfssdk.fresco.cache.disk.DiskStorage;
import com.taobao.alivfssdk.fresco.cache.disk.DiskStorageCache;
import com.taobao.alivfssdk.fresco.cache.disk.FileCache;
import com.taobao.alivfssdk.utils.AVFSCacheLog;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectOutputStream;
import java.io.ObjectStreamClass;
import java.io.OutputStream;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class AVFSDiskCache extends AVFSBaseCache implements CacheEventListener, CacheErrorLogger {
    private static final String TAG = "AVFSCache";
    private final AVFSCache mCaches;
    private final FileCache mFileCache;
    private LruCache<CacheKey, byte[]> mMemoryCache;
    private final String mType;

    public static class ObjectInputStream extends java.io.ObjectInputStream {
        private final ClassLoader mClassLoader;

        public ObjectInputStream(InputStream inputStream, ClassLoader classLoader) throws IOException {
            super(inputStream);
            this.mClassLoader = classLoader;
        }

        @Override // java.io.ObjectInputStream
        public Class<?> resolveClass(ObjectStreamClass objectStreamClass) throws IOException, ClassNotFoundException {
            try {
                return super.resolveClass(objectStreamClass);
            } catch (ClassNotFoundException unused) {
                return Class.forName(objectStreamClass.getName(), false, this.mClassLoader);
            }
        }
    }

    public AVFSDiskCache(@NonNull AVFSCache aVFSCache, String str, DiskStorage diskStorage, DiskStorageCache.Params params, int i) {
        this.mCaches = aVFSCache;
        this.mType = str;
        this.mFileCache = new DiskStorageCache(diskStorage, null, params, this, this, null, AVFSCacheManager.getInstance().getContext(), Executors.newSingleThreadExecutor(new ThreadFactory() { // from class: com.taobao.alivfssdk.cache.AVFSDiskCache.1
            @Override // java.util.concurrent.ThreadFactory
            public Thread newThread(Runnable runnable) {
                return new Thread(runnable, "AVFSDiskCache #" + AVFSDiskCache.this.mCaches.getModuleName());
            }
        }));
        if (i > 0) {
            this.mMemoryCache = new HotEndLruCache<CacheKey, byte[]>(i, 0.2f) { // from class: com.taobao.alivfssdk.cache.AVFSDiskCache.2
                @Override // com.taobao.alivfssdk.cache.HotEndLruCache
                public int getSize(byte[] bArr) {
                    return bArr.length;
                }
            };
        }
    }

    private void onHitMemoryCache(@NonNull String str, String str2, boolean z) {
        AVFSSDKAppMonitor cacheMonitor = AVFSAdapterManager.getInstance().getCacheMonitor();
        if (cacheMonitor != null) {
            cacheMonitor.hitMemoryCacheForModule(this.mCaches.getModuleName(), z);
        }
    }

    @Override // com.taobao.alivfssdk.cache.IAVFSCache
    public void clearMemCache() {
        LruCache<CacheKey, byte[]> lruCache = this.mMemoryCache;
        if (lruCache != null) {
            lruCache.clear();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        clearMemCache();
        FileCache fileCache = this.mFileCache;
        if (fileCache != null) {
            fileCache.close();
        }
    }

    @Override // com.taobao.alivfssdk.cache.IAVFSCache
    public boolean containObjectForKey(@NonNull String str, int i) {
        return containObjectForKey(str, (String) null, i);
    }

    @Override // com.taobao.alivfssdk.cache.IAVFSCache
    public List<String> extendsKeysForKey(@NonNull String str) {
        PairCacheKey pairCacheKey = new PairCacheKey(str, null);
        System.currentTimeMillis();
        try {
            List<String> catalogs = this.mFileCache.getCatalogs(pairCacheKey);
            System.currentTimeMillis();
            return catalogs;
        } catch (Exception e) {
            AVFSCacheLog.e(TAG, e, new Object[0]);
            return null;
        }
    }

    @NonNull
    public MonitorCacheEvent.Builder getEvenBuilder(String str) {
        return MonitorCacheEvent.newBuilder(this.mCaches.getModuleName(), this.mType, this.mMemoryCache != null).operation(str);
    }

    @Override // com.taobao.alivfssdk.cache.IAVFSCache
    public InputStream inputStreamForKey(@NonNull String str, String str2) {
        if (str == null) {
            return null;
        }
        PairCacheKey pairCacheKey = new PairCacheKey(str, str2);
        System.currentTimeMillis();
        try {
            BinaryResource resource = this.mFileCache.getResource(pairCacheKey);
            System.currentTimeMillis();
            if (resource != null) {
                AVFSCacheLog.d(TAG, "- inputStreamForKey: moduleName=" + this.mCaches.getModuleName() + ", key1=" + str + ", key2=" + str2);
                return resource.openStream();
            }
        } catch (IOException e) {
            AVFSCacheLog.e(TAG, e, new Object[0]);
        }
        return null;
    }

    @Override // com.taobao.alivfssdk.cache.IAVFSCache
    public Set<String> keySet() {
        try {
            Collection<DiskStorage.Entry> entries = this.mFileCache.getEntries();
            HashSet hashSet = new HashSet(entries.size());
            Iterator<DiskStorage.Entry> it = entries.iterator();
            while (it.hasNext()) {
                hashSet.add(it.next().getId());
            }
            return hashSet;
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override // com.taobao.alivfssdk.cache.IAVFSCache
    public long lengthForKey(String str, String str2) {
        if (str == null) {
            return -1L;
        }
        BinaryResource resource = this.mFileCache.getResource(new PairCacheKey(str, str2));
        if (resource != null) {
            return resource.size();
        }
        return -1L;
    }

    @Override // com.taobao.alivfssdk.fresco.cache.common.CacheErrorLogger
    public void logError(CacheErrorLogger.CacheErrorCategory cacheErrorCategory, String str, String str2, @Nullable Throwable th) {
        AVFSCacheLog.e(TAG, th, new Object[0]);
    }

    @Override // com.taobao.alivfssdk.cache.IAVFSCache
    @Nullable
    public <T> T objectForKey(@NonNull String str, String str2) {
        return (T) objectForKey(str, str2, (Class) null);
    }

    @Override // com.taobao.alivfssdk.fresco.cache.common.CacheEventListener
    public boolean onEviction(CacheEvent cacheEvent) {
        return false;
    }

    @Override // com.taobao.alivfssdk.fresco.cache.common.CacheEventListener
    public void onHit(CacheEvent cacheEvent) {
    }

    @Override // com.taobao.alivfssdk.fresco.cache.common.CacheEventListener
    public void onMiss(CacheEvent cacheEvent) {
    }

    @Override // com.taobao.alivfssdk.fresco.cache.common.CacheEventListener
    public void onReadException(CacheEvent cacheEvent) {
        AVFSSDKAppMonitor cacheMonitor = AVFSAdapterManager.getInstance().getCacheMonitor();
        if (cacheMonitor != null) {
            cacheMonitor.writeEvent(getEvenBuilder(MonitorCacheEvent.OPERATION_READ).errorCode(-2).errorMessage(cacheEvent.getException().getMessage()).build());
        }
    }

    @Override // com.taobao.alivfssdk.fresco.cache.common.CacheEventListener
    public void onRemoveSuccess(CacheEvent cacheEvent) {
    }

    @Override // com.taobao.alivfssdk.fresco.cache.common.CacheEventListener
    public void onWriteAttempt(CacheEvent cacheEvent) {
    }

    @Override // com.taobao.alivfssdk.fresco.cache.common.CacheEventListener
    public void onWriteException(CacheEvent cacheEvent) {
        AVFSSDKAppMonitor cacheMonitor = AVFSAdapterManager.getInstance().getCacheMonitor();
        if (cacheMonitor != null) {
            cacheMonitor.writeEvent(getEvenBuilder(MonitorCacheEvent.OPERATION_WRITE).errorCode(-2).errorMessage(cacheEvent.getException().getMessage()).build());
        }
    }

    @Override // com.taobao.alivfssdk.fresco.cache.common.CacheEventListener
    public void onWriteSuccess(CacheEvent cacheEvent) {
        AVFSSDKAppMonitor cacheMonitor = AVFSAdapterManager.getInstance().getCacheMonitor();
        if (cacheMonitor != null) {
            cacheMonitor.writeEvent(getEvenBuilder(MonitorCacheEvent.OPERATION_WRITE).diskTime(cacheEvent.getElapsed()).build());
        }
    }

    @Override // com.taobao.alivfssdk.cache.IAVFSCache
    public boolean removeAllObject() {
        LruCache<CacheKey, byte[]> lruCache = this.mMemoryCache;
        if (lruCache != null) {
            lruCache.clear();
        }
        this.mFileCache.clearAll();
        return true;
    }

    @Override // com.taobao.alivfssdk.cache.IAVFSCache
    public boolean removeObjectForKey(@NonNull String str, int i) {
        return removeObjectForKey(str, (String) null, i);
    }

    @Override // com.taobao.alivfssdk.cache.IAVFSCache
    public boolean setObjectForKey(@NonNull String str, String str2, final Object obj, int i) {
        if (str == null) {
            return false;
        }
        if (obj == null) {
            return removeObjectForKey(str, str2);
        }
        final CacheKey noEncryptionKey = i == 268435456 ? new NoEncryptionKey(str) : new PairCacheKey(str, str2);
        try {
            this.mFileCache.insert(noEncryptionKey, new WriterCallback() { // from class: com.taobao.alivfssdk.cache.AVFSDiskCache.4
                @Override // com.taobao.alivfssdk.fresco.cache.common.WriterCallback
                public OutputStream write(OutputStream outputStream) throws IOException {
                    ObjectOutputStream objectOutputStream = AVFSDiskCache.this.mMemoryCache != null ? new ObjectOutputStream(new BufferedOutputStream(outputStream) { // from class: com.taobao.alivfssdk.cache.AVFSDiskCache.4.1
                        private final ByteArrayOutputStream mByteArrayOutputStream = new ByteArrayOutputStream();

                        @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
                        public void close() throws IOException {
                            AVFSDiskCache.this.mMemoryCache.put(noEncryptionKey, this.mByteArrayOutputStream.toByteArray());
                            super.close();
                        }

                        @Override // java.io.BufferedOutputStream, java.io.FilterOutputStream, java.io.OutputStream
                        public synchronized void write(byte[] bArr, int i2, int i3) throws IOException {
                            this.mByteArrayOutputStream.write(bArr, i2, i3);
                            super.write(bArr, i2, i3);
                        }

                        @Override // java.io.BufferedOutputStream, java.io.FilterOutputStream, java.io.OutputStream
                        public synchronized void write(int i2) throws IOException {
                            this.mByteArrayOutputStream.write(i2);
                            super.write(i2);
                        }
                    }) : new ObjectOutputStream(new BufferedOutputStream(outputStream));
                    objectOutputStream.writeObject(obj);
                    return objectOutputStream;
                }
            });
            return true;
        } catch (Exception e) {
            AVFSCacheLog.e(TAG, e, new Object[0]);
            return false;
        }
    }

    @Override // com.taobao.alivfssdk.cache.IAVFSCache
    public boolean setStreamForKey(@NonNull String str, String str2, @NonNull InputStream inputStream, int i) {
        if (str == null) {
            return false;
        }
        PairCacheKey pairCacheKey = new PairCacheKey(str, str2);
        try {
            System.currentTimeMillis();
            this.mFileCache.insert(pairCacheKey, WriterCallbacks.from(inputStream));
            System.currentTimeMillis();
            return true;
        } catch (Exception e) {
            AVFSCacheLog.e(TAG, e, new Object[0]);
            return false;
        }
    }

    @Override // com.taobao.alivfssdk.cache.IAVFSCache
    public boolean containObjectForKey(@NonNull String str, String str2) {
        return containObjectForKey(str, str2, 0);
    }

    /* JADX WARN: Code duplicated, block: B:103:0x01a5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:108:0x0170 A[EXC_TOP_SPLITTER, PHI: r11 r19
      0x0170: PHI (r11v4 com.taobao.alivfssdk.cache.AVFSDiskCache$ObjectInputStream) = 
      (r11v3 com.taobao.alivfssdk.cache.AVFSDiskCache$ObjectInputStream)
      (r11v5 com.taobao.alivfssdk.cache.AVFSDiskCache$ObjectInputStream)
     binds: [B:80:0x016e, B:87:0x019f] A[DONT_GENERATE, DONT_INLINE]
      0x0170: PHI (r19v5 T) = (r19v4 T), (r19v7 T) binds: [B:80:0x016e, B:87:0x019f] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:0x0150 A[Catch: all -> 0x0058, TryCatch #13 {all -> 0x0058, blocks: (B:23:0x0054, B:32:0x006a, B:34:0x0072, B:36:0x007a, B:38:0x0080, B:54:0x00ad, B:61:0x00c9, B:62:0x00cd, B:63:0x00d1, B:65:0x00e3, B:69:0x00fb, B:70:0x011d, B:72:0x011f, B:73:0x0141, B:76:0x0146, B:78:0x0150, B:79:0x0168, B:83:0x0174, B:85:0x017e, B:86:0x0199), top: B:107:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:85:0x017e A[Catch: all -> 0x0058, TryCatch #13 {all -> 0x0058, blocks: (B:23:0x0054, B:32:0x006a, B:34:0x0072, B:36:0x007a, B:38:0x0080, B:54:0x00ad, B:61:0x00c9, B:62:0x00cd, B:63:0x00d1, B:65:0x00e3, B:69:0x00fb, B:70:0x011d, B:72:0x011f, B:73:0x0141, B:76:0x0146, B:78:0x0150, B:79:0x0168, B:83:0x0174, B:85:0x017e, B:86:0x0199), top: B:107:0x000f }] */
    /* JADX WARN: Not initialized variable reg: 11, insn: 0x0059: MOVE (r8 I:??[OBJECT, ARRAY]) = (r11 I:??[OBJECT, ARRAY]), block:B:25:0x0059 */
    @Override // com.taobao.alivfssdk.cache.IAVFSCache
    public <T> T objectForKey(@NonNull String str, String str2, Class<T> cls, int i) throws Throwable {
        ObjectInputStream objectInputStream;
        T t;
        ObjectInputStream objectInputStream2;
        AVFSSDKAppMonitor cacheMonitor;
        AVFSSDKAppMonitor cacheMonitor2;
        final CacheKey noEncryptionKey;
        boolean z;
        BinaryResource resource;
        byte[] bArr;
        ObjectInputStream objectInputStream3 = null;
        try {
            if (str == null) {
                return null;
            }
            try {
                try {
                    System.currentTimeMillis();
                    if (i == 268435456) {
                        try {
                            noEncryptionKey = new NoEncryptionKey(str);
                        } catch (Throwable th) {
                            th = th;
                            if (objectInputStream3 != null) {
                                try {
                                    objectInputStream3.close();
                                } catch (IOException unused) {
                                }
                            }
                            throw th;
                        }
                    } else {
                        noEncryptionKey = new PairCacheKey(str, str2);
                    }
                    LruCache<CacheKey, byte[]> lruCache = this.mMemoryCache;
                    if (lruCache == null || (bArr = lruCache.get(noEncryptionKey)) == null) {
                        objectInputStream2 = null;
                        z = false;
                    } else {
                        objectInputStream2 = new ObjectInputStream(new ByteArrayInputStream(bArr), this.mCaches.getClassLoader());
                        z = true;
                        try {
                            onHitMemoryCache(str, str2, true);
                        } catch (AVFSException e) {
                            e = e;
                            t = null;
                            cacheMonitor2 = AVFSAdapterManager.getInstance().getCacheMonitor();
                            if (cacheMonitor2 != null) {
                                cacheMonitor2.writeEvent(getEvenBuilder(MonitorCacheEvent.OPERATION_READ).errorCode(e.getErrorCode()).errorMessage(e.getMessage()).build());
                            }
                            AVFSCacheLog.e(TAG, e, new Object[0]);
                            if (objectInputStream2 != null) {
                                try {
                                    objectInputStream2.close();
                                } catch (IOException unused2) {
                                }
                            }
                            return t;
                        } catch (Exception e2) {
                            e = e2;
                            t = null;
                            cacheMonitor = AVFSAdapterManager.getInstance().getCacheMonitor();
                            if (cacheMonitor != null) {
                                cacheMonitor.writeEvent(getEvenBuilder(MonitorCacheEvent.OPERATION_READ).errorCode(-1).errorMessage(e.getMessage()).build());
                            }
                            AVFSCacheLog.e(TAG, e, new Object[0]);
                            if (objectInputStream2 != null) {
                                objectInputStream2.close();
                            }
                            return t;
                        }
                    }
                    if (objectInputStream2 != null || (resource = this.mFileCache.getResource(noEncryptionKey)) == null) {
                        t = null;
                    } else {
                        InputStream inputStreamOpenStream = resource.openStream();
                        if (this.mMemoryCache != null) {
                            t = null;
                            try {
                                ObjectInputStream objectInputStream4 = new ObjectInputStream(new BufferedInputStream(inputStreamOpenStream, (int) resource.size()) { // from class: com.taobao.alivfssdk.cache.AVFSDiskCache.3
                                    @Override // java.io.BufferedInputStream, java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
                                    public void close() throws IOException {
                                        AVFSDiskCache.this.mMemoryCache.put(noEncryptionKey, ((BufferedInputStream) this).buf);
                                        super.close();
                                    }
                                }, this.mCaches.getClassLoader());
                                try {
                                    onHitMemoryCache(str, str2, false);
                                    objectInputStream2 = objectInputStream4;
                                } catch (AVFSException e3) {
                                    e = e3;
                                    objectInputStream2 = objectInputStream4;
                                    cacheMonitor2 = AVFSAdapterManager.getInstance().getCacheMonitor();
                                    if (cacheMonitor2 != null) {
                                        cacheMonitor2.writeEvent(getEvenBuilder(MonitorCacheEvent.OPERATION_READ).errorCode(e.getErrorCode()).errorMessage(e.getMessage()).build());
                                    }
                                    AVFSCacheLog.e(TAG, e, new Object[0]);
                                    if (objectInputStream2 != null) {
                                        objectInputStream2.close();
                                    }
                                    return t;
                                } catch (Exception e4) {
                                    e = e4;
                                    objectInputStream2 = objectInputStream4;
                                    cacheMonitor = AVFSAdapterManager.getInstance().getCacheMonitor();
                                    if (cacheMonitor != null) {
                                        cacheMonitor.writeEvent(getEvenBuilder(MonitorCacheEvent.OPERATION_READ).errorCode(-1).errorMessage(e.getMessage()).build());
                                    }
                                    AVFSCacheLog.e(TAG, e, new Object[0]);
                                    if (objectInputStream2 != null) {
                                        objectInputStream2.close();
                                    }
                                    return t;
                                } catch (Throwable th2) {
                                    th = th2;
                                    objectInputStream3 = objectInputStream4;
                                    if (objectInputStream3 != null) {
                                        objectInputStream3.close();
                                    }
                                    throw th;
                                }
                            } catch (AVFSException e5) {
                                e = e5;
                            } catch (Exception e6) {
                                e = e6;
                            }
                        } else {
                            t = null;
                        }
                        if (objectInputStream2 == null) {
                            objectInputStream2 = new ObjectInputStream(new BufferedInputStream(inputStreamOpenStream), this.mCaches.getClassLoader());
                        }
                    }
                    if (objectInputStream2 == null) {
                        if (objectInputStream2 != null) {
                            try {
                                objectInputStream2.close();
                            } catch (IOException unused3) {
                            }
                        }
                        return t;
                    }
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    try {
                        T t2 = (T) objectInputStream2.readObject();
                        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                        System.currentTimeMillis();
                        AVFSSDKAppMonitor cacheMonitor3 = AVFSAdapterManager.getInstance().getCacheMonitor();
                        if (cacheMonitor3 != null) {
                            cacheMonitor3.writeEvent(getEvenBuilder(MonitorCacheEvent.OPERATION_READ).diskTime(jCurrentTimeMillis2).hitMemory(z).build());
                        }
                        try {
                            objectInputStream2.close();
                        } catch (IOException unused4) {
                        }
                        return t2;
                    } catch (IOException e7) {
                        throw new AVFSException(e7.getMessage() + ", key1=" + str + ", key2=" + str2, e7, -2);
                    } catch (Exception e8) {
                        throw new AVFSException(e8.getMessage() + ", key1=" + str + ", key2=" + str2, e8, -3);
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (AVFSException e9) {
                e = e9;
                t = null;
                objectInputStream2 = null;
            } catch (Exception e10) {
                e = e10;
                t = null;
                objectInputStream2 = null;
            }
        } catch (Throwable th4) {
            th = th4;
            objectInputStream3 = objectInputStream;
        }
    }

    @Override // com.taobao.alivfssdk.cache.IAVFSCache
    public boolean removeObjectForKey(@NonNull String str, String str2) {
        return removeObjectForKey(str, str2, 0);
    }

    @Override // com.taobao.alivfssdk.cache.IAVFSCache
    public boolean containObjectForKey(@NonNull String str, String str2, int i) {
        CacheKey pairCacheKey;
        if (str == null) {
            return false;
        }
        if (i == 268435456) {
            pairCacheKey = new NoEncryptionKey(str);
        } else {
            pairCacheKey = new PairCacheKey(str, str2);
        }
        return this.mFileCache.hasKey(pairCacheKey);
    }

    @Override // com.taobao.alivfssdk.cache.IAVFSCache
    public boolean removeObjectForKey(@NonNull String str, String str2, int i) {
        CacheKey pairCacheKey;
        if (str == null) {
            return false;
        }
        if (i == 268435456) {
            pairCacheKey = new NoEncryptionKey(str);
        } else {
            pairCacheKey = new PairCacheKey(str, str2);
        }
        LruCache<CacheKey, byte[]> lruCache = this.mMemoryCache;
        if (lruCache != null) {
            lruCache.remove(pairCacheKey);
        }
        return this.mFileCache.remove(pairCacheKey);
    }

    @Override // com.taobao.alivfssdk.cache.IAVFSCache
    @Nullable
    public <T> T objectForKey(@NonNull String str, String str2, Class<T> cls) {
        return (T) objectForKey(str, str2, cls, 0);
    }

    @Override // com.taobao.alivfssdk.cache.IAVFSCache
    @Nullable
    public <T> T objectForKey(@NonNull String str, int i) {
        return (T) objectForKey(str, (String) null, (Class) null, i);
    }
}
