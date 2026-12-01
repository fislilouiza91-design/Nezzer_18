package wl1;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g f72215a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e f72216b;

    public d(e eVar, g gVar) {
        this.f72216b = eVar;
        this.f72215a = gVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f72216b.f72219c) {
            this.f72216b.f72217a.onFailure(this.f72215a.a());
        }
    }
}
