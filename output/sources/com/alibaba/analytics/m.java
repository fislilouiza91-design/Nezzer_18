package com.alibaba.analytics;

import android.os.RemoteException;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class m implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Map f11122a;

    public m(Map map) {
        this.f11122a = map;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            AnalyticsMgr.f10959b.turnOnRealTimeDebug(this.f11122a);
        } catch (RemoteException e12) {
            e12.printStackTrace();
        }
    }
}
