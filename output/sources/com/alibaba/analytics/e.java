package com.alibaba.analytics;

import android.os.RemoteException;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ HashMap f11116a;

    public e(HashMap map) {
        this.f11116a = map;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            AnalyticsMgr.f10959b.setSessionProperties(this.f11116a);
        } catch (RemoteException e12) {
            e12.printStackTrace();
        }
    }
}
