package er;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import dr.g;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public abstract class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public abstract boolean a(@NotNull g gVar);

    @NotNull
    public String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1685265049") ? (String) iSurgeon.surgeon$dispatch("-1685265049", new Object[]{this}) : InitSecurityBridge.BLANK_STRING;
    }

    public abstract void c(@NotNull g gVar, @NotNull dr.f fVar);

    public final void d(@NotNull g gVar, @NotNull dr.f fVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-264645883")) {
            iSurgeon.surgeon$dispatch("-264645883", new Object[]{this, gVar, fVar});
        } else if (!a(gVar)) {
            fVar.h(false);
        } else {
            c(gVar, fVar);
            fVar.h(true);
        }
    }
}
