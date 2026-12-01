package com.uc.webview.export.multiprocess;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f49328a;

    public d(h hVar) {
        this.f49328a = hVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        h hVar = this.f49328a;
        if (hVar.f49337d) {
            com.uc.webview.export.multiprocess.helper.d.b(hVar.f49344k, "unbindService %s", hVar.f49339f);
            try {
                hVar.f49334a.unbindService(hVar);
            } catch (Throwable unused) {
            }
            hVar.f49337d = false;
        }
    }
}
