package com.taobao.phenix.builder;

import android.app.ActivityManager;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import com.taobao.phenix.cache.LruCache;
import com.taobao.phenix.cache.memory.CachedRootImage;
import com.taobao.phenix.cache.memory.ImageCacheAndPool;
import com.taobao.phenix.common.UnitedLog;
import com.taobao.phenix.intf.Phenix;
import com.taobao.tcommon.core.Preconditions;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class MemCacheBuilder implements Builder<LruCache<String, CachedRootImage>> {
    private static final float DEFAULT_HOT_PERCENT = 0.2f;
    private static final int MAX_MEM_CACHE_SIZE = 36700160;
    private ComponentCallbacks2 mComponentCallbacks;
    private Context mContext;
    private boolean mHaveBuilt;
    private Float mHotPercent;
    private Integer mMaxSize;
    private LruCache<String, CachedRootImage> mMemoryCache;

    private static int getMaxAvailableSize(Context context) {
        int i;
        long jMaxMemory = Runtime.getRuntime().maxMemory();
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        long jMin = Math.min(jMaxMemory, activityManager != null ? activityManager.getMemoryClass() * 1048576 : 0L);
        if (jMin < 33554432) {
            i = 6291456;
        } else {
            i = jMin < 67108864 ? 10485760 : (int) (jMin / 5);
        }
        return Math.min(MAX_MEM_CACHE_SIZE, i);
    }

    private LruCache<String, CachedRootImage> registerComponentCallbacks(final LruCache<String, CachedRootImage> lruCache) {
        ComponentCallbacks2 componentCallbacks2 = new ComponentCallbacks2() { // from class: com.taobao.phenix.builder.MemCacheBuilder.1
            @Override // android.content.ComponentCallbacks
            public void onConfigurationChanged(Configuration configuration) {
            }

            @Override // android.content.ComponentCallbacks
            public void onLowMemory() {
            }

            @Override // android.content.ComponentCallbacks2
            public void onTrimMemory(int i) {
                UnitedLog.d(ImageCacheAndPool.TAG, "ComponentCallbacks2 onTrimMemory, level=%d", Integer.valueOf(i));
                if (i >= 60) {
                    lruCache.clear();
                    UnitedLog.w(ImageCacheAndPool.TAG, "clear all at TRIM_MEMORY_MODERATE", new Object[0]);
                } else if (i >= 40) {
                    int size = lruCache.size() / 2;
                    lruCache.trimTo(size);
                    UnitedLog.w(ImageCacheAndPool.TAG, "trim to size=%d at TRIM_MEMORY_BACKGROUND", Integer.valueOf(size));
                }
            }
        };
        this.mComponentCallbacks = componentCallbacks2;
        this.mContext.registerComponentCallbacks(componentCallbacks2);
        return lruCache;
    }

    public void finalize() {
        try {
            super.finalize();
            ComponentCallbacks2 componentCallbacks2 = this.mComponentCallbacks;
            if (componentCallbacks2 != null) {
                this.mContext.unregisterComponentCallbacks(componentCallbacks2);
            }
        } catch (Throwable unused) {
            if (this.mComponentCallbacks != null) {
                this.mContext.unregisterComponentCallbacks(this.mComponentCallbacks);
            }
        }
    }

    public ComponentCallbacks2 getComponentCallbacks() {
        return this.mComponentCallbacks;
    }

    public MemCacheBuilder hotPercent(Float f) {
        Preconditions.checkState(!this.mHaveBuilt, "MemCacheBuilder has been built, not allow hotPercent() now");
        this.mHotPercent = f;
        return this;
    }

    public MemCacheBuilder maxSize(Integer num) {
        Preconditions.checkState(!this.mHaveBuilt, "MemCacheBuilder has been built, not allow maxSize() now");
        this.mMaxSize = num;
        return this;
    }

    public LruCache<String, CachedRootImage> memoryCache() {
        return this.mMemoryCache;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.taobao.phenix.builder.Builder
    public synchronized LruCache<String, CachedRootImage> build() {
        if (this.mHaveBuilt) {
            return this.mMemoryCache;
        }
        Context contextApplicationContext = Phenix.instance().applicationContext();
        this.mContext = contextApplicationContext;
        Preconditions.checkNotNull(contextApplicationContext, "Phenix.with(Context) hasn't been called before MemCacheBuilder building");
        this.mHaveBuilt = true;
        LruCache<String, CachedRootImage> lruCache = this.mMemoryCache;
        if (lruCache == null) {
            if (this.mMaxSize == null) {
                this.mMaxSize = Integer.valueOf(getMaxAvailableSize(this.mContext));
            }
            if (this.mHotPercent == null) {
                this.mHotPercent = Float.valueOf(DEFAULT_HOT_PERCENT);
            }
            ImageCacheAndPool imageCacheAndPool = new ImageCacheAndPool(this.mMaxSize.intValue(), this.mHotPercent.floatValue());
            this.mMemoryCache = imageCacheAndPool;
            return registerComponentCallbacks(imageCacheAndPool);
        }
        int iMaxSize = lruCache.maxSize();
        float fHotPercent = this.mMemoryCache.hotPercent();
        Integer num = this.mMaxSize;
        int iIntValue = num != null ? num.intValue() : iMaxSize;
        Float f = this.mHotPercent;
        float fFloatValue = f != null ? f.floatValue() : fHotPercent;
        if (iMaxSize != iIntValue || Math.abs(fHotPercent - fFloatValue) >= 1.0E-4d) {
            this.mMemoryCache.resize(iIntValue, fFloatValue);
        }
        return registerComponentCallbacks(this.mMemoryCache);
    }

    @Override // com.taobao.phenix.builder.Builder
    public MemCacheBuilder with(LruCache<String, CachedRootImage> lruCache) {
        Preconditions.checkState(!this.mHaveBuilt, "MemCacheBuilder has been built, not allow with() now");
        Preconditions.checkNotNull(lruCache);
        this.mMemoryCache = lruCache;
        return this;
    }
}
