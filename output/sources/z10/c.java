package z10;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f75018a = System.currentTimeMillis();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public n f75019b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public o f75020c;

    public final synchronized void a(@NotNull o oVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1843866109")) {
            iSurgeon.surgeon$dispatch("1843866109", new Object[]{this, oVar});
            return;
        }
        n nVar = this.f75019b;
        if (nVar != null) {
            oVar.a(nVar);
        } else {
            this.f75020c = oVar;
        }
    }

    public final long b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1490031640") ? ((Long) iSurgeon.surgeon$dispatch("-1490031640", new Object[]{this})).longValue() : this.f75018a;
    }

    public final synchronized void c(@NotNull n result) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1982897953")) {
            iSurgeon.surgeon$dispatch("1982897953", new Object[]{this, result});
            return;
        }
        kotlin.jvm.internal.i.f(result, "result");
        o oVar = this.f75020c;
        if (oVar != null) {
            oVar.a(result);
        } else {
            this.f75019b = result;
        }
    }
}
