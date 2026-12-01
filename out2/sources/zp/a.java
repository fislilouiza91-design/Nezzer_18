package zp;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import k0.g;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final String a;

    @Nullable
    public final String b;

    @NotNull
    public final g c;

    @Nullable
    public g d;

    public a(@NotNull String str, @Nullable String str2, @NotNull g gVar) {
        i.f(str, "injectJs");
        i.f(gVar, "wvPerformanceInfo");
        this.a = str;
        this.b = str2;
        this.c = gVar;
    }

    public final void a() {
        g gVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-398648541")) {
            iSurgeon.surgeon$dispatch("-398648541", new Object[]{this});
            return;
        }
        g gVar2 = this.d;
        if (gVar2 != null) {
            g gVar3 = this.c;
            if (i.a(gVar2, gVar3) || (gVar = this.d) == null) {
                return;
            }
            gVar.a(gVar3);
        }
    }

    @Nullable
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "569967955") ? (String) iSurgeon.surgeon$dispatch("569967955", new Object[]{this}) : this.b;
    }

    @NotNull
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-502285878") ? (String) iSurgeon.surgeon$dispatch("-502285878", new Object[]{this}) : this.a;
    }

    @NotNull
    public final g d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-200672026") ? (g) iSurgeon.surgeon$dispatch("-200672026", new Object[]{this}) : this.c;
    }

    public final void e(@NotNull g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1210696787")) {
            iSurgeon.surgeon$dispatch("1210696787", new Object[]{this, gVar});
            return;
        }
        i.f(gVar, "perInfo");
        this.d = gVar;
        a();
    }
}
