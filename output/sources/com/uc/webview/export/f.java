package com.uc.webview.export;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Throwable f49309a;

    public f(Throwable th2) {
        this.f49309a = th2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.uc.webview.base.e eVar = new com.uc.webview.base.e("ucbsinit", this.f49309a);
        eVar.f49161a = false;
        com.uc.webview.base.f.a(eVar);
    }
}
