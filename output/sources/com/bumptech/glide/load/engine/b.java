package com.bumptech.glide.load.engine;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a f41530a;

    public b(a aVar) {
        this.f41530a = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        a aVar = this.f41530a;
        while (!aVar.f41525f) {
            try {
                aVar.b((a.b) aVar.f41523d.remove());
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        }
    }
}
