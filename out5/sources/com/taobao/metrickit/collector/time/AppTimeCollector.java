package com.taobao.metrickit.collector.time;

import android.os.SystemClock;
import androidx.annotation.NonNull;
import com.taobao.metrickit.collector.Collector;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class AppTimeCollector extends Collector<AppTimeCollectResult> {
    private long lastBg2FgTime = 0;

    @Override // com.taobao.metrickit.collector.Collector, com.taobao.metrickit.collector.ICollector
    @NonNull
    public /* bridge */ /* synthetic */ Object doCollect(int i, @NonNull Map map) {
        return doCollect(i, (Map<String, ?>) map);
    }

    @Override // com.taobao.metrickit.collector.Collector, com.taobao.metrickit.collector.ICollector
    @NonNull
    public int[] getInputEvents() {
        return new int[]{0};
    }

    @Override // com.taobao.metrickit.collector.Collector, com.taobao.metrickit.collector.ICollector
    public void onForceClosed() {
    }

    @Override // com.taobao.metrickit.collector.Collector, com.taobao.metrickit.collector.ICollector
    public void onInputEvent(int i, @NonNull Map<String, ?> map) {
        this.lastBg2FgTime = SystemClock.uptimeMillis();
    }

    @Override // com.taobao.metrickit.collector.Collector, com.taobao.metrickit.collector.ICollector
    @NonNull
    public AppTimeCollectResult doCollect(int i, @NonNull Map<String, ?> map) {
        long j = this.lastBg2FgTime;
        return j <= 0 ? new AppTimeCollectResult() : new AppTimeCollectResult(j, SystemClock.uptimeMillis());
    }
}
