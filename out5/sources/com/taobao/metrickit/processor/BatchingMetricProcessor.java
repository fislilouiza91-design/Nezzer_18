package com.taobao.metrickit.processor;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.taobao.metrickit.collector.AsyncCollector;
import com.taobao.metrickit.collector.Collector;
import com.taobao.metrickit.context.MetricContext;
import com.taobao.metrickit.model.IDomainStorage;
import com.taobao.metrickit.utils.CollectionUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class BatchingMetricProcessor<TCollector extends Collector<CollectResult>, CollectResult> extends MetricProcessor<TCollector, CollectResult> {
    private final List<CollectResult> results;

    public BatchingMetricProcessor(@NonNull MetricContext metricContext, @Nullable IDomainStorage iDomainStorage, @NonNull TCollector tcollector) {
        super(metricContext, iDomainStorage, tcollector);
        this.results = new ArrayList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onEvent$8(int i, Map map) {
        doBatchingProcess(i, map, this.results);
        this.results.clear();
    }

    public abstract void doBatchingProcess(int i, Map<String, ?> map, @NonNull List<CollectResult> list);

    @Override // com.taobao.metrickit.processor.MetricProcessor
    public void doProcess(@NonNull CollectResult collectresult) {
        this.results.add(collectresult);
    }

    public abstract int[] getBatchingEvents();

    @Override // com.taobao.metrickit.processor.MetricProcessor
    public void init(MetricContext metricContext) {
        super.init(metricContext);
    }

    @Override // com.taobao.metrickit.processor.MetricProcessor, com.taobao.metrickit.event.IEventListener
    public void onEvent(final int i, @NonNull final Map<String, ?> map) {
        if (CollectionUtils.contains(getCollector().getInputEvents(), i)) {
            super.onEvent(i, map);
        }
        if (CollectionUtils.contains(getProcessEvents(), i)) {
            super.onEvent(i, map);
        }
        if (CollectionUtils.contains(getBatchingEvents(), i)) {
            if (!(getCollector() instanceof AsyncCollector)) {
                doBatchingProcess(i, map, this.results);
                this.results.clear();
                return;
            }
            AsyncCollector asyncCollector = (AsyncCollector) getCollector();
            if (asyncCollector.getTargetCallbackThread().getLooper().getThread() != Thread.currentThread()) {
                asyncCollector.getTargetCallbackThread().post(new Runnable() { // from class: com.taobao.metrickit.processor.a
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.lambda$onEvent$8(i, map);
                    }
                });
            } else {
                doBatchingProcess(i, map, this.results);
                this.results.clear();
            }
        }
    }

    @Override // com.taobao.metrickit.processor.MetricProcessor
    public void registerObserver(MetricContext metricContext) {
        super.registerObserver(metricContext);
        metricContext.getEventCenter().addObserver(getBatchingEvents(), this);
    }
}
