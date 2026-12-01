package n5;

import com.ahe.android.hybridengine.model.AHELongSparseArray;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AHELongSparseArray<String> f14860a = new AHELongSparseArray<>();

    public static d b(q5.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1791037351")) {
            return (d) iSurgeon.surgeon$dispatch("1791037351", new Object[]{bVar});
        }
        d dVar = new d();
        int iB = bVar.b();
        short sH = bVar.h();
        if (sH == 0) {
            return null;
        }
        for (int i10 = 0; i10 < sH; i10++) {
            long jG = bVar.g();
            short sH2 = bVar.h();
            if (bVar.c() + sH2 > iB) {
                break;
            }
            String str = new String(bVar.a(), bVar.c(), (int) sH2);
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-909700481")) {
                iSurgeon2.surgeon$dispatch("-909700481", new Object[]{dVar, Long.valueOf(jG), str});
            } else {
                dVar.f14860a.put(jG, str);
            }
            bVar.j(sH2);
        }
        return dVar;
    }

    public final String a(long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-197736045") ? (String) iSurgeon.surgeon$dispatch("-197736045", new Object[]{this, Long.valueOf(j10)}) : this.f14860a.get(j10);
    }
}
