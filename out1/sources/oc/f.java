package oc;

import com.alibaba.aliexpress.gundam.ocean.net.GdmNetApiImpl;
import com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.l;
import java.util.Properties;
import ke.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class f implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ec.f f15069a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ GdmOceanNetScene f15070b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ GdmNetApiImpl f15071c;

    public f(GdmNetApiImpl gdmNetApiImpl, GdmOceanNetScene gdmOceanNetScene, ec.f fVar) {
        this.f15071c = gdmNetApiImpl;
        this.f15069a = fVar;
        this.f15070b = gdmOceanNetScene;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "23198710")) {
            iSurgeon.surgeon$dispatch("23198710", new Object[]{this});
            return;
        }
        rc.c cVarG = ic.a.c().g();
        ec.f fVar = this.f15069a;
        if (cVarG != null) {
            cVarG.b(fVar.f13128c.f13148a);
        }
        try {
            Properties propertiesD = GdmNetApiImpl.d(this.f15071c, this.f15070b, fVar);
            propertiesD.put("isFromCache", Boolean.valueOf(fVar.f13128c.f13159l));
            propertiesD.put("hasSentRequest", Boolean.valueOf(fVar.f13128c.f13160m));
            i.d("Network_Success", propertiesD);
        } catch (Throwable th2) {
            l.c("Network.GdmNetApiImpl", "trackSuccess error" + th2.toString(), new Object[0]);
        }
    }
}
