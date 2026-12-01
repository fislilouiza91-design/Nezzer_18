package com.alibaba.analytics;

import android.os.RemoteException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class g implements Runnable {
    @Override // java.lang.Runnable
    public final void run() {
        try {
            ph.e.f("AnalyticsMgr", "onBackground");
            AnalyticsMgr.f10959b.onBackground();
        } catch (RemoteException e12) {
            e12.printStackTrace();
        }
    }
}
