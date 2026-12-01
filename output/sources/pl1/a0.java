package pl1;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a0<TResult> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f65791a = new d();

    public final void a(Exception exc) {
        d dVar = this.f65791a;
        synchronized (dVar.f65797a) {
            try {
                if (!dVar.f65798b) {
                    dVar.f65798b = true;
                    dVar.f65800d = exc;
                    dVar.f65797a.notifyAll();
                    dVar.a();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void b(TResult tresult) {
        d dVar = this.f65791a;
        synchronized (dVar.f65797a) {
            try {
                if (!dVar.f65798b) {
                    dVar.f65798b = true;
                    dVar.f65799c = tresult;
                    dVar.f65797a.notifyAll();
                    dVar.a();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
