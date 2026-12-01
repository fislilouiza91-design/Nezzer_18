package com.uc.webview.export.multiprocess;

import android.content.ServiceConnection;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class e implements Runnable {
    public final /* synthetic */ h a;

    public e(h hVar) {
        this.a = hVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        h hVar = this.a;
        ServiceConnection serviceConnection = hVar.h;
        if (serviceConnection != null) {
            serviceConnection.onServiceConnected(hVar.f, hVar.g);
        }
    }
}
