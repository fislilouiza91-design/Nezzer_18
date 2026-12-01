package vx1;

import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.util.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class d implements Runnable {
    public final /* synthetic */ cy1.c a;
    public final /* synthetic */ e b;

    public d(e eVar, cy1.c cVar) {
        this.b = eVar;
        this.a = cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        cy1.c cVar = this.a;
        e eVar = this.b;
        try {
            hx1.a aVar = eVar.a;
            hx1.a aVar2 = eVar.a;
            f fVar = aVar.g;
            fVar.getClass();
            fVar.M = f.e();
            f fVar2 = aVar2.g;
            fVar2.T0 = System.currentTimeMillis();
            mtopsdk.mtop.util.c.a(fVar2.p1, "bizRspProcessStart", "");
            aVar2.g.Z0 = cVar.g;
            aVar2.c = e.b(eVar, cVar);
            by1.f fVar3 = cVar.i;
            if (fVar3 != null) {
                f fVar4 = aVar2.g;
                fVar4.B = true;
                fVar4.C = fVar3.a;
                fVar4.D = fVar3.b;
                fVar4.C0 = fVar3.j;
            }
            eVar.b.c(aVar2);
        } catch (Throwable th) {
            TBSdkLog.e("mtopsdk.StreamNetworkCallbackAdapter", eVar.a.h, "onFinish failed.", th);
        }
    }
}
