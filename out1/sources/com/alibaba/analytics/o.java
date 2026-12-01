package com.alibaba.analytics;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class o implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f9016a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f9017b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f9018c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f9019d;

    public o(String str, String str2, boolean z10, boolean z11) {
        this.f9016a = z10;
        this.f9017b = z11;
        this.f9018c = str;
        this.f9019d = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            AnalyticsMgr.f8852b.setRequestAuthInfo(this.f9016a, this.f9017b, this.f9018c, this.f9019d);
        } catch (Throwable unused) {
        }
    }
}
