package k61;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.sky.user.manager.c0;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class h implements em.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final void a(String str, HashMap map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "440066710")) {
            iSurgeon.surgeon$dispatch("440066710", new Object[]{this, str, map});
            return;
        }
        q61.g gVarF = c0.g().f();
        if (gVarF != null) {
            gVarF.a(str, map);
        }
    }

    public final void b(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1726888298")) {
            iSurgeon.surgeon$dispatch("1726888298", new Object[]{this, str});
            return;
        }
        q61.d dVarC = c0.g().c();
        if (dVarC != null) {
            dVarC.b(str);
        }
    }

    public final void c(HashMap map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1914583291")) {
            iSurgeon.surgeon$dispatch("-1914583291", new Object[]{this, map});
            return;
        }
        q61.g gVarF = c0.g().f();
        if (gVarF != null) {
            gVarF.c(map);
        }
    }

    public final void d(String str, String str2, HashMap map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1627222554")) {
            iSurgeon.surgeon$dispatch("-1627222554", new Object[]{this, str, str2, map});
        } else {
            com.aliexpress.sky.user.util.c0.o(str, str2, map);
        }
    }
}
