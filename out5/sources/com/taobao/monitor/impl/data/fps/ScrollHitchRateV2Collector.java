package com.taobao.monitor.impl.data.fps;

import android.app.Activity;
import android.os.Build;
import android.view.Choreographer;
import android.view.FrameMetrics;
import android.view.ViewConfiguration;
import android.view.ViewTreeObserver;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import com.taobao.application.common.impl.ApmImpl;
import com.taobao.monitor.impl.common.APMContext;
import com.taobao.monitor.impl.common.DynamicConstants;
import com.taobao.monitor.impl.data.windowevent.WindowCallbackCollector;
import com.taobao.monitor.impl.data.windowevent.WindowCallbackProxy;
import com.taobao.monitor.impl.processor.custom.Page;
import com.taobao.monitor.impl.trace.DispatcherManager;
import com.taobao.monitor.impl.trace.IDispatcher;
import com.taobao.monitor.impl.trace.ScrollHitchRateV2Dispatcher;
import com.taobao.monitor.logger.DataLoggerUtils;
import com.taobao.monitor.logger.Logger;
import java.util.Iterator;
import java.util.Map;
import java.util.Queue;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@RequiresApi(api = 17)
public class ScrollHitchRateV2Collector extends BaseFrameCollector implements ViewTreeObserver.OnScrollChangedListener, ViewTreeObserver.OnDrawListener, Choreographer.FrameCallback, WindowCallbackProxy.DispatchEventListener {
    private static final String TAG = "ScrollHitchRateV2";
    private boolean isCurrFrameScrolled;
    private boolean isFirstFrameOfPage;
    private boolean isFirstFrameOfScroll;
    private boolean isStartFingerScroll;
    private final ScrollHitchRateV2Dispatcher mDispatcher;
    private final FrameMetricsApi24Impl mFrameMetricsApi24Impl;
    private double mHitchDuration;
    private long mLastFrameTimeNanos;
    private final int mScaledTouchSlop;
    private double mScrollDuration;
    private long mScrollStartTimeNanos;
    int unscrolledFrameCount;

    public ScrollHitchRateV2Collector(@NonNull Activity activity, WindowCallbackCollector windowCallbackCollector, FrameMetricsApi24Impl frameMetricsApi24Impl) {
        super(activity, windowCallbackCollector);
        this.isFirstFrameOfPage = true;
        this.isCurrFrameScrolled = false;
        this.isFirstFrameOfScroll = true;
        this.isStartFingerScroll = false;
        this.mLastFrameTimeNanos = -1L;
        this.mHitchDuration = 0.0d;
        this.mScrollDuration = 0.0d;
        this.mScrollStartTimeNanos = 0L;
        this.unscrolledFrameCount = 0;
        this.mScaledTouchSlop = ViewConfiguration.get(activity).getScaledTouchSlop();
        this.mDispatcher = getDispatcher();
        this.mFrameMetricsApi24Impl = frameMetricsApi24Impl;
    }

    private boolean dispatchScrollHitchRateV2(int i, long j) {
        boolean z = false;
        for (Map.Entry<Page, Long> entry : this.listenPages.entrySet()) {
            Long value = entry.getValue();
            if (value != null && j >= value.longValue()) {
                entry.getKey().getPageDataSetter().addStatisticListElement("scrollHitchRateV2", Integer.valueOf(i));
                DataLoggerUtils.log(TAG, entry.getKey().getPageName());
                z = true;
            }
        }
        return z;
    }

    private ScrollHitchRateV2Dispatcher getDispatcher() {
        IDispatcher dispatcher = DispatcherManager.getDispatcher(APMContext.ACTIVITY_SCROLL_HITCH_RATE_V2_DISPATCHER);
        if (dispatcher instanceof ScrollHitchRateV2Dispatcher) {
            return (ScrollHitchRateV2Dispatcher) dispatcher;
        }
        return null;
    }

    private void notifyScrollEnd(int i) {
        FrameMetricsApi24Impl frameMetricsApi24Impl = this.mFrameMetricsApi24Impl;
        String string = null;
        string = null;
        if (frameMetricsApi24Impl != null && Build.VERSION.SDK_INT >= 24) {
            StringBuilder sb = new StringBuilder();
            Queue<FrameMetrics> queueBlockSnapshot = DynamicConstants.needFrameMetricsBlockQueue ? frameMetricsApi24Impl.blockSnapshot() : null;
            if (queueBlockSnapshot != null) {
                Iterator<FrameMetrics> it = queueBlockSnapshot.iterator();
                while (it.hasNext()) {
                    FrameMetricsApi24Impl.toFrameMetricsString(sb, d.a(it.next()));
                    if (it.hasNext()) {
                        sb.append("~~~~\n");
                    } else {
                        sb.append("\n");
                    }
                }
            }
            string = sb.toString();
        }
        ApmImpl.instance().getScrollListenerGroup().onScrollEnd(this.mActivityWeakRef.get(), string);
        ApmImpl.instance().getScrollListenerGroup().onScrollEnd(this.mActivityWeakRef.get(), i, string);
        Logger.i(TAG, "notifyScrollEnd: scrollType", this.isStartFingerScroll ? ScrollFrameCollector.SCROLL_TYPE_FINGER : ScrollFrameCollector.SCROLL_TYPE_VIEW);
    }

    private void postNextFrame() {
        if (DynamicConstants.needFrameData) {
            Choreographer.getInstance().postFrameCallback(this);
        }
    }

    private int recordHitchRateAndReset(long j) {
        int i = -1;
        if (this.isStartFingerScroll) {
            long j2 = this.mScrollStartTimeNanos;
            if (j2 > 0 && j - j2 > 100000000) {
                int i2 = (int) ((this.mHitchDuration * 1000.0d) / this.mScrollDuration);
                i = dispatchScrollHitchRateV2(i2, j2 / 1000000) ? i2 : -1;
                DataLoggerUtils.log(TAG, "scrollHitchRateV2", Integer.valueOf(i));
                ScrollHitchRateV2Dispatcher scrollHitchRateV2Dispatcher = this.mDispatcher;
                if (scrollHitchRateV2Dispatcher != null) {
                    scrollHitchRateV2Dispatcher.onScrollHitchRateV2(i);
                }
            }
        }
        this.isStartFingerScroll = false;
        this.isFirstFrameOfScroll = true;
        this.mHitchDuration = 0.0d;
        this.mScrollDuration = 0.0d;
        this.mScrollStartTimeNanos = 0L;
        this.mLastFrameTimeNanos = -1L;
        this.unscrolledFrameCount = 0;
        return i;
    }

    private void recordValidFrame(long j, long j2) {
        ApmImpl.instance().getScrollListenerGroup().onDoFrame(j);
        this.mHitchDuration += (double) Math.max(j2 - (getFrameStandardCostMs() * 1000000.0f), 0.0f);
        this.mScrollDuration += Math.max(j2, 0L);
    }

    @Override // com.taobao.monitor.impl.data.fps.BaseFrameCollector, com.taobao.monitor.impl.data.windowevent.WindowCallbackProxy.DispatchEventListener
    public void dispatchTouchEvent(int i, float f, float f2, long j) {
        super.dispatchTouchEvent(i, f, f2, j);
        if (2 == i) {
            float f3 = this.moveX;
            int i2 = this.mScaledTouchSlop;
            if ((f3 > i2 || this.moveY > i2) && this.downTime > 0) {
                this.isStartFingerScroll = true;
                if (Logger.isDebug()) {
                    Logger.i(TAG, "isStartFingerScroll = true");
                }
            }
        }
    }

    @Override // android.view.Choreographer.FrameCallback
    public void doFrame(long j) {
        if (Logger.isDebug()) {
            Logger.i(TAG, "doFrame， isCurrFrameScrolled", Boolean.valueOf(this.isCurrFrameScrolled), "unscrolledFrameCount", Integer.valueOf(this.unscrolledFrameCount));
        }
        if (!this.isCurrFrameScrolled && this.unscrolledFrameCount >= 1) {
            DataLoggerUtils.logEvent(TAG, "ScrollEnd");
            notifyScrollEnd(recordHitchRateAndReset(this.mLastFrameTimeNanos));
            ApmImpl.instance().getScrollListenerGroup().onStopMonitorDoFrame();
            return;
        }
        postNextFrame();
        if (!this.isCurrFrameScrolled && j == this.mLastFrameTimeNanos) {
            j = System.nanoTime();
        }
        long j2 = this.mLastFrameTimeNanos;
        long j3 = j2 > 0 ? j - j2 : 0L;
        this.mLastFrameTimeNanos = j;
        if (!this.isCurrFrameScrolled) {
            this.unscrolledFrameCount++;
            if (Logger.isDebug()) {
                Logger.i(TAG, "doFrame，unscrolledFrameCount", Integer.valueOf(this.unscrolledFrameCount));
            }
            recordValidFrame(j, j3);
            return;
        }
        this.isCurrFrameScrolled = false;
        if (this.isFirstFrameOfPage) {
            this.isFirstFrameOfPage = false;
            ApmImpl.instance().getScrollListenerGroup().onStopMonitorDoFrame();
        } else {
            this.unscrolledFrameCount = 0;
            recordValidFrame(j, j3);
        }
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public void onDraw() {
        if (this.isFirstFrameOfScroll && this.isStartFingerScroll) {
            this.isStartFingerScroll = false;
            if (Logger.isDebug()) {
                Logger.i(TAG, "cancel finger scroll flag, isStartFingerScroll=false");
            }
        }
    }

    @Override // com.taobao.monitor.impl.data.fps.BaseFrameCollector
    public void onEnd() {
        super.onEnd();
        BaseFrameCollector.removeScrollChangedListener(this.mActivityWeakRef.get(), this);
        Choreographer.getInstance().removeFrameCallback(this);
        ViewTreeObserver viewTreeObserver = BaseFrameCollector.getViewTreeObserver(this.mActivityWeakRef.get());
        if (viewTreeObserver != null) {
            viewTreeObserver.removeOnDrawListener(this);
        }
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public void onScrollChanged() {
        this.isCurrFrameScrolled = true;
        if (Logger.isDebug()) {
            Logger.i(TAG, "onScrollChanged");
        }
        if (this.isFirstFrameOfScroll) {
            long jNanoTime = System.nanoTime();
            this.mLastFrameTimeNanos = jNanoTime;
            this.mScrollStartTimeNanos = jNanoTime;
            this.isFirstFrameOfScroll = false;
            postNextFrame();
            ApmImpl.instance().getScrollListenerGroup().onScrollStart(this.mActivityWeakRef.get(), this.isStartFingerScroll ? 1 : 2);
            DataLoggerUtils.logEvent(TAG, "ScrollBegin");
        }
    }

    @Override // com.taobao.monitor.impl.data.fps.BaseFrameCollector
    public void onStart() {
        super.onStart();
        BaseFrameCollector.addScrollChangedListener(this.mActivityWeakRef.get(), this);
        ViewTreeObserver viewTreeObserver = BaseFrameCollector.getViewTreeObserver(this.mActivityWeakRef.get());
        if (viewTreeObserver == null || !viewTreeObserver.isAlive()) {
            return;
        }
        viewTreeObserver.addOnDrawListener(this);
    }
}
