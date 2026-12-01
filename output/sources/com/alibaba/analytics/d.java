package com.alibaba.analytics;

import android.os.RemoteException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d implements Runnable {
    @Override // java.lang.Runnable
    public final void run() {
        try {
            AnalyticsMgr.f10959b.saveCacheDataToLocal();
        } catch (RemoteException e12) {
            ph.e.l("AnalyticsMgr", e12, new Object[0]);
        }
    }
}
