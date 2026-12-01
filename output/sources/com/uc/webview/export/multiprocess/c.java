package com.uc.webview.export.multiprocess;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f49327a;

    public c(h hVar) {
        this.f49327a = hVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        h.a(this.f49327a);
    }
}
