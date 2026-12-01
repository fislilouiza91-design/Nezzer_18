package com.uc.webview.internal.setup;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class x implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ y b;

    public x(y yVar, int i) {
        this.b = yVar;
        this.a = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        y.a(this.b, this.a);
    }
}
