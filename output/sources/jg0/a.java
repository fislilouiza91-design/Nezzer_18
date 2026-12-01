package jg0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static y51.a a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1105777084")) {
            return (y51.a) iSurgeon.surgeon$dispatch("1105777084", new Object[0]);
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        return (InstrumentAPI.support(iSurgeon2, "-186731762") ? (y51.a.C1081a) iSurgeon2.surgeon$dispatch("-186731762", new Object[0]) : y51.a.d().b().f().j().i().c().d().e().h().g()).a();
    }
}
