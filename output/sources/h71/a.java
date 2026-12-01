package h71;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import i71.b;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public b f54451a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public i71.a f54452b;

    @Nullable
    public final i71.a a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "74404712") ? (i71.a) iSurgeon.surgeon$dispatch("74404712", new Object[]{this}) : this.f54452b;
    }

    @Nullable
    public final b b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "447562664") ? (b) iSurgeon.surgeon$dispatch("447562664", new Object[]{this}) : this.f54451a;
    }

    public final void c(@Nullable i71.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "715102846")) {
            iSurgeon.surgeon$dispatch("715102846", new Object[]{this, aVar});
        } else {
            this.f54452b = aVar;
        }
    }

    public final void d(@Nullable b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1149344128")) {
            iSurgeon.surgeon$dispatch("-1149344128", new Object[]{this, bVar});
        } else {
            this.f54451a = bVar;
        }
    }
}
