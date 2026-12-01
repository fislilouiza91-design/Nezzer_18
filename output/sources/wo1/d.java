package wo1;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class d<T> extends va0.a<T> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public h f72270a;

    @Override // com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene
    public final void asyncRequest(b61.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1348467781")) {
            iSurgeon.surgeon$dispatch("1348467781", new Object[]{this, bVar});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-725262625")) {
            iSurgeon2.surgeon$dispatch("-725262625", new Object[]{this});
        } else {
            this.f72270a = null;
            this.f72270a = h.c(this);
        }
        super.asyncRequest(bVar);
    }

    public ec.g b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "311241898") ? (ec.g) iSurgeon.surgeon$dispatch("311241898", new Object[]{this}) : super.getExtraHeaders();
    }

    @Override // com.alibaba.aliexpress.gundam.ocean.netscene.e
    public final ec.g getExtraHeaders() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "800060091")) {
            return (ec.g) iSurgeon.surgeon$dispatch("800060091", new Object[]{this});
        }
        h hVar = this.f72270a;
        return hVar == null ? b() : hVar.f72283b;
    }
}
