package tu1;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public g f69800a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public g f69801b;

    public final synchronized void a(g gVar) {
        try {
            g gVar2 = this.f69801b;
            if (gVar2 != null) {
                gVar2.f69799c = gVar;
                this.f69801b = gVar;
            } else {
                if (this.f69800a != null) {
                    throw new IllegalStateException("Head present, but no tail");
                }
                this.f69801b = gVar;
                this.f69800a = gVar;
            }
            notifyAll();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized g b() {
        g gVar;
        gVar = this.f69800a;
        if (gVar != null) {
            g gVar2 = gVar.f69799c;
            this.f69800a = gVar2;
            if (gVar2 == null) {
                this.f69801b = null;
            }
        }
        return gVar;
    }

    public final synchronized g c() throws InterruptedException {
        try {
            if (this.f69800a == null) {
                wait(1000);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return b();
    }
}
