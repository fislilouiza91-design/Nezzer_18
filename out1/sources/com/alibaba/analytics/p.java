package com.alibaba.analytics;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class p implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f9020a;

    public p(String str) {
        this.f9020a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            AnalyticsMgr.f8852b.setChannel(this.f9020a);
        } catch (Throwable unused) {
        }
    }
}
