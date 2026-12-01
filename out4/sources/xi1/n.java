package xi1;

import com.google.android.gms.tasks.RuntimeExecutionException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class n implements Runnable {
    public final /* synthetic */ g a;
    public final /* synthetic */ o b;

    public n(o oVar, g gVar) {
        this.b = oVar;
        this.a = gVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        o oVar = this.b;
        try {
            g gVar = (g) oVar.b.a(this.a);
            if (gVar == null) {
                oVar.onFailure(new NullPointerException("Continuation returned null"));
                return;
            }
            y yVar = i.b;
            gVar.f(yVar, oVar);
            gVar.d(yVar, oVar);
            gVar.a(yVar, oVar);
        } catch (RuntimeExecutionException e) {
            if (e.getCause() instanceof Exception) {
                oVar.c.r((Exception) e.getCause());
            } else {
                oVar.c.r(e);
            }
        } catch (Exception e2) {
            oVar.c.r(e2);
        }
    }
}
