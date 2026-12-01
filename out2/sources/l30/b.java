package l30;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;
import t30.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public volatile b40.c a;

    public static class a {
        public static final b a = new b();
    }

    public static b a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2127434553") ? (b) iSurgeon.surgeon$dispatch("2127434553", new Object[0]) : a.a;
    }

    public final void b(b40.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1313149301")) {
            iSurgeon.surgeon$dispatch("1313149301", new Object[]{this, cVar});
        } else {
            this.a = cVar;
        }
    }

    public final void c(HashMap map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-317561829")) {
            iSurgeon.surgeon$dispatch("-317561829", new Object[]{this, "AEPLFatigueWrite", map});
            return;
        }
        try {
            b40.c cVar = this.a;
            if (cVar != null) {
                cVar.a(map);
            }
        } catch (Throwable th) {
            f.h("FatigueTrackManager.track error.", th);
        }
    }
}
