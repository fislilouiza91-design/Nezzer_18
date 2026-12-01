package com.taobao.phenix.chain;

import android.text.TextUtils;
import androidx.fragment.app.a;
import com.taobao.phenix.cache.memory.MemOnlyFailedException;
import com.taobao.phenix.cache.memory.PassableBitmapDrawable;
import com.taobao.phenix.common.UnitedLog;
import com.taobao.phenix.decode.DecodeException;
import com.taobao.phenix.intf.PhenixCreator;
import com.taobao.phenix.intf.event.FailPhenixEvent;
import com.taobao.phenix.intf.event.IPhenixListener;
import com.taobao.phenix.intf.event.IRetryHandlerOnFailure;
import com.taobao.phenix.intf.event.PhenixEvent;
import com.taobao.phenix.intf.event.ProgressPhenixEvent;
import com.taobao.phenix.intf.event.SuccPhenixEvent;
import com.taobao.phenix.loader.network.HttpCodeResponseException;
import com.taobao.phenix.request.ImageFlowMonitor;
import com.taobao.phenix.request.ImageRequest;
import com.taobao.phenix.request.ImageStatistics;
import com.taobao.phenix.request.ImageUriInfo;
import com.taobao.rxm.consume.BaseConsumer;
import com.taobao.rxm.consume.Consumer;
import com.taobao.rxm.produce.ProducerListener;
import com.taobao.rxm.schedule.Scheduler;
import com.taobao.rxm.schedule.SchedulerSupplier;
import com.taobao.tcommon.log.FLog;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class PhenixLastConsumer extends BaseConsumer<PassableBitmapDrawable, ImageRequest> {
    private static final int MAX_NUM_PICTURE = 80;
    private final PhenixCreator mCreator;
    private final ImageFlowMonitor mImageFlowMonitor;
    private final SchedulerSupplier mSchedulerSupplier;

    public PhenixLastConsumer(ImageRequest imageRequest, PhenixCreator phenixCreator, ImageFlowMonitor imageFlowMonitor, SchedulerSupplier schedulerSupplier, ImageDecodingListener imageDecodingListener) {
        super(imageRequest);
        this.mCreator = phenixCreator;
        this.mImageFlowMonitor = imageFlowMonitor;
        this.mSchedulerSupplier = schedulerSupplier;
        imageRequest.setProducerListener(new PhenixProduceListener(imageRequest, phenixCreator.getMemCacheMissListener(), imageDecodingListener));
    }

    private void statSuccessFlowIfNeed(long j) {
        if (this.mImageFlowMonitor != null) {
            ImageStatistics statistics = getContext().getStatistics();
            statistics.setDetailCost(traverseDetailCost(j, false, true));
            this.mImageFlowMonitor.onSuccess(statistics);
        }
    }

    private Map<String, Integer> traverseDetailCost(long j, boolean z, boolean z2) {
        StringBuilder sbA;
        if (!z && !z2) {
            return null;
        }
        int requestStartTime = (int) (j - getContext().getRequestStartTime());
        int workThreadEndTime = getContext().getWorkThreadEndTime() <= 0 ? 0 : (int) (j - getContext().getWorkThreadEndTime());
        if (z) {
            sbA = a.a(150, "User-Callback: ");
            sbA.append(System.currentTimeMillis() - j);
            sbA.append("\nTotal-Time: ");
            sbA.append(requestStartTime);
            sbA.append("\nWait-Main: ");
            sbA.append(workThreadEndTime);
            sbA.append('\n');
        } else {
            sbA = null;
        }
        HashMap map = z2 ? new HashMap() : null;
        int i = 0;
        for (Map.Entry<String, Long> entry : getContext().getProduceTimeline().entrySet()) {
            String key = entry.getKey();
            int iIntValue = entry.getValue().intValue();
            if (z) {
                sbA.append(key);
                sbA.append(": ");
                if (iIntValue < 0) {
                    sbA.append("Unknown(cause interrupted)");
                } else {
                    sbA.append(iIntValue);
                }
                sbA.append('\n');
            }
            if (iIntValue >= 0) {
                i += iIntValue;
                if (z2) {
                    map.put(key, Integer.valueOf(iIntValue));
                }
            }
        }
        int i2 = i + workThreadEndTime;
        if (requestStartTime < i2) {
            requestStartTime = i2;
        }
        int i3 = (requestStartTime - i) - workThreadEndTime;
        if (z2) {
            map.put(ImageStatistics.KEY_TOTAL_TIME, Integer.valueOf(requestStartTime));
            map.put(ImageStatistics.KEY_SCHEDULE_TIME, Integer.valueOf(i3));
            ImageFlowMonitor imageFlowMonitor = this.mImageFlowMonitor;
            if (imageFlowMonitor != null && this.mSchedulerSupplier != null && i3 >= imageFlowMonitor.getMinimumScheduleTime2StatWaitSize()) {
                map.put(ImageStatistics.KEY_MASTER_WAIT_SIZE, Integer.valueOf(this.mSchedulerSupplier.forCpuBound().getQueueSize()));
                map.put(ImageStatistics.KEY_NETWORK_WAIT_SIZE, Integer.valueOf(this.mSchedulerSupplier.forNetwork().getQueueSize()));
                map.put(ImageStatistics.KEY_DECODE_WAIT_SIZE, Integer.valueOf(this.mSchedulerSupplier.forDecode().getQueueSize()));
            }
            map.put(ImageStatistics.KEY_WAIT_FOR_MAIN, Integer.valueOf(workThreadEndTime));
        }
        if (z) {
            sbA.append("Schedule-Time: ");
            sbA.append(i3);
            UnitedLog.d("PhenixConsumer", getContext(), "Detail-Cost:\n%s\n", sbA.substring(0));
        }
        return map;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0056 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:23:0x0057  */
    private boolean willRetry(ImageRequest imageRequest, Throwable th) {
        String retryUrl;
        if (imageRequest.isRetrying()) {
            return false;
        }
        String path = imageRequest.getImageUriInfo().getPath();
        IRetryHandlerOnFailure retryHandlerOnFailure = this.mCreator.getRetryHandlerOnFailure();
        if (retryHandlerOnFailure != null) {
            retryUrl = retryHandlerOnFailure.getRetryUrl(this.mCreator, th);
            if (TextUtils.isEmpty(retryUrl)) {
            }
            if (TextUtils.isEmpty(retryUrl)) {
                return false;
            }
            imageRequest.resetBeforeRetry(retryUrl);
            UnitedLog.w("PhenixConsumer", imageRequest, "retry to load when received failure=%s, raw=%s", th, path);
            this.mCreator.fetch();
            return true;
        }
        retryUrl = null;
        if (th instanceof DecodeException) {
            DecodeException decodeException = (DecodeException) th;
            ImageUriInfo imageUriInfo = getContext().getImageUriInfo();
            if (decodeException.isDataFromDisk() && DecodeException.DecodedError.UNLINK_SO_ERROR != decodeException.getDecodedError() && !imageUriInfo.isLocalUri()) {
                imageRequest.skipCache();
                retryUrl = path;
            }
        }
        if (TextUtils.isEmpty(retryUrl)) {
            return false;
        }
        imageRequest.resetBeforeRetry(retryUrl);
        UnitedLog.w("PhenixConsumer", imageRequest, "retry to load when received failure=%s, raw=%s", th, path);
        this.mCreator.fetch();
        return true;
    }

    @Override // com.taobao.rxm.consume.BaseConsumer, com.taobao.rxm.consume.Consumer
    public Consumer<PassableBitmapDrawable, ImageRequest> consumeOn(Scheduler scheduler) {
        super.consumeOn(scheduler);
        ProducerListener producerListener = getContext().getProducerListener();
        if (producerListener != null) {
            ((PhenixProduceListener) producerListener).setMemMissScheduler(scheduler);
        }
        return this;
    }

    @Override // com.taobao.rxm.consume.BaseConsumer
    public void onCancellationImpl() {
        String path = getContext().getPath();
        UnitedLog.d("PhenixConsumer", getContext(), "received cancellation, cost=%dms", Long.valueOf(System.currentTimeMillis() - getContext().getRequestStartTime()));
        getContext().getStatistics().mRspCbDispatch = System.currentTimeMillis();
        getContext().getStatistics().mRspCbStart = System.currentTimeMillis();
        if (this.mCreator.getCancelListener() != null) {
            this.mCreator.getCancelListener().onHappen(new PhenixEvent(path, getContext().getPhenixTicket()));
        }
        getContext().getStatistics().mRspCbEnd = System.currentTimeMillis();
        ImageFlowMonitor imageFlowMonitor = this.mImageFlowMonitor;
        if (imageFlowMonitor != null) {
            imageFlowMonitor.onCancel(getContext().getStatistics());
        }
    }

    @Override // com.taobao.rxm.consume.BaseConsumer
    public void onFailureImpl(Throwable th) {
        ImageRequest context = getContext();
        if (willRetry(context, th)) {
            return;
        }
        if (th instanceof MemOnlyFailedException) {
            UnitedLog.d("PhenixConsumer", getContext(), "ignored MemOnlyFailedException(%s)", th);
            return;
        }
        UnitedLog.e("PhenixConsumer", getContext(), "received failure=%s", th);
        if (FLog.isLoggable(3) && th != null) {
            th.printStackTrace();
        }
        getContext().getStatistics().mRspCbStart = System.currentTimeMillis();
        if (this.mCreator.getFailureListener() != null) {
            FailPhenixEvent failPhenixEvent = new FailPhenixEvent(context.getPhenixTicket());
            if (th != null && (th instanceof HttpCodeResponseException)) {
                HttpCodeResponseException httpCodeResponseException = (HttpCodeResponseException) th;
                failPhenixEvent.setHttpCode(httpCodeResponseException.getHttpCode());
                failPhenixEvent.setHttpMessage(httpCodeResponseException.getMessage());
            }
            failPhenixEvent.setResultCode(404);
            failPhenixEvent.setUrl(getContext().getPath());
            this.mCreator.getFailureListener().onHappen(failPhenixEvent);
        }
        getContext().getStatistics().mRspCbEnd = System.currentTimeMillis();
        ImageFlowMonitor imageFlowMonitor = this.mImageFlowMonitor;
        if (imageFlowMonitor != null) {
            imageFlowMonitor.onFail(context.getStatistics(), th);
        }
    }

    @Override // com.taobao.rxm.consume.BaseConsumer
    public void onProgressUpdateImpl(float f) {
        if (this.mCreator.getProgressListener() != null) {
            ProgressPhenixEvent progressPhenixEvent = new ProgressPhenixEvent(getContext().getPhenixTicket(), f);
            progressPhenixEvent.setUrl(getContext().getPath());
            this.mCreator.getProgressListener().onHappen(progressPhenixEvent);
        }
    }

    @Override // com.taobao.rxm.consume.BaseConsumer
    public void onNewResultImpl(PassableBitmapDrawable passableBitmapDrawable, boolean z) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        IPhenixListener<SuccPhenixEvent> successListener = this.mCreator.getSuccessListener();
        UnitedLog.d("PhenixConsumer", getContext(), "received new result=%s, isLast=%b", passableBitmapDrawable, Boolean.valueOf(z));
        getContext().getStatistics().mRspCbStart = System.currentTimeMillis();
        if (successListener != null) {
            SuccPhenixEvent succPhenixEvent = new SuccPhenixEvent(getContext().getPhenixTicket());
            succPhenixEvent.setDrawable(passableBitmapDrawable);
            succPhenixEvent.setUrl(getContext().getPath());
            succPhenixEvent.setImmediate(passableBitmapDrawable.isFromMemory());
            succPhenixEvent.setIntermediate(!z);
            succPhenixEvent.fromDisk(passableBitmapDrawable.isFromDisk());
            succPhenixEvent.fromSecondary(passableBitmapDrawable.isFromSecondary());
            successListener.onHappen(succPhenixEvent);
        }
        getContext().getStatistics().mRspCbEnd = System.currentTimeMillis();
        if (z) {
            statSuccessFlowIfNeed(jCurrentTimeMillis);
        }
    }
}
