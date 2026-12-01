package com.taobao.metrickit.event;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.taobao.metrickit.context.MetricContext;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class EventSourceProxy {
    private final int eventType;
    private final EventSource real;

    public EventSourceProxy(int i, @NonNull EventSource eventSource) {
        this.eventType = i;
        this.real = eventSource;
    }

    public void addListener(@NonNull IEventListener iEventListener) {
        this.real.addListener(this.eventType, iEventListener);
    }

    public String geTag() {
        return this.real.geTag();
    }

    public int getEventType() {
        return this.eventType;
    }

    public EventSource getReal() {
        return this.real;
    }

    @VisibleForTesting
    public boolean isAddedListener(@NonNull IEventListener iEventListener) {
        return this.real.isAddedListener(this.eventType, iEventListener);
    }

    public void onStart(MetricContext metricContext) {
        this.real.start(metricContext);
    }

    public void onStop() {
        this.real.stop();
    }

    public void removeListener(@NonNull IEventListener iEventListener) {
        this.real.removeListener(this.eventType, iEventListener);
    }
}
