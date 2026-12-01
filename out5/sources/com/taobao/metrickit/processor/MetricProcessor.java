package com.taobao.metrickit.processor;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.taobao.metrickit.collector.AsyncCollectCallback;
import com.taobao.metrickit.collector.AsyncCollector;
import com.taobao.metrickit.collector.Collector;
import com.taobao.metrickit.context.MetricContext;
import com.taobao.metrickit.event.IEventListener;
import com.taobao.metrickit.model.IDomainStorage;
import com.taobao.metrickit.utils.CollectionUtils;
import java.util.HashSet;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class MetricProcessor<TCollector extends Collector<CollectResult>, CollectResult> implements IEventListener {
    private AsyncCollectCallback<CollectResult> asyncCollectCallback;
    private final TCollector collector;
    private final MetricContext metricContext;
    private final IDomainStorage storage;

    /* JADX INFO: renamed from: com.taobao.metrickit.processor.MetricProcessor$1, reason: invalid class name */
    public class AnonymousClass1 implements AsyncCollectCallback<CollectResult> {
        public AnonymousClass1() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onStage$1(String str, Map map) {
            MetricProcessor.this.processCollectingStage(str, map);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onSuccess$0(Object obj) {
            MetricProcessor.this.doProcess(obj);
        }

        @Override // com.taobao.metrickit.collector.AsyncCollectCallback
        public void onFail(String str) {
        }

        @Override // com.taobao.metrickit.collector.AsyncCollectCallback
        public void onStage(final String str, @Nullable final Map<String, Object> map) {
            AsyncCollector asyncCollector = (AsyncCollector) MetricProcessor.this.getCollector();
            if (asyncCollector.getTargetCallbackThread().getLooper().getThread() == Thread.currentThread()) {
                MetricProcessor.this.processCollectingStage(str, map);
            } else {
                asyncCollector.getTargetCallbackThread().post(new Runnable() { // from class: com.taobao.metrickit.processor.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.lambda$onStage$1(str, map);
                    }
                });
            }
        }

        @Override // com.taobao.metrickit.collector.AsyncCollectCallback
        public void onSuccess(final CollectResult collectresult) {
            AsyncCollector asyncCollector = (AsyncCollector) MetricProcessor.this.getCollector();
            if (asyncCollector.getTargetCallbackThread().getLooper().getThread() == Thread.currentThread()) {
                MetricProcessor.this.doProcess(collectresult);
            } else {
                asyncCollector.getTargetCallbackThread().post(new Runnable() { // from class: com.taobao.metrickit.processor.c
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.lambda$onSuccess$0(collectresult);
                    }
                });
            }
        }
    }

    public MetricProcessor(@NonNull MetricContext metricContext, @Nullable IDomainStorage iDomainStorage, @NonNull TCollector tcollector) {
        this.metricContext = metricContext;
        this.storage = iDomainStorage;
        this.collector = tcollector;
        init(metricContext);
        registerObserver(metricContext);
    }

    public abstract void doProcess(@NonNull CollectResult collectresult);

    public TCollector getCollector() {
        return this.collector;
    }

    @Nullable
    public IEventFilter getEventFilter() {
        return null;
    }

    public MetricContext getMetricContext() {
        return this.metricContext;
    }

    public abstract int[] getProcessEvents();

    public IDomainStorage getStorage() {
        IDomainStorage iDomainStorage = this.storage;
        if (iDomainStorage != null) {
            return iDomainStorage;
        }
        throw new RuntimeException("{@link IDomainStorage} related implementation is not injected.");
    }

    public void init(MetricContext metricContext) {
        if (getCollector() instanceof AsyncCollector) {
            this.asyncCollectCallback = new AnonymousClass1();
        }
    }

    public boolean isSkip(int i, @NonNull Map<String, ?> map) {
        IEventFilter eventFilter = getEventFilter();
        return eventFilter != null && eventFilter.isFilter(i, map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.taobao.metrickit.event.IEventListener
    public void onEvent(int i, @NonNull Map<String, ?> map) {
        if (isSkip(i, map)) {
            return;
        }
        if (CollectionUtils.contains(getCollector().getInputEvents(), i)) {
            this.collector.onInputEvent(i, map);
        } else if (getCollector() instanceof AsyncCollector) {
            ((AsyncCollector) getCollector()).doAsyncCollect(i, map, this.asyncCollectCallback);
        } else {
            doProcess(this.collector.doCollect(i, map));
        }
    }

    public void onForceClosed() {
        this.metricContext.getEventCenter().removeObserver(getProcessEvents(), this);
        if (this.collector != null) {
            getMetricContext().getEventCenter().removeObserver(this.collector.getInputEvents(), this);
            this.collector.onForceClosed();
        }
    }

    public void processCollectingStage(String str, @Nullable Map<String, Object> map) {
    }

    public void registerObserver(MetricContext metricContext) {
        HashSet hashSet = new HashSet();
        CollectionUtils.addAll(hashSet, getProcessEvents());
        CollectionUtils.addAll(hashSet, getCollector().getInputEvents());
        metricContext.getEventCenter().addObserver(CollectionUtils.toArray(hashSet), this);
    }
}
