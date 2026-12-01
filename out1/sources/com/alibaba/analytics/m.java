package com.alibaba.analytics;

import android.os.RemoteException;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class m implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Map f9015a;

    public m(Map map) {
        this.f9015a = map;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            AnalyticsMgr.f8852b.turnOnRealTimeDebug(this.f9015a);
        } catch (RemoteException e10) {
            e10.printStackTrace();
        }
    }
}
