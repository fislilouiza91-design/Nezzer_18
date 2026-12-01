package gr;

import android.net.Uri;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.config.AdcConfigManager;
import dr.f;
import dr.g;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e extends er.d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // er.d
    public final boolean a(@NotNull g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-83965480") ? ((Boolean) iSurgeon.surgeon$dispatch("-83965480", new Object[]{this, gVar})).booleanValue() : AdcConfigManager.a.e("enable_UPR_preload", true);
    }

    @Override // er.d
    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1953001328") ? (String) iSurgeon.surgeon$dispatch("-1953001328", new Object[]{this}) : "preInject";
    }

    @Override // er.d
    public final void c(@NotNull g gVar, @NotNull f fVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "590129117")) {
            iSurgeon.surgeon$dispatch("590129117", new Object[]{this, gVar, fVar});
            return;
        }
        Uri uriE = gVar.e();
        dr.c cVarA = dr.a.a.a();
        if (cVarA != null) {
            cVarA.a(uriE);
        }
    }
}
