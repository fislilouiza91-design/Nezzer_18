package com.alibaba.analytics;

import android.os.RemoteException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class h implements Runnable {
    @Override // java.lang.Runnable
    public final void run() {
        try {
            ph.e.f("AnalyticsMgr", "onForeground");
            AnalyticsMgr.f8852b.onForeground();
        } catch (RemoteException e10) {
            e10.printStackTrace();
        }
    }
}
