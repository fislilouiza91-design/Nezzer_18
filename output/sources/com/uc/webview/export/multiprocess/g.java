package com.uc.webview.export.multiprocess;

import android.content.ServiceConnection;
import android.os.Looper;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class g implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f49332a;

    public g(h hVar) {
        this.f49332a = hVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        h hVar = this.f49332a;
        com.uc.webview.export.multiprocess.helper.d.a(4, hVar.f49344k, "onServiceDisconnectedOnLauncherThread", null);
        com.uc.webview.export.multiprocess.helper.d.b(hVar.f49344k, "state changed: %s -> %s", h.a(hVar.f49338e), h.a(5));
        hVar.f49338e = 5;
        ServiceConnection serviceConnection = hVar.f49341h;
        if (serviceConnection != null) {
            serviceConnection.onServiceDisconnected(hVar.f49339f);
        }
        if (Looper.myLooper() != hVar.f49336c.getLooper()) {
            hVar.f49336c.post(new d(hVar));
        } else if (hVar.f49337d) {
            com.uc.webview.export.multiprocess.helper.d.b(hVar.f49344k, "unbindService %s", hVar.f49339f);
            try {
                hVar.f49334a.unbindService(hVar);
            } catch (Throwable unused) {
            }
            hVar.f49337d = false;
        }
    }
}
