package q5;

import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.q;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public n5.e f15405a;

    public final n5.e a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-365214034") ? (n5.e) iSurgeon.surgeon$dispatch("-365214034", new Object[]{this}) : this.f15405a;
    }

    public final void b(int i10, b bVar, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1664325951")) {
            ((Boolean) iSurgeon.surgeon$dispatch("1664325951", new Object[]{this, Integer.valueOf(i10), bVar, aHERuntimeContext})).getClass();
            return;
        }
        if (i10 == 0) {
            return;
        }
        n5.e eVarA = new h().a(bVar, aHERuntimeContext);
        this.f15405a = eVarA;
        if (eVarA == null) {
            q.b("Pipeline", "Pipeline_Stage_Load_Binary", 70036, aHERuntimeContext.f().f5156c);
        }
    }
}
