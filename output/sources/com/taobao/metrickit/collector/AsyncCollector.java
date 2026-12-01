package com.taobao.metrickit.collector;

import android.os.Handler;
import androidx.annotation.NonNull;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class AsyncCollector<CollectResult> extends Collector<CollectResult> {
    public abstract void doAsyncCollect(int i12, @NonNull Map<String, ?> map, @NonNull AsyncCollectCallback<CollectResult> asyncCollectCallback);

    @Override // com.taobao.metrickit.collector.Collector, com.taobao.metrickit.collector.ICollector
    @NonNull
    @Deprecated
    public final CollectResult doCollect(int i12, @NonNull Map<String, ?> map) {
        throw new RuntimeException("AsyncCollector: Incorrect usage.");
    }

    public abstract Handler getTargetCallbackThread();

    @Override // com.taobao.metrickit.collector.Collector, com.taobao.metrickit.collector.ICollector
    public void onForceClosed() {
    }
}
