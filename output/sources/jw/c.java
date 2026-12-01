package jw;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "21589886")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("21589886", new Object[]{this})).booleanValue();
        }
        try {
            return j61.a.b().k();
        } catch (Throwable th2) {
            if (vw.e.f71779a.f()) {
                StringBuilder sb2 = new StringBuilder("HomeFlowLog_New: ");
                sb2.append("[LoginState] Sky.isLogined threw: " + th2.getClass().getSimpleName() + ": " + th2.getMessage());
                System.out.println((Object) sb2.toString());
            }
            return false;
        }
    }
}
