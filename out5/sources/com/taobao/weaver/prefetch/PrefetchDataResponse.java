package com.taobao.weaver.prefetch;

import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class PrefetchDataResponse {
    public Map<String, Object> data;
    public String jsonData;
    private long expiredTime = -1;
    public int maxAge = 10;
    public volatile int usageLimit = 1;
    public PerformanceData performanceData = null;

    public boolean hasExpired() {
        return this.expiredTime != -1 && System.currentTimeMillis() > this.expiredTime;
    }

    public void markHit() {
        if (this.usageLimit == -1 || this.usageLimit <= 0) {
            return;
        }
        this.usageLimit--;
    }

    public boolean overLimit() {
        return this.usageLimit == 0;
    }

    public void updateExpiredTime() {
        if (this.maxAge != 0) {
            this.expiredTime = (((long) this.maxAge) * 1000) + System.currentTimeMillis();
        }
    }
}
