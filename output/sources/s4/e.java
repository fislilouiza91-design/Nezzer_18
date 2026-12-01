package s4;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f67937a = new HashMap();

    public final d a(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "909366772")) {
            return (d) iSurgeon.surgeon$dispatch("909366772", new Object[]{this, str});
        }
        d dVar = (d) this.f67937a.get(str);
        return dVar == null ? d.H() : dVar;
    }

    public final void b(String str, d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-975576465")) {
            iSurgeon.surgeon$dispatch("-975576465", new Object[]{this, str, dVar});
            return;
        }
        HashMap map = this.f67937a;
        if (dVar == null) {
            map.remove(str);
        } else {
            map.put(str, dVar);
        }
    }

    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "46707621")) {
            return (String) iSurgeon.surgeon$dispatch("46707621", new Object[]{this});
        }
        return "AHEScriptVarObject" + this.f67937a.toString();
    }
}
