package com.alibaba.analytics;

import android.os.RemoteException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class n implements Runnable {
    @Override // java.lang.Runnable
    public final void run() {
        try {
            AnalyticsMgr.f8852b.turnOffRealTimeDebug();
        } catch (RemoteException e10) {
            e10.printStackTrace();
        }
    }
}
