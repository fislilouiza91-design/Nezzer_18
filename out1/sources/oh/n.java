package oh;

import com.alibaba.analytics.core.sync.UploadMode;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class n implements nh.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.alibaba.analytics.core.sync.c f15155a;

    public n(com.alibaba.analytics.core.sync.c cVar) {
        this.f15155a = cVar;
    }

    @Override // nh.a
    public final void a(long j10, long j11) {
        if (com.alibaba.analytics.core.config.d.f8894a) {
            synchronized (this.f15155a.f9003h) {
                n nVar = this.f15155a.f8999d;
                if (nVar != null) {
                    nh.b.f14890f.f14896c.remove(nVar);
                }
                try {
                    fh.c.E.r();
                } catch (Throwable th2) {
                    ph.e.h(null, th2, new Object[0]);
                }
            }
            return;
        }
        ph.e.f("RealTimeMode", "count", Long.valueOf(j10), "dbSize", Long.valueOf(j11));
        if (j10 <= 0 || j11 <= 0) {
            return;
        }
        UploadMode uploadMode = UploadMode.REALTIME;
        com.alibaba.analytics.core.sync.c cVar = this.f15155a;
        if (uploadMode == cVar.f8997b) {
            ph.o oVarB = ph.o.b();
            p pVar = this.f15155a.f9000e;
            oVarB.getClass();
            cVar.f8998c = ph.o.c(null, pVar, 0L);
        }
    }
}
