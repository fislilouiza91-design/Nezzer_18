package oc;

import androidx.annotation.NonNull;
import com.alibaba.aliexpress.gundam.ocean.GdmHttpItemCache;
import com.alibaba.aliexpress.gundam.ocean.GdmNetworkProtocol;
import com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import ec.k;
import ec.m;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c implements ec.e.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ GdmOceanNetScene f15060a;

    public c(GdmOceanNetScene gdmOceanNetScene) {
        this.f15060a = gdmOceanNetScene;
    }

    @Override // ec.e.b
    public final void a(@NonNull k kVar, @NonNull ec.e eVar, @NonNull ec.g.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "209120336")) {
            iSurgeon.surgeon$dispatch("209120336", new Object[]{this, kVar, eVar, aVar});
            return;
        }
        kc.a.a(kVar.b(), eVar.a().f13110g ? eVar.a().f13108e : eVar.a().f13107d.getHost(), kVar instanceof m ? GdmNetworkProtocol.accs : GdmNetworkProtocol.https, aVar);
        GdmOceanNetScene gdmOceanNetScene = this.f15060a;
        eVar.k(GdmHttpItemCache.e(aVar, gdmOceanNetScene.getReqId()));
        ec.e.b bVarB = ic.a.c().b();
        if (bVarB != null) {
            bVarB.a(kVar, eVar, aVar);
        }
        ec.g extraHeaders = gdmOceanNetScene.getExtraHeaders();
        if (extraHeaders != null) {
            for (int i10 = 0; i10 < extraHeaders.g(); i10++) {
                aVar.a(extraHeaders.b(i10), extraHeaders.h(i10));
            }
        }
        if (gdmOceanNetScene.isNeedAddMteeHeader()) {
            kc.c.a(gdmOceanNetScene, aVar);
        }
    }
}
