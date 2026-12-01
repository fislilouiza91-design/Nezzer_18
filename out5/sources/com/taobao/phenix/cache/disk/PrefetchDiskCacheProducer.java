package com.taobao.phenix.cache.disk;

import com.taobao.phenix.entity.EncodedImage;
import com.taobao.phenix.entity.PrefetchImage;
import com.taobao.phenix.intf.Phenix;
import com.taobao.phenix.request.ImageRequest;
import com.taobao.phenix.request.ImageStatistics;
import com.taobao.rxm.common.Releasable;
import com.taobao.rxm.consume.Consumer;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class PrefetchDiskCacheProducer extends BaseDiskCacheProducer<PrefetchImage, EncodedImage> {
    public PrefetchDiskCacheProducer(DiskCacheSupplier diskCacheSupplier) {
        super(1, 1, diskCacheSupplier);
    }

    @Override // com.taobao.rxm.produce.ChainProducer
    public boolean conductResult(Consumer<PrefetchImage, ImageRequest> consumer) {
        ImageRequest context = consumer.getContext();
        context.getStatistics().mReqProcessStart = System.currentTimeMillis();
        if (Phenix.instance().getImageFlowMonitor() != null) {
            Phenix.instance().getImageFlowMonitor().onStart(consumer.getContext().getStatistics());
        }
        if (context.isSkipCache()) {
            return false;
        }
        onConductStart(consumer);
        long cacheLength = getCacheLength(context.getDiskCachePriority(), context.getDiskCacheKey(), context.getDiskCacheCatalog());
        boolean z = cacheLength > 0;
        onConductFinish(consumer, z);
        if (z) {
            context.getStatistics().mRspProcessStart = System.currentTimeMillis();
            context.getStatistics().mRspCbDispatch = System.currentTimeMillis();
            context.getStatistics().mRspDeflateSize = cacheLength;
            PrefetchImage prefetchImage = new PrefetchImage();
            prefetchImage.fromDisk = true;
            prefetchImage.length = cacheLength;
            prefetchImage.url = context.getPath();
            consumer.onNewResult(prefetchImage, true);
        }
        if (z || !context.isOnlyCache()) {
            return z;
        }
        consumer.onFailure(new OnlyCacheFailedException("PrefetchDiskCache"));
        return true;
    }

    @Override // com.taobao.rxm.produce.BaseChainProducer
    public /* bridge */ /* synthetic */ void consumeNewResult(Consumer consumer, boolean z, Releasable releasable) {
        consumeNewResult((Consumer<PrefetchImage, ImageRequest>) consumer, z, (EncodedImage) releasable);
    }

    @Override // com.taobao.rxm.produce.BaseChainProducer, com.taobao.rxm.consume.ChainConsumer
    public /* bridge */ /* synthetic */ void consumeNewResult(Consumer consumer, boolean z, Object obj) {
        consumeNewResult((Consumer<PrefetchImage, ImageRequest>) consumer, z, (EncodedImage) obj);
    }

    public void consumeNewResult(Consumer<PrefetchImage, ImageRequest> consumer, boolean z, EncodedImage encodedImage) {
        ImageRequest context = consumer.getContext();
        ImageStatistics statistics = context.getStatistics();
        statistics.setCompressFormat(encodedImage.getMimeType());
        statistics.setSize(encodedImage.length);
        int iWriteImage = writeImage(context, encodedImage, true);
        if (iWriteImage != 1 && iWriteImage != 2 && iWriteImage != 0) {
            DiskCache priorityDiskCache = getPriorityDiskCache(context.getDiskCachePriority());
            String path = context.getPath();
            if (iWriteImage == 3) {
                consumer.onFailure(new CacheUnavailableException(priorityDiskCache, path));
                return;
            } else {
                consumer.onFailure(new CacheWriteFailedException(priorityDiskCache, path));
                return;
            }
        }
        PrefetchImage prefetchImage = new PrefetchImage();
        prefetchImage.fromDisk = encodedImage.fromDisk;
        prefetchImage.length = encodedImage.length;
        prefetchImage.url = encodedImage.path;
        context.getStatistics().mRspCbDispatch = System.currentTimeMillis();
        consumer.onNewResult(prefetchImage, z);
    }
}
