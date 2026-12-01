package com.alibaba.analytics;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f10990a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f10991b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f10992c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f10993d;

    public a(String str, String str2, String str3, String str4) {
        this.f10990a = str;
        this.f10991b = str2;
        this.f10992c = str3;
        this.f10993d = str4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            AnalyticsMgr.f10959b.updateUserAccount(this.f10990a, this.f10991b, this.f10992c, this.f10993d);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }
}
