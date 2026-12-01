package com.uc.webview.base.task;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class e extends i {
    public final /* synthetic */ Runnable f;
    public final /* synthetic */ String g;

    public e(String str, Runnable runnable) {
        this.f = runnable;
        this.g = str;
    }

    @Override // com.uc.webview.base.task.i
    public final void b() {
        this.f.run();
    }

    @Override // com.uc.webview.base.task.i
    public final String c() {
        return this.g;
    }

    @Override // com.uc.webview.base.task.i, java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() {
        return call();
    }
}
