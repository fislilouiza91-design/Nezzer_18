package vl1;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class g<TResult> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final wl1.g<TResult> f71564a = new wl1.g<>();

    public final void a(Exception exc) {
        wl1.g<TResult> gVar = this.f71564a;
        synchronized (gVar.f72223a) {
            try {
                if (!gVar.f72224b) {
                    gVar.f72224b = true;
                    gVar.f72226d = exc;
                    gVar.f72223a.notifyAll();
                    gVar.f();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void b(TResult tresult) {
        wl1.g<TResult> gVar = this.f71564a;
        synchronized (gVar.f72223a) {
            try {
                if (!gVar.f72224b) {
                    gVar.f72224b = true;
                    gVar.f72225c = tresult;
                    gVar.f72223a.notifyAll();
                    gVar.f();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
