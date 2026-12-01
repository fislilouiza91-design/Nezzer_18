package xi1;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class p implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q f73080a;

    public p(q qVar) {
        this.f73080a = qVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f73080a.f73082b) {
            try {
                b bVar = this.f73080a.f73083c;
                if (bVar != null) {
                    bVar.b();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
