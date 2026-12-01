package com.uc.webview.internal.setup;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class x implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f49809a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ y f49810b;

    public x(y yVar, int i12) {
        this.f49810b = yVar;
        this.f49809a = i12;
    }

    @Override // java.lang.Runnable
    public final void run() {
        y.a(this.f49810b, this.f49809a);
    }
}
