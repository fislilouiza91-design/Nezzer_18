package wl1;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g f72210a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c f72211b;

    public b(c cVar, g gVar) {
        this.f72211b = cVar;
        this.f72210a = gVar;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f72211b.f72214c) {
            this.f72211b.f72212a.onComplete(this.f72210a);
        }
    }
}
