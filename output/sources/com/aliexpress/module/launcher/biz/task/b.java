package com.aliexpress.module.launcher.biz.task;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final /* synthetic */ class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32169a;

    public /* synthetic */ b(int i12) {
        this.f32169a = i12;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f32169a) {
            case 0:
                InitAddressPreload.m88onExcute$lambda0();
                break;
            default:
                op.e.a.a();
                break;
        }
    }
}
