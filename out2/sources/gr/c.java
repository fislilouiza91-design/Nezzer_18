package gr;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import dr.f;
import dr.g;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c extends er.d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // er.d
    public final boolean a(@NotNull g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1606268156") ? ((Boolean) iSurgeon.surgeon$dispatch("1606268156", new Object[]{this, gVar})).booleanValue() : gVar.c();
    }

    @Override // er.d
    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "507315436") ? (String) iSurgeon.surgeon$dispatch("507315436", new Object[]{this}) : "checkPreRender";
    }

    @Override // er.d
    public final void c(@NotNull g gVar, @NotNull f fVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-800390655")) {
            iSurgeon.surgeon$dispatch("-800390655", new Object[]{this, gVar, fVar});
        } else {
            fVar.g(gVar.c());
        }
    }
}
