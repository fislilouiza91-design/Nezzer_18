package tu1;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class a implements Runnable {
    public final h a = new h();
    public final c b;

    public a(c cVar) {
        this.b = cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        g gVarB = this.a.b();
        if (gVarB == null) {
            throw new IllegalStateException("No pending post available");
        }
        this.b.c(gVarB);
    }
}
