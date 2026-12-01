package tu1;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f69764a = new h();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f69765b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile boolean f69766c;

    public b(c cVar) {
        this.f69765b = cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        while (true) {
            try {
                try {
                    g gVarC = this.f69764a.c();
                    if (gVarC == null) {
                        synchronized (this) {
                            gVarC = this.f69764a.b();
                            if (gVarC == null) {
                                this.f69766c = false;
                                this.f69766c = false;
                                return;
                            }
                        }
                    }
                    this.f69765b.c(gVarC);
                } catch (InterruptedException unused) {
                    Thread.currentThread().getName();
                    this.f69766c = false;
                    return;
                }
            } catch (Throwable th2) {
                this.f69766c = false;
                throw th2;
            }
        }
    }
}
