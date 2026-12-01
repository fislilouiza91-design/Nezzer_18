package com.alibaba.analytics;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f8883a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f8884b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f8885c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f8886d;

    public a(String str, String str2, String str3, String str4) {
        this.f8883a = str;
        this.f8884b = str2;
        this.f8885c = str3;
        this.f8886d = str4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            AnalyticsMgr.f8852b.updateUserAccount(this.f8883a, this.f8884b, this.f8885c, this.f8886d);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }
}
