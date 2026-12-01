package com.alibaba.analytics;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class o implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f11123a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f11124b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f11125c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f11126d;

    public o(String str, String str2, boolean z12, boolean z13) {
        this.f11123a = z12;
        this.f11124b = z13;
        this.f11125c = str;
        this.f11126d = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            AnalyticsMgr.f10959b.setRequestAuthInfo(this.f11123a, this.f11124b, this.f11125c, this.f11126d);
        } catch (Throwable unused) {
        }
    }
}
