package com.uc.webview.base.task;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class e extends i {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Runnable f49244f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f49245g;

    public e(String str, Runnable runnable) {
        this.f49244f = runnable;
        this.f49245g = str;
    }

    @Override // com.uc.webview.base.task.i
    public final void b() {
        this.f49244f.run();
    }

    @Override // com.uc.webview.base.task.i
    public final String c() {
        return this.f49245g;
    }

    @Override // com.uc.webview.base.task.i, java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() {
        return call();
    }
}
