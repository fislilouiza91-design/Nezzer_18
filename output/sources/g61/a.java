package g61;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class a implements dc.d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // dc.d
    public final void a(HashMap map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2075175768")) {
            iSurgeon.surgeon$dispatch("2075175768", new Object[]{this, map});
        } else if ("1".equals(ib0.a.c().n("af", "0"))) {
            map.put("af", "1");
        }
    }
}
