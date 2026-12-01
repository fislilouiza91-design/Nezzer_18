package q5;

import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.model.AHELongSparseArray;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AHELongSparseArray<Map<String, Integer>> f15409a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public f f15410b;

    public final AHELongSparseArray<Map<String, Integer>> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1925383239") ? (AHELongSparseArray) iSurgeon.surgeon$dispatch("-1925383239", new Object[]{this}) : this.f15409a;
    }

    public final boolean b(int i10, b bVar, AHERuntimeContext aHERuntimeContext) {
        boolean z10 = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1424501161")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1424501161", new Object[]{this, Integer.valueOf(i10), bVar, aHERuntimeContext})).booleanValue();
        }
        if (i10 == 0) {
            return true;
        }
        int iC = bVar.c();
        short sH = bVar.h();
        if (sH < 0) {
            aHERuntimeContext.f().f5156c.add(new com.ahe.android.hybridengine.h.a("Pipeline", "Pipeline_Stage_Load_Binary", 70012, "totalSize < 0"));
            return false;
        }
        this.f15409a = new AHELongSparseArray<>(sH);
        int i11 = 0;
        while (i11 < sH) {
            long jG = bVar.g();
            byte bD = bVar.d();
            if (bD <= 0) {
                aHERuntimeContext.f().f5156c.add(new com.ahe.android.hybridengine.h.a("Pipeline", "Pipeline_Stage_Load_Binary", 70011, "count <= 0"));
                return z10;
            }
            HashMap map = new HashMap(bD);
            for (int i12 = 0; i12 < bD; i12++) {
                map.put(this.f15410b.a(bVar.g()), Integer.valueOf(bVar.f()));
            }
            this.f15409a.put(jG, map);
            i11++;
            z10 = false;
        }
        if (bVar.c() - iC == i10) {
            return true;
        }
        aHERuntimeContext.f().f5156c.add(new com.ahe.android.hybridengine.h.a("Pipeline", "Pipeline_Stage_Load_Binary", 70011, "reader.getPos() - startPos != length"));
        return false;
    }
}
