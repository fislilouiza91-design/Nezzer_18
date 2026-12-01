package com.taobao.phenix.loader.network;

import android.text.TextUtils;
import com.taobao.phenix.common.Constant;
import com.taobao.phenix.common.UnitedLog;
import com.taobao.phenix.entity.EncodedData;
import com.taobao.phenix.entity.EncodedImage;
import com.taobao.phenix.entity.ResponseData;
import com.taobao.phenix.loader.StreamResultHandler;
import com.taobao.phenix.request.ImageRequest;
import com.taobao.phenix.request.ImageUriInfo;
import com.taobao.rxm.common.Releasable;
import com.taobao.rxm.consume.Consumer;
import com.taobao.rxm.produce.BaseChainProducer;
import com.taobao.rxm.request.RequestCancelListener;
import com.taobao.rxm.schedule.PairingThrottlingScheduler;
import com.taobao.rxm.schedule.ScheduledAction;
import com.taobao.rxm.schedule.Scheduler;
import com.taobao.tcommon.core.Preconditions;
import java.util.Map;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class NetworkImageProducer extends BaseChainProducer<EncodedImage, ResponseData, ImageRequest> implements RequestCancelListener<ImageRequest> {
    private HttpLoader mHttpLoader;

    public NetworkImageProducer(HttpLoader httpLoader) {
        super(2, 0);
        Preconditions.checkNotNull(httpLoader);
        this.mHttpLoader = httpLoader;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyPairingScheduler(int i) {
        Scheduler consumeScheduler = getConsumeScheduler();
        if (consumeScheduler instanceof PairingThrottlingScheduler) {
            ((PairingThrottlingScheduler) consumeScheduler).completePairActions(i);
        }
    }

    @Override // com.taobao.rxm.produce.ChainProducer
    public boolean conductResult(final Consumer<EncodedImage, ImageRequest> consumer, ScheduledAction scheduledAction) {
        Map<String, String> loaderExtras;
        String str;
        ImageRequest context = consumer.getContext();
        final long id = Thread.currentThread().getId();
        onConductStart(consumer);
        UnitedLog.d("Network", context, "start to connect http resource", new Object[0]);
        context.addLoaderExtra(Constant.INNER_EXTRA_NETWORK_START_TIME, String.valueOf(System.currentTimeMillis()));
        context.registerCancelListener(this);
        if (!TextUtils.isEmpty(context.getStatistics().mFullTraceId)) {
            context.addLoaderExtra("f-traceId", context.getStatistics().mFullTraceId);
        }
        context.setBlockingFuture(this.mHttpLoader.load(context.getPath(), context.getLoaderExtras(), new HttpLoader.FinishCallback() { // from class: com.taobao.phenix.loader.network.NetworkImageProducer.1
            @Override // com.taobao.phenix.loader.network.HttpLoader.FinishCallback
            public void onError(Exception exc) {
                NetworkImageProducer.this.notifyPairingScheduler(((ImageRequest) consumer.getContext()).getId());
                consumer.onFailure(exc);
            }

            @Override // com.taobao.phenix.loader.network.HttpLoader.FinishCallback
            public void onFinished(ResponseData responseData) {
                boolean z = id != Thread.currentThread().getId();
                ImageRequest imageRequest = (ImageRequest) consumer.getContext();
                imageRequest.addLoaderExtra(Constant.INNER_EXTRA_IS_ASYNC_HTTP, Boolean.toString(z));
                if (imageRequest.isCancelled()) {
                    UnitedLog.i("Network", imageRequest, "request is cancelled before consuming response data", new Object[0]);
                    consumer.onCancellation();
                    responseData.release();
                    NetworkImageProducer.this.notifyPairingScheduler(imageRequest.getId());
                    return;
                }
                NetworkImageProducer.this.onConductFinish(consumer, true);
                if (z) {
                    NetworkImageProducer.this.scheduleNewResult(consumer, true, responseData, false);
                } else {
                    NetworkImageProducer.this.consumeNewResult(consumer, true, responseData);
                }
            }
        }));
        if (scheduledAction != null && ((loaderExtras = context.getLoaderExtras()) == null || (str = loaderExtras.get(Constant.INNER_EXTRA_IS_ASYNC_HTTP)) == null || Boolean.valueOf(str).booleanValue())) {
            scheduledAction.notConsumeAction(true);
        }
        return true;
    }

    @Override // com.taobao.rxm.produce.BaseChainProducer
    public /* bridge */ /* synthetic */ void consumeNewResult(Consumer consumer, boolean z, Releasable releasable) {
        consumeNewResult((Consumer<EncodedImage, ImageRequest>) consumer, z, (ResponseData) releasable);
    }

    @Override // com.taobao.rxm.produce.BaseChainProducer, com.taobao.rxm.consume.ChainConsumer
    public /* bridge */ /* synthetic */ void consumeNewResult(Consumer consumer, boolean z, Object obj) {
        consumeNewResult((Consumer<EncodedImage, ImageRequest>) consumer, z, (ResponseData) obj);
    }

    @Override // com.taobao.rxm.request.RequestCancelListener
    public void onCancel(ImageRequest imageRequest) {
        notifyPairingScheduler(imageRequest.getId());
        UnitedLog.d("Network", imageRequest, "received cancellation", new Object[0]);
        Future<?> blockingFuture = imageRequest.getBlockingFuture();
        if (blockingFuture != null) {
            imageRequest.setBlockingFuture(null);
            try {
                blockingFuture.cancel(true);
                UnitedLog.d("Network", imageRequest, "cancelled blocking future(%s), result=%b", blockingFuture, Boolean.valueOf(blockingFuture.isCancelled()));
            } catch (Exception e) {
                UnitedLog.e("Network", imageRequest, "cancel blocking future error=%s", e);
            }
        }
    }

    public void consumeNewResult(Consumer<EncodedImage, ImageRequest> consumer, boolean z, ResponseData responseData) {
        onConsumeStart(consumer, z);
        ImageRequest context = consumer.getContext();
        context.getStatistics().mRspProcessStart = System.currentTimeMillis();
        if (context.isCancelled()) {
            UnitedLog.i("Network", context, "request is cancelled before reading response stream", new Object[0]);
            consumer.onCancellation();
            responseData.release();
            return;
        }
        StreamResultHandler streamResultHandler = new StreamResultHandler(consumer, responseData.length, context.getProgressUpdateStep());
        try {
            EncodedData encodedDataTransformFrom = EncodedData.transformFrom(responseData, streamResultHandler);
            if (streamResultHandler.isCancellationCalled()) {
                return;
            }
            context.getStatistics().setSize(encodedDataTransformFrom.length);
            if (!encodedDataTransformFrom.completed) {
                UnitedLog.e("Network", context, "miss bytes while reading response[type:%d], read=%d, content=%d", Integer.valueOf(responseData.type), Integer.valueOf(streamResultHandler.getReadLength()), Integer.valueOf(streamResultHandler.contentLength));
                consumer.onFailure(new IncompleteResponseException());
            } else {
                context.unregisterCancelListener(this);
                ImageUriInfo imageUriInfo = context.getImageUriInfo();
                onConsumeFinish(consumer, true, z);
                consumer.onNewResult(new EncodedImage(encodedDataTransformFrom, imageUriInfo.getPath(), 1, false, imageUriInfo.getImageExtension()), z);
            }
        } catch (Exception e) {
            UnitedLog.e("Network", context, "transform data from response[type:%d] error, read=%d, content=%d, throwable=%s", Integer.valueOf(responseData.type), Integer.valueOf(streamResultHandler.getReadLength()), Integer.valueOf(streamResultHandler.contentLength), e);
            consumer.onFailure(e);
        }
    }
}
