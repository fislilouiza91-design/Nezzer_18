package com.uc.webview.export.multiprocess;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class d implements Runnable {
    public final /* synthetic */ h a;

    public d(h hVar) {
        this.a = hVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        h hVar = this.a;
        if (hVar.d) {
            com.uc.webview.export.multiprocess.helper.d.b(hVar.k, "unbindService %s", hVar.f);
            try {
                hVar.a.unbindService(hVar);
            } catch (Throwable unused) {
            }
            hVar.d = false;
        }
    }
}
