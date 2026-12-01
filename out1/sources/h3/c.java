package h3;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static d a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1718560161")) {
            return (d) iSurgeon.surgeon$dispatch("1718560161", new Object[0]);
        }
        a aVar = new a();
        aVar.f13638a = null;
        aVar.f13639b = false;
        return aVar;
    }

    public static d b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "57186337")) {
            return (d) iSurgeon.surgeon$dispatch("57186337", new Object[0]);
        }
        b bVar = new b();
        bVar.f13642b = 0L;
        bVar.f13643c = false;
        bVar.f13644d = 0L;
        return bVar;
    }
}
