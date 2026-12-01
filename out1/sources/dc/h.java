package dc;

import com.alibaba.aliexpress.gundam.init.GdmNetConfig;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import mtopsdk.mtop.intf.Mtop;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Mtop f12910a;

    public h(Mtop mtop) {
        this.f12910a = mtop;
    }

    public final void a(Mtop mtop) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1457501740")) {
            iSurgeon.surgeon$dispatch("1457501740", new Object[]{this, mtop});
        } else if (o.a()) {
            com.aliexpress.service.utils.l.e("Network.GdmNetConfig", "setMtopCustomDomain, mtopInstance onCoreTaskFinish, add filter success", new Object[0]);
            GdmNetConfig.c(this.f12910a);
        }
    }

    public final void b(Mtop mtop) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-871883040")) {
            iSurgeon.surgeon$dispatch("-871883040", new Object[]{this, mtop});
        } else {
            if (o.a()) {
                return;
            }
            com.aliexpress.service.utils.l.e("Network.GdmNetConfig", "setMtopCustomDomain, mtopInstance onInitFinish, add filter success", new Object[0]);
            GdmNetConfig.c(this.f12910a);
        }
    }
}
