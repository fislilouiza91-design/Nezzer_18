package i5;

import com.ahe.android.hybridengine.optimize.view.AHEOptimizeNativeScrollIndicator;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d extends e5.d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // e5.d
    public final boolean c(p4.c cVar) {
        double dG;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1998864684")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1998864684", new Object[]{this, cVar})).booleanValue();
        }
        if (cVar.b() != 5288751146867425108L) {
            return false;
        }
        AHEOptimizeNativeScrollIndicator aHEOptimizeNativeScrollIndicator = (AHEOptimizeNativeScrollIndicator) this.f13039a.d();
        p4.l lVar = (p4.l) cVar;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1982743043")) {
            dG = ((Double) iSurgeon2.surgeon$dispatch("1982743043", new Object[]{this, lVar})).doubleValue();
        } else {
            int i10 = lVar.f().f5046a - lVar.i().f5046a;
            dG = i10 > 0 ? ((double) lVar.g()) / ((double) i10) : 0.0d;
        }
        aHEOptimizeNativeScrollIndicator.refreshScrollIndicator(dG);
        return true;
    }
}
