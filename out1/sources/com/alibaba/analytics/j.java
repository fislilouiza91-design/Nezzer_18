package com.alibaba.analytics;

import android.os.RemoteException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class j implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f9013a;

    public j(String str) {
        this.f9013a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            AnalyticsMgr.f8852b.removeGlobalProperty(this.f9013a);
        } catch (RemoteException e10) {
            AnalyticsMgr.c(e10);
        }
    }
}
