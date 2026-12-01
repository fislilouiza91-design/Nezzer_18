package com.taobao.metrickit.collector.time;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class AppTimeCollectResult {
    private long cumulativeForegroundTime;

    public AppTimeCollectResult() {
        this.cumulativeForegroundTime = 0L;
    }

    public long getCumulativeForegroundTime() {
        return this.cumulativeForegroundTime;
    }

    public AppTimeCollectResult(long j, long j2) {
        this.cumulativeForegroundTime = j2 - j;
    }
}
