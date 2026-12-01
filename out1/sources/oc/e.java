package oc;

import com.alibaba.aliexpress.gundam.netengine.config.GdmEngineMode;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import ec.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ec.f f15068a;

    public e(ec.f fVar) {
        this.f15068a = fVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        l lVar;
        ec.f fVar = this.f15068a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1830653173")) {
            iSurgeon.surgeon$dispatch("1830653173", new Object[]{this});
            return;
        }
        try {
            rc.c cVarG = ic.a.c().g();
            if (cVarG == null || (lVar = fVar.f13128c) == null) {
                return;
            }
            rc.d dVar = new rc.d();
            String str = lVar.f13148a;
            if (str == null) {
                str = fVar.f13135j;
            }
            dVar.f15650a = str;
            dVar.f15652c = lVar.f13150c;
            dVar.f15651b = fVar.f13127b;
            dVar.f15653d = lVar.f13153f;
            dVar.f15657h = lVar.f13154g;
            dVar.f15654e = lVar.f13152e;
            dVar.f15656g = lVar.f13158k;
            dVar.f15655f = lVar.f13157j;
            GdmEngineMode gdmEngineMode = lVar.f13151d;
            if (gdmEngineMode != null) {
                dVar.f15658i = gdmEngineMode.name();
            }
            l lVar2 = fVar.f13128c;
            dVar.f15659j = lVar2.f13149b;
            dVar.f15660k = lVar2.f13159l;
            dVar.f15661l = lVar2.f13160m;
            cVarG.c(dVar);
        } catch (Exception e10) {
            com.aliexpress.service.utils.l.d("Network.GdmNetApiImpl", e10, new Object[0]);
        }
    }
}
