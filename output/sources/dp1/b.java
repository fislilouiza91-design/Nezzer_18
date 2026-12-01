package dp1;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b implements h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // dp1.h
    public final gn1.g a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "772220669")) {
            return (gn1.g) iSurgeon.surgeon$dispatch("772220669", new Object[]{this});
        }
        return null;
    }
}
