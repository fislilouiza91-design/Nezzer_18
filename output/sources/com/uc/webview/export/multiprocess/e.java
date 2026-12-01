package com.uc.webview.export.multiprocess;

import android.content.ServiceConnection;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f49329a;

    public e(h hVar) {
        this.f49329a = hVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        h hVar = this.f49329a;
        ServiceConnection serviceConnection = hVar.f49341h;
        if (serviceConnection != null) {
            serviceConnection.onServiceConnected(hVar.f49339f, hVar.f49340g);
        }
    }
}
