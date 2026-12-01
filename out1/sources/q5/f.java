package q5;

import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.AHEngine;
import com.ahe.android.hybridengine.model.AHELongSparseArray;
import com.ahe.android.hybridengine.q;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AHELongSparseArray<String> f15414a;

    public final String a(long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1324928309")) {
            return (String) iSurgeon.surgeon$dispatch("-1324928309", new Object[]{this, Long.valueOf(j10)});
        }
        AHELongSparseArray<String> aHELongSparseArray = this.f15414a;
        if (aHELongSparseArray != null && aHELongSparseArray.get(j10) != null) {
            return this.f15414a.get(j10);
        }
        AHEngine.y();
        return null;
    }

    public final boolean b(int i10, b bVar, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "357376921")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("357376921", new Object[]{this, Integer.valueOf(i10), bVar, aHERuntimeContext})).booleanValue();
        }
        if (i10 != 0) {
            int iB = bVar.b();
            short sH = bVar.h();
            if (sH < 0) {
                q.b("Pipeline", "Pipeline_Stage_Load_Binary", 70006, aHERuntimeContext.f().f5156c);
                return false;
            }
            this.f15414a = new AHELongSparseArray<>(sH);
            for (int i11 = 0; i11 < sH; i11++) {
                long jG = bVar.g();
                short sH2 = bVar.h();
                int iC = bVar.c();
                if (sH2 < 0) {
                    q.b("Pipeline", "Pipeline_Stage_Load_Binary", 70005, aHERuntimeContext.f().f5156c);
                    return false;
                }
                if (iC + sH2 > iB) {
                    q.b("Pipeline", "Pipeline_Stage_Load_Binary", 70005, aHERuntimeContext.f().f5156c);
                    return false;
                }
                this.f15414a.put(jG, new String(bVar.a(), bVar.c(), (int) sH2));
                bVar.j(sH2);
            }
        }
        return true;
    }
}
