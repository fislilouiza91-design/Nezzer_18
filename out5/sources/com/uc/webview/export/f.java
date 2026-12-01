package com.uc.webview.export;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class f implements Runnable {
    public final /* synthetic */ Throwable a;

    public f(Throwable th) {
        this.a = th;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.uc.webview.base.e eVar = new com.uc.webview.base.e("ucbsinit", this.a);
        eVar.a = false;
        com.uc.webview.base.f.a(eVar);
    }
}
