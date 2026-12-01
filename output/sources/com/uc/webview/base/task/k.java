package com.uc.webview.base.task;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class k extends i {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Runnable f49259f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f49260g;

    public k(String str, Runnable runnable) {
        this.f49259f = runnable;
        this.f49260g = str;
    }

    @Override // com.uc.webview.base.task.i
    public final void b() {
        this.f49259f.run();
    }

    @Override // com.uc.webview.base.task.i
    public final String c() {
        return this.f49260g;
    }
}
