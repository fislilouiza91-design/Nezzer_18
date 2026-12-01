package com.alibaba.analytics;

import android.os.RemoteException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class f implements Runnable {
    @Override // java.lang.Runnable
    public final void run() {
        try {
            AnalyticsMgr.f10959b.sessionTimeout();
        } catch (RemoteException e12) {
            e12.printStackTrace();
        }
    }
}
