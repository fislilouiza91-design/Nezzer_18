package com.taobao.metrickit.processor;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.taobao.metrickit.collector.Collector;
import com.taobao.metrickit.context.MetricContext;
import com.taobao.metrickit.model.IDomainStorage;
import com.taobao.metrickit.utils.CollectionUtils;
import java.util.HashSet;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class PeriodMetricProcessor<TCollector extends Collector<CollectResult>, CollectResult> extends MetricProcessor<TCollector, CollectResult> implements Runnable {
    private Map<String, ?> data;
    private int eventType;

    public PeriodMetricProcessor(@NonNull MetricContext metricContext, @Nullable IDomainStorage iDomainStorage, @NonNull TCollector tcollector) {
        super(metricContext, iDomainStorage, tcollector);
    }

    private void checkAndPost(int i) {
        long repeatInterval = getRepeatInterval(i);
        if (repeatInterval <= 0 || getRepeatIntervalTimeUnit() == null) {
            throw new RuntimeException("getRepeatInterval or getRepeatIntervalTimeUnit parse error.");
        }
        getMetricContext().getDefaultInnerHandler().postDelayed(this, getRepeatIntervalTimeUnit().toMillis(repeatInterval));
    }

    @Override // com.taobao.metrickit.processor.MetricProcessor
    public int[] getProcessEvents() {
        return new int[0];
    }

    public abstract long getRepeatInterval(int i);

    public abstract TimeUnit getRepeatIntervalTimeUnit();

    public abstract int[] getStartPeriodEvents();

    public abstract int[] getStopPeriodEvents();

    public boolean needExecuteImmediately() {
        return true;
    }

    @Override // com.taobao.metrickit.processor.MetricProcessor, com.taobao.metrickit.event.IEventListener
    public void onEvent(int i, @NonNull Map<String, ?> map) {
        if (CollectionUtils.contains(getCollector().getInputEvents(), i)) {
            super.onEvent(i, map);
        }
        if (CollectionUtils.contains(getProcessEvents(), i)) {
            super.onEvent(i, map);
        }
        if (CollectionUtils.contains(getStopPeriodEvents(), i)) {
            getMetricContext().getDefaultInnerHandler().removeCallbacks(this);
            onStopPeriod();
            this.data = null;
        }
        if (CollectionUtils.contains(getStartPeriodEvents(), i)) {
            this.eventType = i;
            this.data = map;
            onStartPeriod();
            if (needExecuteImmediately()) {
                run();
            } else {
                checkAndPost(i);
            }
        }
    }

    @Override // com.taobao.metrickit.processor.MetricProcessor
    public void onForceClosed() {
        super.onForceClosed();
        getMetricContext().getEventCenter().removeObserver(getStartPeriodEvents(), this);
        getMetricContext().getEventCenter().removeObserver(getStopPeriodEvents(), this);
        getMetricContext().getDefaultInnerHandler().removeCallbacks(this);
    }

    public void onStartPeriod() {
    }

    public void onStopPeriod() {
    }

    @Override // com.taobao.metrickit.processor.MetricProcessor
    public final void registerObserver(MetricContext metricContext) {
        HashSet hashSet = new HashSet();
        CollectionUtils.addAll(hashSet, getProcessEvents());
        CollectionUtils.addAll(hashSet, getCollector().getInputEvents());
        CollectionUtils.addAll(hashSet, getStartPeriodEvents());
        CollectionUtils.addAll(hashSet, getStopPeriodEvents());
        metricContext.getEventCenter().addObserver(CollectionUtils.toArray(hashSet), this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public void run() {
        checkAndPost(this.eventType);
        doProcess(getCollector().doCollect(this.eventType, this.data));
    }
}
