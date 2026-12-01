package com.taobao.phenix.cache.memory;

import android.graphics.Bitmap;
import com.taobao.phenix.bitmap.BitmapPool;
import com.taobao.phenix.cache.LruCache;
import com.taobao.phenix.common.UnitedLog;
import com.taobao.phenix.entity.DecodedImage;
import com.taobao.phenix.entity.EncodedImage;
import com.taobao.phenix.intf.Phenix;
import com.taobao.phenix.request.ImageRequest;
import com.taobao.phenix.request.ImageUriInfo;
import com.taobao.rxm.common.Releasable;
import com.taobao.rxm.consume.Consumer;
import com.taobao.rxm.produce.BaseChainProducer;
import com.taobao.tcommon.core.Preconditions;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class MemoryCacheProducer extends BaseChainProducer<PassableBitmapDrawable, DecodedImage, ImageRequest> {
    private static final StaticCachedImage.StaticImageRecycleListener STATIC_IMAGE_RECYCLE_LISTENER = new StaticCachedImage.StaticImageRecycleListener() { // from class: com.taobao.phenix.cache.memory.MemoryCacheProducer.1
        @Override // com.taobao.phenix.cache.memory.StaticCachedImage.StaticImageRecycleListener
        public void recycle(StaticCachedImage staticCachedImage) {
            BitmapPool bitmapPoolBuild = Phenix.instance().bitmapPoolBuilder().build();
            if (bitmapPoolBuild != null) {
                bitmapPoolBuild.putIntoPool(staticCachedImage);
            }
        }
    };
    private static final String TAG = "MemoryCache";
    private final LruCache<String, CachedRootImage> mMemoryCache;

    public MemoryCacheProducer(LruCache<String, CachedRootImage> lruCache) {
        super(1, 1);
        Preconditions.checkNotNull(lruCache);
        this.mMemoryCache = lruCache;
    }

    private void createFullTrack(Consumer<PassableBitmapDrawable, ImageRequest> consumer) {
        if (Phenix.instance().getImageFlowMonitor() != null) {
            Phenix.instance().getImageFlowMonitor().onStart(consumer.getContext().getStatistics());
        }
    }

    public static PassableBitmapDrawable getFilteredCache(LruCache<String, CachedRootImage> lruCache, String str, boolean z) {
        CachedRootImage cachedRootImage = lruCache.get(str);
        if (cachedRootImage == null) {
            return null;
        }
        PassableBitmapDrawable passableBitmapDrawableNewDrawableWithRootImage = newDrawableWithRootImage(cachedRootImage, z);
        if (passableBitmapDrawableNewDrawableWithRootImage != null) {
            passableBitmapDrawableNewDrawableWithRootImage.fromMemory(true);
            Bitmap bitmap = passableBitmapDrawableNewDrawableWithRootImage.getBitmap();
            if (bitmap != null && bitmap.isRecycled()) {
                lruCache.remove(str);
                UnitedLog.w(TAG, "remove image(exist cache but bitmap is recycled), key=%s, releasable=%b", str, Boolean.valueOf(z));
                return null;
            }
        }
        return passableBitmapDrawableNewDrawableWithRootImage;
    }

    private static CachedRootImage newCachedRootImage(ImageRequest imageRequest, DecodedImage decodedImage, StaticCachedImage.StaticImageRecycleListener staticImageRecycleListener) {
        ImageUriInfo imageUriInfo = imageRequest.getImageUriInfo();
        return decodedImage.isStaticBitmap() ? new StaticCachedImage(decodedImage.getBitmap(), decodedImage.getBitmapPadding(), imageUriInfo.getMemoryCacheKey(), imageUriInfo.getDiskCacheKey(), imageUriInfo.getDiskCacheCatalog(), imageRequest.getDiskCachePriority()).setStaticImageRecycleListener(staticImageRecycleListener) : new AnimatedCachedImage(decodedImage.getAnimatedImage(), imageUriInfo.getMemoryCacheKey(), imageUriInfo.getDiskCacheKey(), imageUriInfo.getDiskCacheCatalog(), imageRequest.getDiskCachePriority());
    }

    private static PassableBitmapDrawable newDrawableWithRootImage(CachedRootImage cachedRootImage, boolean z) {
        return cachedRootImage.newImageDrawableWith(z, Phenix.instance().applicationContext() != null ? Phenix.instance().applicationContext().getResources() : null);
    }

    @Override // com.taobao.rxm.produce.ChainProducer
    public boolean conductResult(Consumer<PassableBitmapDrawable, ImageRequest> consumer) {
        ImageRequest context = consumer.getContext();
        context.getStatistics().mReqProcessStart = System.currentTimeMillis();
        if (consumer.getContext().isSkipCache()) {
            createFullTrack(consumer);
            return false;
        }
        onConductStart(consumer);
        String memoryCacheKey = context.getMemoryCacheKey();
        boolean zIsReleasableDrawableSpecified = context.isReleasableDrawableSpecified();
        PassableBitmapDrawable filteredCache = getFilteredCache(this.mMemoryCache, memoryCacheKey, zIsReleasableDrawableSpecified);
        boolean z = filteredCache != null;
        UnitedLog.d(TAG, context, "read from memcache, result=%B, key=%s", Boolean.valueOf(z), memoryCacheKey);
        if (!z && context.getSecondaryUriInfo() != null) {
            String memoryCacheKey2 = context.getSecondaryUriInfo().getMemoryCacheKey();
            PassableBitmapDrawable filteredCache2 = getFilteredCache(this.mMemoryCache, memoryCacheKey2, zIsReleasableDrawableSpecified);
            UnitedLog.d(TAG, context, "secondary read from memcache, result=%B, key=%s", Boolean.valueOf(filteredCache2 != null), memoryCacheKey2);
            if (filteredCache2 != null) {
                filteredCache2.fromSecondary(true);
                context.disableSecondary();
            }
            filteredCache = filteredCache2;
        }
        onConductFinish(consumer, z);
        if (filteredCache != null) {
            consumer.onNewResult(filteredCache, z);
            context.getStatistics().onMemCacheLookedUp(true);
        } else {
            context.getStatistics().onMemCacheLookedUp(false);
        }
        if (!z && context.isMemoryOnly()) {
            consumer.onFailure(new MemOnlyFailedException());
            return true;
        }
        if (!z) {
            createFullTrack(consumer);
        }
        return z;
    }

    @Override // com.taobao.rxm.produce.BaseChainProducer
    public /* bridge */ /* synthetic */ void consumeNewResult(Consumer consumer, boolean z, Releasable releasable) {
        consumeNewResult((Consumer<PassableBitmapDrawable, ImageRequest>) consumer, z, (DecodedImage) releasable);
    }

    @Override // com.taobao.rxm.produce.BaseChainProducer, com.taobao.rxm.consume.ChainConsumer
    public /* bridge */ /* synthetic */ void consumeNewResult(Consumer consumer, boolean z, Object obj) {
        consumeNewResult((Consumer<PassableBitmapDrawable, ImageRequest>) consumer, z, (DecodedImage) obj);
    }

    public void consumeNewResult(Consumer<PassableBitmapDrawable, ImageRequest> consumer, boolean z, DecodedImage decodedImage) {
        boolean z2;
        ImageRequest context = consumer.getContext();
        boolean zIsReleasableDrawableSpecified = context.isReleasableDrawableSpecified();
        String memoryCacheKey = context.getMemoryCacheKey();
        CachedRootImage cachedRootImageNewCachedRootImage = null;
        PassableBitmapDrawable filteredCache = context.isSkipCache() ? null : getFilteredCache(this.mMemoryCache, memoryCacheKey, zIsReleasableDrawableSpecified);
        boolean z3 = filteredCache == null;
        if (z3) {
            cachedRootImageNewCachedRootImage = newCachedRootImage(context, decodedImage, STATIC_IMAGE_RECYCLE_LISTENER);
            filteredCache = newDrawableWithRootImage(cachedRootImageNewCachedRootImage, zIsReleasableDrawableSpecified);
            z2 = context.isMultiplexPipeline() && z && decodedImage.needCached();
            EncodedImage encodedImage = decodedImage.getEncodedImage();
            if (encodedImage != null) {
                filteredCache.fromDisk(encodedImage.fromDisk);
                filteredCache.fromSecondary(encodedImage.isSecondary);
                if (!z) {
                    encodedImage.release();
                }
            }
        } else {
            if (context.isMultiplexPipeline()) {
                UnitedLog.i(TAG, context, "found existing cache before new CachedRootImage with pipeline consume result, key=%s", memoryCacheKey);
            }
            z2 = false;
        }
        context.setWorkThreadEndTime(System.currentTimeMillis());
        context.getStatistics().mRspCbDispatch = context.getWorkThreadEndTime();
        consumer.onNewResult(filteredCache, z);
        if (z2) {
            UnitedLog.d(TAG, context, "write into memcache with priority=%d, result=%B, value=%s", Integer.valueOf(context.getMemoryCachePriority()), Boolean.valueOf(this.mMemoryCache.put(context.getMemoryCachePriority(), memoryCacheKey, cachedRootImageNewCachedRootImage)), cachedRootImageNewCachedRootImage);
        } else if (z3 && z && decodedImage.needCached()) {
            UnitedLog.i(TAG, context, "skip to write into memcache cause the request is not pipeline, key=%s", memoryCacheKey);
        }
    }
}
