package gr;

import android.net.Uri;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.manifest.ManifestManager;
import dr.f;
import dr.g;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b extends er.d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // er.d
    public final boolean a(@NotNull g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2061444492")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("2061444492", new Object[]{this, gVar})).booleanValue();
        }
        return gVar.k() && !gVar.j();
    }

    @Override // er.d
    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1453813156") ? (String) iSurgeon.surgeon$dispatch("-1453813156", new Object[]{this}) : "prefetch";
    }

    @Override // er.d
    public final void c(@NotNull g gVar, @NotNull f fVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-596562287")) {
            iSurgeon.surgeon$dispatch("-596562287", new Object[]{this, gVar, fVar});
            return;
        }
        Uri uriE = gVar.e();
        String strF = gVar.f();
        int iK = ManifestManager.c.b().k(uriE, strF);
        jq.c cVarA = jq.a.a(strF, uriE, iK, !gVar.h());
        fVar.i(iK);
        fVar.f(cVarA.c());
    }
}
