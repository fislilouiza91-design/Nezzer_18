package com.taobao.monitor.procedure;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class BackCalculateResult {
    private final float coverageRate;
    private final long fspTimestamp;

    public BackCalculateResult(long j, float f) {
        this.fspTimestamp = j;
        this.coverageRate = f;
    }

    public float getCoverageRate() {
        return this.coverageRate;
    }

    public long getFspTimestamp() {
        return this.fspTimestamp;
    }
}
