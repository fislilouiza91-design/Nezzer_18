package com.taobao.metrickit.event.frame;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import com.taobao.application.common.ApmManager;
import com.taobao.application.common.IScrollListener;
import com.taobao.metrickit.context.MetricContext;
import com.taobao.metrickit.context.Switcher;
import com.taobao.metrickit.event.EventSource;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ScrollEventSource extends EventSource implements IScrollListener {
    private Map<String, Object> data;

    public ScrollEventSource() {
        super(new Handler(Looper.getMainLooper()));
        this.data = new HashMap();
        closeAsyncDispatch();
        closeLogEvent();
    }

    @Override // com.taobao.metrickit.event.EventSource
    @NonNull
    public int[] dispatchTypes() {
        return new int[]{9, 10, 11, 12};
    }

    @Override // com.taobao.metrickit.event.EventSource
    @NonNull
    public String geTag() {
        return Switcher.SWITCH_SCROLL_EVENT;
    }

    public void onDoFrame(long j) {
        this.data.clear();
        this.data.put("frameTimeNanos", Long.valueOf(j));
        dispatchEvent(9, this.data);
    }

    public void onScrollEnd(Activity activity, String str) {
    }

    public void onScrollStart(Activity activity, int i) {
        if (i == 1) {
            this.data.clear();
            this.data.put("activity", activity != null ? activity.getClass().getName() : null);
            dispatchEvent(11, this.data);
            this.data.clear();
        }
    }

    @Override // com.taobao.metrickit.event.EventSource
    public void onStart(MetricContext metricContext) {
        ApmManager.addScrollListener(this);
    }

    @Override // com.taobao.metrickit.event.EventSource
    public void onStop() {
        ApmManager.removeScrollListener(this);
    }

    public void onStopMonitorDoFrame() {
        this.data.clear();
        dispatchEvent(10, this.data);
    }

    public void onScrollEnd(Activity activity, int i, String str) {
        HashMap map = new HashMap();
        map.put("activity", activity != null ? activity.getClass().getName() : null);
        map.put("blockFrameMetrics", str);
        map.put("scrollHitchRate", Integer.valueOf(i));
        dispatchEvent(12, map);
    }
}
