package com.huawei.hms.push.utils.ha;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class PushAnalyticsCenter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private PushBaseAnalytics f47565a;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static PushAnalyticsCenter f47566a = new PushAnalyticsCenter();
    }

    public static PushAnalyticsCenter getInstance() {
        return a.f47566a;
    }

    public PushBaseAnalytics getPushAnalytics() {
        return this.f47565a;
    }

    public void register(PushBaseAnalytics pushBaseAnalytics) {
        this.f47565a = pushBaseAnalytics;
    }
}
