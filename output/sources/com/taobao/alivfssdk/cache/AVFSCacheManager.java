package com.taobao.alivfssdk.cache;

import android.app.Application;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.collection.f;
import com.taobao.alivfsadapter.AVFSAdapterManager;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import com.taobao.alivfssdk.utils.AVFSCacheLog;
import com.taobao.alivfssdk.utils.IoUtils;
import java.io.File;
import java.io.IOException;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class AVFSCacheManager {
    private static final int AVFS_MAX_CACHE_NUMBER = 5;
    private static final String TAG = "AVFSCacheManager";
    private static volatile AVFSCacheManager sInstance;
    private final f<String, AVFSCache> mCaches;
    private final ConcurrentHashMap<String, AVFSCacheConfig> mConfigs = new ConcurrentHashMap<>();
    private final Context mContext;

    public AVFSCacheManager() {
        Application application = AVFSAdapterManager.getInstance().getApplication();
        Context applicationContext = application.getApplicationContext();
        if (applicationContext == null) {
            this.mContext = application;
        } else {
            this.mContext = applicationContext;
        }
        this.mCaches = new f<String, AVFSCache>(5) { // from class: com.taobao.alivfssdk.cache.AVFSCacheManager.1
            @Override // androidx.collection.f
            public void entryRemoved(boolean z12, String str, AVFSCache aVFSCache, AVFSCache aVFSCache2) {
            }
        };
    }

    @NonNull
    private AVFSCache createCache(File file, String str) {
        AVFSCache aVFSCache;
        synchronized (this.mCaches) {
            try {
                aVFSCache = this.mCaches.get(str);
                if (aVFSCache == null) {
                    aVFSCache = new AVFSCache(str, file == null ? null : new File(file, str));
                    AVFSCacheConfig aVFSCacheConfig = this.mConfigs.get(str);
                    if (aVFSCacheConfig != null) {
                        aVFSCache.moduleConfig(aVFSCacheConfig);
                    }
                    this.mCaches.put(str, aVFSCache);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return aVFSCache;
    }

    public static AVFSCacheManager getInstance() {
        if (sInstance == null) {
            synchronized (AVFSCacheManager.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new AVFSCacheManager();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return sInstance;
    }

    @Nullable
    public AVFSCache cacheForModule(@NonNull String str) {
        File rootDir;
        if (str == null) {
            throw new IllegalArgumentException("moduleName cannot be null");
        }
        try {
            rootDir = getRootDir();
        } catch (IOException e12) {
            AVFSCacheLog.e(TAG, e12, new Object[0]);
            rootDir = null;
        }
        return createCache(rootDir, str);
    }

    public AVFSCache defaultCache() {
        return cacheForModule(AVFSCacheConstants.AVFS_DEFAULT_MODULE_NAME);
    }

    public f<String, AVFSCache> getCaches() {
        return this.mCaches;
    }

    public Context getContext() {
        return this.mContext;
    }

    public File getRootDir() throws IOException {
        try {
            return getRootDir(true);
        } catch (IOException e12) {
            AVFSCacheLog.e(TAG, e12, new Object[0]);
            return getRootDir(false);
        }
    }

    public void putConfigs(@NonNull Map<? extends String, ? extends AVFSCacheConfig> map) {
        this.mConfigs.putAll(map);
    }

    public void removeCacheForModule(@NonNull String str) {
        if (str == null) {
            throw new IllegalArgumentException("moduleName cannot be null");
        }
        synchronized (this.mCaches) {
            try {
                AVFSCache aVFSCacheRemove = this.mCaches.remove(str);
                if (aVFSCacheRemove == null) {
                    return;
                }
                aVFSCacheRemove.clearAll();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public File getRootDir(boolean z12) throws IOException {
        if (z12) {
            try {
                File externalFilesDir = this.mContext.getExternalFilesDir("AVFSCache");
                if (externalFilesDir != null) {
                    return externalFilesDir;
                }
                throw new IOException("Couldn't create directory AVFSCache");
            } catch (Exception e12) {
                throw new IOException(e12);
            }
        }
        File file = new File(this.mContext.getFilesDir(), "AVFSCache");
        IoUtils.ensureDirectory(file);
        return file;
    }

    @NonNull
    public AVFSCache cacheForModule(@NonNull String str, boolean z12) {
        File rootDir;
        if (str != null) {
            try {
                rootDir = getRootDir(z12);
            } catch (IOException e12) {
                AVFSCacheLog.e(TAG, e12, new Object[0]);
                rootDir = null;
            }
            return createCache(rootDir, str);
        }
        throw new IllegalArgumentException("moduleName cannot be null");
    }
}
