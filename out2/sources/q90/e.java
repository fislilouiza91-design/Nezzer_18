package q90;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final p90.c a;

    @NotNull
    public final p90.e b;

    @NotNull
    public final p90.a c;

    public e(@NotNull p90.c cVar, @NotNull p90.e eVar, @NotNull p90.a aVar) {
        this.a = cVar;
        this.b = eVar;
        this.c = aVar;
    }

    @NotNull
    public final p90.a a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1395451548") ? (p90.a) iSurgeon.surgeon$dispatch("1395451548", new Object[]{this}) : this.c;
    }

    @NotNull
    public final p90.c b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-421024682") ? (p90.c) iSurgeon.surgeon$dispatch("-421024682", new Object[]{this}) : this.a;
    }

    @NotNull
    public final p90.e c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-555104282") ? (p90.e) iSurgeon.surgeon$dispatch("-555104282", new Object[]{this}) : this.b;
    }
}
