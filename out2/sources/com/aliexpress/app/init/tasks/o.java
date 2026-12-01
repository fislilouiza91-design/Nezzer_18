package com.aliexpress.app.init.tasks;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class o implements Runnable {
    public final /* synthetic */ int a;

    public /* synthetic */ o(int i) {
        this.a = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                InitSky.syncMemberSeqIfNeed$lambda$2();
                break;
            default:
                ur.e.a();
                break;
        }
    }
}
