package com.taobao.phenix.cache.disk;

import com.taobao.phenix.common.UnitedLog;
import com.taobao.phenix.entity.EncodedData;
import com.taobao.phenix.entity.EncodedImage;
import com.taobao.phenix.request.ImageRequest;
import com.taobao.phenix.request.ImageUriInfo;
import com.taobao.rxm.consume.Consumer;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class DiskCacheReader extends BaseDiskCacheProducer<EncodedImage, EncodedImage> {
    public DiskCacheReader(DiskCacheSupplier diskCacheSupplier) {
        super(1, 0, diskCacheSupplier);
    }

    @Override // com.taobao.rxm.produce.ChainProducer
    public boolean conductResult(Consumer<EncodedImage, ImageRequest> consumer) {
        boolean z;
        boolean z2;
        ImageRequest context = consumer.getContext();
        if (context.isSkipCache()) {
            return false;
        }
        onConductStart(consumer);
        ImageUriInfo imageUriInfo = context.getImageUriInfo();
        String diskCacheKey = context.getDiskCacheKey();
        int diskCacheCatalog = context.getDiskCacheCatalog();
        int[] iArr = new int[1];
        iArr[0] = imageUriInfo.containsCdnSize() ? context.getAllowedSizeLevel() : 1;
        EncodedData cacheResult = getCacheResult(context, diskCacheKey, diskCacheCatalog, iArr);
        boolean z3 = cacheResult != null && cacheResult.isAvailable();
        String path = context.getPath();
        boolean z4 = z3 && iArr[0] != 2;
        if (z4 && context.getProgressUpdateStep() > 0) {
            consumer.onProgressUpdate(1.0f);
        }
        context.getStatistics().onDiskCacheLookedUp(z3);
        if (z3 || context.getSecondaryUriInfo() == null) {
            z = true;
            z2 = false;
        } else {
            path = context.getSecondaryUriInfo().getPath();
            String diskCacheKey2 = context.getSecondaryUriInfo().getDiskCacheKey();
            int diskCacheCatalog2 = context.getSecondaryUriInfo().getDiskCacheCatalog();
            iArr[0] = 1;
            EncodedData cacheResult2 = getCacheResult(context, diskCacheKey2, diskCacheCatalog2, iArr);
            boolean z5 = cacheResult2 != null && cacheResult2.isAvailable();
            if (z5) {
                context.disableSecondary();
                z2 = true;
            } else {
                z2 = false;
            }
            context.getStatistics().onDiskCacheLookedUp(z5);
            z = true;
            UnitedLog.d("DiskCache", context, "secondary read result=%B, isLast=false, secondaryKey=%s, secondaryCatalog=%d", Boolean.valueOf(z5), diskCacheKey2, Integer.valueOf(diskCacheCatalog2));
            cacheResult = cacheResult2;
            z3 = z5;
        }
        String str = path;
        onConductFinish(consumer, z4);
        if (z3) {
            if (z4) {
                context.getStatistics().setSize(cacheResult.length);
                context.getStatistics().mRspProcessStart = System.currentTimeMillis();
                context.getStatistics().mRspDeflateSize = cacheResult.length;
            }
            EncodedImage encodedImage = new EncodedImage(cacheResult, str, iArr[0], true, imageUriInfo.getImageExtension());
            encodedImage.isSecondary = z2;
            encodedImage.targetWidth = imageUriInfo.getWidth();
            encodedImage.targetHeight = imageUriInfo.getHeight();
            consumer.onNewResult(encodedImage, z4);
        }
        if (z4 || !context.isOnlyCache()) {
            return z4;
        }
        consumer.onFailure(new OnlyCacheFailedException("DiskCache"));
        return z;
    }
}
