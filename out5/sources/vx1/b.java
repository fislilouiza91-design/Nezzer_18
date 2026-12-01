package vx1;

import androidx.annotation.NonNull;
import mtopsdk.mtop.common.MtopCallback$MtopFinishListener;
import mtopsdk.mtop.common.MtopCallback$MtopHeaderListener;
import mtopsdk.mtop.common.MtopNetworkProp;
import mtopsdk.mtop.intf.Mtop;
import mtopsdk.mtop.util.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b implements by1.e {
    public final MtopCallback$MtopFinishListener a;
    public final MtopCallback$MtopHeaderListener b;
    public final hx1.a c;
    public final mx1.b d;

    public b(@NonNull hx1.a aVar) {
        this.c = aVar;
        if (aVar != null) {
            Mtop mtop = aVar.a;
            if (mtop != null) {
                this.d = mtop.d.D;
            }
            mtopsdk.mtop.common.b bVar = aVar.e;
            if (bVar instanceof MtopCallback$MtopHeaderListener) {
                this.b = (MtopCallback$MtopHeaderListener) bVar;
            }
            if (bVar instanceof MtopCallback$MtopFinishListener) {
                this.a = (MtopCallback$MtopFinishListener) bVar;
            }
        }
    }

    @Override // by1.e
    public final void a(cy1.c cVar) {
        Object obj = cVar.a.q;
        hx1.a aVar = this.c;
        f fVar = aVar.g;
        fVar.getClass();
        fVar.L = f.e();
        MtopNetworkProp mtopNetworkProp = aVar.d;
        mtopNetworkProp.reqContext = obj;
        a aVar2 = new a(this, cVar, obj);
        if (mtopNetworkProp.useThreadSwitchOpt) {
            aVar2.run();
        } else {
            nx1.a.d(mtopNetworkProp.handler, mtopNetworkProp.executorService, aVar2, aVar.h.hashCode());
        }
    }
}
