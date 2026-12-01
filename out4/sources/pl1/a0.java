package pl1;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a0<TResult> {
    public final d a = new d();

    public final void a(Exception exc) {
        d dVar = this.a;
        synchronized (dVar.a) {
            try {
                if (!dVar.b) {
                    dVar.b = true;
                    dVar.d = exc;
                    dVar.a.notifyAll();
                    dVar.a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b(TResult tresult) {
        d dVar = this.a;
        synchronized (dVar.a) {
            try {
                if (!dVar.b) {
                    dVar.b = true;
                    dVar.c = tresult;
                    dVar.a.notifyAll();
                    dVar.a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
