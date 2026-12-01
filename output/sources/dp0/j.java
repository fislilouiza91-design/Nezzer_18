package dp0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class j {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "222038334") ? ((Boolean) iSurgeon.surgeon$dispatch("222038334", new Object[]{this, "showScanCardTip", Boolean.TRUE})).booleanValue() : ib0.a.c().a("showScanCardTip", true);
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "628804641")) {
            iSurgeon.surgeon$dispatch("628804641", new Object[]{this, "showScanCardTip", Boolean.FALSE});
        } else {
            ib0.a.c().u("showScanCardTip", false);
        }
    }
}
