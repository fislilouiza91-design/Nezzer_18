package tu1;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class h {
    public g a;
    public g b;

    public final synchronized void a(g gVar) {
        try {
            g gVar2 = this.b;
            if (gVar2 != null) {
                gVar2.c = gVar;
                this.b = gVar;
            } else {
                if (this.a != null) {
                    throw new IllegalStateException("Head present, but no tail");
                }
                this.b = gVar;
                this.a = gVar;
            }
            notifyAll();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized g b() {
        g gVar;
        gVar = this.a;
        if (gVar != null) {
            g gVar2 = gVar.c;
            this.a = gVar2;
            if (gVar2 == null) {
                this.b = null;
            }
        }
        return gVar;
    }

    public final synchronized g c() throws InterruptedException {
        try {
            if (this.a == null) {
                wait(1000);
            }
        } catch (Throwable th) {
            throw th;
        }
        return b();
    }
}
