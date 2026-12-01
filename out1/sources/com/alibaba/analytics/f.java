package com.alibaba.analytics;

import android.os.RemoteException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class f implements Runnable {
    @Override // java.lang.Runnable
    public final void run() {
        try {
            AnalyticsMgr.f8852b.sessionTimeout();
        } catch (RemoteException e10) {
            e10.printStackTrace();
        }
    }
}
