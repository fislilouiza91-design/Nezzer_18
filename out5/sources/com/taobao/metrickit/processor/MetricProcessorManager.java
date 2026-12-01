package com.taobao.metrickit.processor;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.taobao.metrickit.event.EventCenter;
import com.taobao.metrickit.event.IEventListener;
import com.taobao.tao.log.TLogConstant;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class MetricProcessorManager implements IEventListener {
    private static final MetricProcessorManager INSTANCE = new MetricProcessorManager();
    private final Map<String, MetricProcessor<?, ?>> processors = new HashMap();

    private MetricProcessorManager() {
        EventCenter.getInstance().of(3).addListener(this);
    }

    public static MetricProcessorManager getInstance() {
        return INSTANCE;
    }

    @Override // com.taobao.metrickit.event.IEventListener
    public void onEvent(int i, @NonNull Map<String, ?> map) {
        if (i != 3) {
            return;
        }
        Iterator<Map.Entry<String, MetricProcessor<?, ?>>> it = this.processors.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, MetricProcessor<?, ?>> next = it.next();
            if (TextUtils.equals(String.valueOf(map.get(next.getKey())), TLogConstant.TLOG_MODULE_OFF)) {
                next.getValue().onForceClosed();
                it.remove();
            }
        }
    }

    public void record(String str, PeriodMetricProcessor<?, ?> periodMetricProcessor) {
        this.processors.put(str, periodMetricProcessor);
    }

    public void record(String str, MetricProcessor<?, ?> metricProcessor) {
        this.processors.put(str, metricProcessor);
    }
}
