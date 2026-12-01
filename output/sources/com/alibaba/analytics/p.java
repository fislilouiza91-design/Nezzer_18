package com.alibaba.analytics;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class p implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f11127a;

    public p(String str) {
        this.f11127a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            AnalyticsMgr.f10959b.setChannel(this.f11127a);
        } catch (Throwable unused) {
        }
    }
}
