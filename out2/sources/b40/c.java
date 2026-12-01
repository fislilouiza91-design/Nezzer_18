package b40;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final void a(HashMap map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1374347332")) {
            iSurgeon.surgeon$dispatch("1374347332", new Object[]{this, "AEPLFatigueWrite", map});
        } else {
            b.b("AEPLFatigueWrite", map);
        }
    }
}
