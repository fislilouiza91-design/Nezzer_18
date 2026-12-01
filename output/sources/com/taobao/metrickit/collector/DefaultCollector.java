package com.taobao.metrickit.collector;

import androidx.annotation.NonNull;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class DefaultCollector extends Collector<DefaultCollectorResult> {
    @Override // com.taobao.metrickit.collector.Collector, com.taobao.metrickit.collector.ICollector
    @NonNull
    public /* bridge */ /* synthetic */ Object doCollect(int i12, @NonNull Map map) {
        return doCollect(i12, (Map<String, ?>) map);
    }

    @Override // com.taobao.metrickit.collector.Collector, com.taobao.metrickit.collector.ICollector
    public void onForceClosed() {
    }

    @Override // com.taobao.metrickit.collector.Collector, com.taobao.metrickit.collector.ICollector
    @NonNull
    public DefaultCollectorResult doCollect(int i12, @NonNull Map<String, ?> map) {
        return new DefaultCollectorResult(i12, map);
    }
}
