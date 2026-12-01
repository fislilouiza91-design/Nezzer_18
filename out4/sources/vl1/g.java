package vl1;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class g<TResult> {
    public final wl1.g<TResult> a = new wl1.g<>();

    public final void a(Exception exc) {
        wl1.g<TResult> gVar = this.a;
        synchronized (gVar.a) {
            try {
                if (!gVar.b) {
                    gVar.b = true;
                    gVar.d = exc;
                    gVar.a.notifyAll();
                    gVar.f();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b(TResult tresult) {
        wl1.g<TResult> gVar = this.a;
        synchronized (gVar.a) {
            try {
                if (!gVar.b) {
                    gVar.b = true;
                    gVar.c = tresult;
                    gVar.a.notifyAll();
                    gVar.f();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
