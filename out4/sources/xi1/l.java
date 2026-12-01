package xi1;

import com.google.android.gms.tasks.RuntimeExecutionException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class l implements Runnable {
    public final /* synthetic */ g a;
    public final /* synthetic */ m b;

    public l(m mVar, g gVar) {
        this.b = mVar;
        this.a = gVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        g gVar = this.a;
        boolean zM = gVar.m();
        m mVar = this.b;
        if (zM) {
            mVar.c.t();
            return;
        }
        try {
            mVar.c.s(mVar.b.a(gVar));
        } catch (RuntimeExecutionException e) {
            if (e.getCause() instanceof Exception) {
                mVar.c.r((Exception) e.getCause());
            } else {
                mVar.c.r(e);
            }
        } catch (Exception e2) {
            mVar.c.r(e2);
        }
    }
}
