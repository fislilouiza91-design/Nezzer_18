package wl1;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b implements Runnable {
    public final /* synthetic */ g a;
    public final /* synthetic */ c b;

    public b(c cVar, g gVar) {
        this.b = cVar;
        this.a = gVar;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.b.c) {
            this.b.a.onComplete(this.a);
        }
    }
}
