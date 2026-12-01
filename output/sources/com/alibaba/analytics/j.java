package com.alibaba.analytics;

import android.os.RemoteException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class j implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f11120a;

    public j(String str) {
        this.f11120a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            AnalyticsMgr.f10959b.removeGlobalProperty(this.f11120a);
        } catch (RemoteException e12) {
            AnalyticsMgr.c(e12);
        }
    }
}
