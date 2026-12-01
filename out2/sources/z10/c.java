package z10;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final long a = System.currentTimeMillis();

    @Nullable
    public n b;

    @Nullable
    public o c;

    public final synchronized void a(@NotNull o oVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1843866109")) {
            iSurgeon.surgeon$dispatch("1843866109", new Object[]{this, oVar});
            return;
        }
        n nVar = this.b;
        if (nVar != null) {
            oVar.a(nVar);
        } else {
            this.c = oVar;
        }
    }

    public final long b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1490031640") ? ((Long) iSurgeon.surgeon$dispatch("-1490031640", new Object[]{this})).longValue() : this.a;
    }

    public final synchronized void c(@NotNull n nVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1982897953")) {
            iSurgeon.surgeon$dispatch("1982897953", new Object[]{this, nVar});
            return;
        }
        kotlin.jvm.internal.i.f(nVar, "result");
        o oVar = this.c;
        if (oVar != null) {
            oVar.a(nVar);
        } else {
            this.b = nVar;
        }
    }
}
