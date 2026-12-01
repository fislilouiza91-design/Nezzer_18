package gr;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.manifest.provider.assets.AssetsBizManifestProvider;
import com.aliexpress.adc.utils.TaskUtil;
import dr.f;
import dr.g;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a extends er.d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static void e(g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-353240518")) {
            iSurgeon.surgeon$dispatch("-353240518", new Object[]{gVar});
        } else {
            AssetsBizManifestProvider.a.b(gVar.f());
        }
    }

    @Override // er.d
    public final boolean a(@NotNull g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1479024866")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1479024866", new Object[]{this, gVar})).booleanValue();
        }
        String strJ = er.a.a.j(gVar.e());
        return strJ != null && com.aliexpress.adc.config.c.d.s(strJ) && gVar.k() && !gVar.j();
    }

    @Override // er.d
    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1472098886") ? (String) iSurgeon.surgeon$dispatch("1472098886", new Object[]{this}) : "assetsManifestPreFetch";
    }

    @Override // er.d
    public final void c(@NotNull g gVar, @NotNull f fVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-291411865")) {
            iSurgeon.surgeon$dispatch("-291411865", new Object[]{this, gVar, fVar});
        } else {
            TaskUtil.a.i(new com.aliexpress.module.home.v4.viewholder.g(gVar, 3), "AssetsManifestPreFetchProcessor#onProcess");
        }
    }
}
