package ec;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final fc.a f13112a = new fc.a();

    public static f a(e eVar) {
        k kVarE;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1987684334")) {
            return (f) iSurgeon.surgeon$dispatch("1987684334", new Object[]{eVar});
        }
        int iB = eVar.b();
        if (iB == 0) {
            kVarE = b.c();
        } else if (iB == 2) {
            kVarE = m.c();
        } else {
            kVarE = iB == 1 ? h.e() : null;
        }
        return kVarE.a(eVar);
    }

    public static fc.a b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1942071990") ? (fc.a) iSurgeon.surgeon$dispatch("-1942071990", new Object[0]) : f13112a;
    }
}
