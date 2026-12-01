package com.uc.webview.export.multiprocess;

import android.content.ServiceConnection;
import android.os.Looper;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class g implements Runnable {
    public final /* synthetic */ h a;

    public g(h hVar) {
        this.a = hVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        h hVar = this.a;
        com.uc.webview.export.multiprocess.helper.d.a(4, hVar.k, "onServiceDisconnectedOnLauncherThread", null);
        com.uc.webview.export.multiprocess.helper.d.b(hVar.k, "state changed: %s -> %s", h.a(hVar.e), h.a(5));
        hVar.e = 5;
        ServiceConnection serviceConnection = hVar.h;
        if (serviceConnection != null) {
            serviceConnection.onServiceDisconnected(hVar.f);
        }
        if (Looper.myLooper() != hVar.c.getLooper()) {
            hVar.c.post(new d(hVar));
        } else if (hVar.d) {
            com.uc.webview.export.multiprocess.helper.d.b(hVar.k, "unbindService %s", hVar.f);
            try {
                hVar.a.unbindService(hVar);
            } catch (Throwable unused) {
            }
            hVar.d = false;
        }
    }
}
