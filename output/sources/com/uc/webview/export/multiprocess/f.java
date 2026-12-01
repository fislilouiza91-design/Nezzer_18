package com.uc.webview.export.multiprocess;

import android.content.ServiceConnection;
import android.os.IBinder;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ IBinder f49330a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h f49331b;

    public f(h hVar, IBinder iBinder) {
        this.f49331b = hVar;
        this.f49330a = iBinder;
    }

    @Override // java.lang.Runnable
    public final void run() {
        h hVar = this.f49331b;
        IBinder iBinder = this.f49330a;
        com.uc.webview.export.multiprocess.helper.d.a(4, hVar.f49344k, "onServiceConnectedOnLauncherThread", null);
        hVar.f49340g = iBinder;
        com.uc.webview.export.multiprocess.helper.d.b(hVar.f49344k, "state changed: %s -> %s", h.a(hVar.f49338e), h.a(4));
        hVar.f49338e = 4;
        ServiceConnection serviceConnection = hVar.f49341h;
        if (serviceConnection != null) {
            serviceConnection.onServiceConnected(hVar.f49339f, hVar.f49340g);
        }
    }
}
