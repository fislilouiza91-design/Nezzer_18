package tu1;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f69762a = new h();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f69763b;

    public a(c cVar) {
        this.f69763b = cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        g gVarB = this.f69762a.b();
        if (gVarB == null) {
            throw new IllegalStateException("No pending post available");
        }
        this.f69763b.c(gVarB);
    }
}
