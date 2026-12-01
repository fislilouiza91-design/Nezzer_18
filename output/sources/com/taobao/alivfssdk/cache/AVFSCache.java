package com.taobao.alivfssdk.cache;

import androidx.annotation.Nullable;
import com.taobao.alivfsadapter.MonitorCacheEvent;
import com.taobao.alivfssdk.fresco.cache.common.NoOpCacheErrorLogger;
import com.taobao.alivfssdk.fresco.cache.disk.DefaultDiskStorage;
import com.taobao.alivfssdk.fresco.cache.disk.DiskStorageCache;
import com.taobao.alivfssdk.fresco.common.file.FileTree;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import com.taobao.alivfssdk.utils.AVFSCacheLog;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class AVFSCache implements Closeable {
    private static final String TAG = "AVFSCache";
    private ClassLoader mClassLoader;
    private final AVFSCacheConfig mConfig;
    private final File mDir;
    private IAVFSCache mEncryptedSQLiteCache;
    private IAVFSCache mFileCache;
    private final String mModuleName;
    private IAVFSCache mSQLiteCache;

    public AVFSCache(@Nullable File file) {
        this(file == null ? null : file.getName(), file);
    }

    private IAVFSCache createSQLiteCache(boolean z12) {
        return new AVFSDiskCache(this, MonitorCacheEvent.CACHE_SQL, new SQLiteDefaultDiskStorage(this.mDir, 1, z12, NoOpCacheErrorLogger.getInstance()), new DiskStorageCache.Params(0, 0L, this.mConfig.limitSize.longValue()), (int) this.mConfig.sqliteMemMaxSize);
    }

    public void clearAll() {
        try {
            close();
        } catch (IOException e12) {
            AVFSCacheLog.e(TAG, e12, new Object[0]);
        }
        File file = this.mDir;
        if (file != null) {
            FileTree.deleteContents(file);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        IAVFSCache iAVFSCache = this.mFileCache;
        if (iAVFSCache != null) {
            iAVFSCache.close();
            this.mFileCache = null;
        }
        IAVFSCache iAVFSCache2 = this.mSQLiteCache;
        if (iAVFSCache2 != null) {
            iAVFSCache2.close();
            this.mSQLiteCache = null;
        }
        IAVFSCache iAVFSCache3 = this.mEncryptedSQLiteCache;
        if (iAVFSCache3 != null) {
            iAVFSCache3.close();
            this.mEncryptedSQLiteCache = null;
        }
    }

    public void finalize() throws Throwable {
        super.finalize();
    }

    public ClassLoader getClassLoader() {
        return this.mClassLoader;
    }

    public File getDir() {
        return this.mDir;
    }

    public IAVFSCache getFileCache() {
        AVFSCache aVFSCache;
        if (this.mFileCache == null) {
            aVFSCache = this;
            aVFSCache.mFileCache = new AVFSDiskCache(aVFSCache, MonitorCacheEvent.CACHE_FILE, new DefaultDiskStorage(new File(this.mDir, AVFSCacheConstants.AVFS_FIlE_PATH_NAME), 1, NoOpCacheErrorLogger.getInstance()), new DiskStorageCache.Params(0, 0L, this.mConfig.limitSize.longValue()), (int) this.mConfig.fileMemMaxSize);
        } else {
            aVFSCache = this;
        }
        return aVFSCache.mFileCache;
    }

    public String getModuleName() {
        return this.mModuleName;
    }

    public IAVFSCache getSQLiteCache() {
        return getSQLiteCache(false);
    }

    public AVFSCache moduleConfig(AVFSCacheConfig aVFSCacheConfig) {
        this.mConfig.setConfig(aVFSCacheConfig);
        return this;
    }

    public AVFSCache setClassLoader(ClassLoader classLoader) {
        this.mClassLoader = classLoader;
        return this;
    }

    public AVFSCache(@Nullable String str, @Nullable File file) {
        this.mConfig = AVFSCacheConfig.newDefaultConfig();
        this.mModuleName = str;
        this.mDir = file;
        if (file == null) {
            NoOpAVFSCache noOpAVFSCache = NoOpAVFSCache.getInstance();
            this.mEncryptedSQLiteCache = noOpAVFSCache;
            this.mSQLiteCache = noOpAVFSCache;
            this.mFileCache = noOpAVFSCache;
        }
    }

    public IAVFSCache getSQLiteCache(boolean z12) {
        if (z12) {
            if (this.mEncryptedSQLiteCache == null) {
                this.mEncryptedSQLiteCache = createSQLiteCache(z12);
            }
            return this.mEncryptedSQLiteCache;
        }
        if (this.mSQLiteCache == null) {
            this.mSQLiteCache = createSQLiteCache(z12);
        }
        return this.mSQLiteCache;
    }
}
