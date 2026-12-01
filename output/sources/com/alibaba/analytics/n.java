package com.alibaba.analytics;

import android.os.RemoteException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class n implements Runnable {
    @Override // java.lang.Runnable
    public final void run() {
        try {
            AnalyticsMgr.f10959b.turnOffRealTimeDebug();
        } catch (RemoteException e12) {
            e12.printStackTrace();
        }
    }
}
