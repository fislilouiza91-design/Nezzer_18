package com.aliexpress.app.init.tasks;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class u implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25170a;

    public /* synthetic */ u(int i12) {
        this.f25170a = i12;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f25170a) {
            case 0:
                InitTechReach.onExcute$lambda$0();
                break;
            default:
                com.aliexpress.sky.user.ui.passkey.a.c.b();
                break;
        }
    }
}
