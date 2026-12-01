package com.aliexpress.app.init.tasks;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class o implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25169a;

    public /* synthetic */ o(int i12) {
        this.f25169a = i12;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f25169a) {
            case 0:
                InitSky.syncMemberSeqIfNeed$lambda$2();
                break;
            default:
                ur.e.a();
                break;
        }
    }
}
