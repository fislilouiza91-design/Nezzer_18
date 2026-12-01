package com.alibaba.analytics;

import android.os.RemoteException;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ HashMap f9009a;

    public e(HashMap map) {
        this.f9009a = map;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            AnalyticsMgr.f8852b.setSessionProperties(this.f9009a);
        } catch (RemoteException e10) {
            e10.printStackTrace();
        }
    }
}
