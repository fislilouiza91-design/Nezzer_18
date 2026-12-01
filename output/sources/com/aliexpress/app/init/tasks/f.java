package com.aliexpress.app.init.tasks;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25159a;

    public /* synthetic */ f(int i12) {
        this.f25159a = i12;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f25159a) {
            case 0:
                InitHomeFlowTask.onExcute$lambda$4();
                break;
            default:
                v90.a.c();
                break;
        }
    }
}
