package com.taobao.phenix.builder;

import com.taobao.pexode.Pexode;
import com.taobao.phenix.bitmap.BitmapPool;
import com.taobao.phenix.cache.LruCache;
import com.taobao.phenix.cache.memory.CachedRootImage;
import com.taobao.phenix.intf.Phenix;
import com.taobao.tcommon.core.Preconditions;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class BitmapPoolBuilder implements Builder<BitmapPool> {
    private static final int POOL_DIVISION_IN_MEMCACHE = 4;
    private BitmapPool mBitmapPool;
    private boolean mHaveBuilt;
    private Integer mMaxSize;

    public BitmapPoolBuilder maxSize(Integer num) {
        Preconditions.checkState(!this.mHaveBuilt, "BitmapPoolBuilder has been built, not allow maxSize() now");
        this.mMaxSize = num;
        return this;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.taobao.phenix.builder.Builder
    public synchronized BitmapPool build() {
        BitmapPool bitmapPool;
        if (Pexode.isAshmemSupported()) {
            return null;
        }
        if (this.mHaveBuilt && (bitmapPool = this.mBitmapPool) != null) {
            return bitmapPool;
        }
        this.mHaveBuilt = true;
        BitmapPool bitmapPool2 = this.mBitmapPool;
        if (bitmapPool2 == null) {
            LruCache<String, CachedRootImage> lruCacheMemoryCache = Phenix.instance().memCacheBuilder().memoryCache();
            if (lruCacheMemoryCache instanceof BitmapPool) {
                BitmapPool bitmapPool3 = (BitmapPool) lruCacheMemoryCache;
                this.mBitmapPool = bitmapPool3;
                Integer num = this.mMaxSize;
                bitmapPool3.maxPoolSize(num != null ? num.intValue() : lruCacheMemoryCache.maxSize() / 4);
            }
        } else {
            Integer num2 = this.mMaxSize;
            if (num2 != null) {
                bitmapPool2.maxPoolSize(num2.intValue());
            }
        }
        return this.mBitmapPool;
    }

    @Override // com.taobao.phenix.builder.Builder
    public BitmapPoolBuilder with(BitmapPool bitmapPool) {
        Preconditions.checkState(!this.mHaveBuilt, "BitmapPoolBuilder has been built, not allow with() now");
        this.mBitmapPool = bitmapPool;
        return this;
    }
}
