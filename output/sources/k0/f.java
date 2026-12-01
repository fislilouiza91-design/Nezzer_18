package k0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static sr.d f57400a;

    public static void a(sr.d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1856165495")) {
            iSurgeon.surgeon$dispatch("1856165495", new Object[]{dVar});
        } else {
            f57400a = dVar;
        }
    }

    public static boolean b(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-122191251")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-122191251", new Object[]{str})).booleanValue();
        }
        sr.d dVar = f57400a;
        return dVar != null && dVar.a(str);
    }

    public static boolean c(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1620395579")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1620395579", new Object[]{str})).booleanValue();
        }
        sr.d dVar = f57400a;
        return dVar != null && dVar.b(str);
    }

    public static boolean d(String str, g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2100540055")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2100540055", new Object[]{gVar, str})).booleanValue();
        }
        sr.d dVar = f57400a;
        return dVar != null && dVar.c(str, gVar);
    }
}
