package com.uc.webview.export.multiprocess;

import android.content.ServiceConnection;
import android.os.IBinder;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class f implements Runnable {
    public final /* synthetic */ IBinder a;
    public final /* synthetic */ h b;

    public f(h hVar, IBinder iBinder) {
        this.b = hVar;
        this.a = iBinder;
    }

    @Override // java.lang.Runnable
    public final void run() {
        h hVar = this.b;
        IBinder iBinder = this.a;
        com.uc.webview.export.multiprocess.helper.d.a(4, hVar.k, "onServiceConnectedOnLauncherThread", null);
        hVar.g = iBinder;
        com.uc.webview.export.multiprocess.helper.d.b(hVar.k, "state changed: %s -> %s", h.a(hVar.e), h.a(4));
        hVar.e = 4;
        ServiceConnection serviceConnection = hVar.h;
        if (serviceConnection != null) {
            serviceConnection.onServiceConnected(hVar.f, hVar.g);
        }
    }
}
