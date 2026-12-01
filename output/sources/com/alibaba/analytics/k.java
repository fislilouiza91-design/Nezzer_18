package com.alibaba.analytics;

import android.os.RemoteException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class k implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f11121a;

    public k(long j12) {
        this.f11121a = j12;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            ph.e.f("AnalyticsMgr", "startMainProcess");
            AnalyticsMgr.f10959b.startMainProcess(this.f11121a);
        } catch (RemoteException e12) {
            e12.printStackTrace();
        }
    }
}
