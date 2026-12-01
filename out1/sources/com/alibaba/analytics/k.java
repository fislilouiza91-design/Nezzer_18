package com.alibaba.analytics;

import android.os.RemoteException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class k implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f9014a;

    public k(long j10) {
        this.f9014a = j10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            ph.e.f("AnalyticsMgr", "startMainProcess");
            AnalyticsMgr.f8852b.startMainProcess(this.f9014a);
        } catch (RemoteException e10) {
            e10.printStackTrace();
        }
    }
}
