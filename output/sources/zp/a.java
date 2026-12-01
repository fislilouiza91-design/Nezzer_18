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

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f75598a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final String f75599b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final g f75600c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public g f75601d;

    public a(@NotNull String injectJs, @Nullable String str, @NotNull g wvPerformanceInfo) {
        i.f(injectJs, "injectJs");
        i.f(wvPerformanceInfo, "wvPerformanceInfo");
        this.f75598a = injectJs;
        this.f75599b = str;
        this.f75600c = wvPerformanceInfo;
    }

    public final void a() {
        g gVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-398648541")) {
            iSurgeon.surgeon$dispatch("-398648541", new Object[]{this});
            return;
        }
        g gVar2 = this.f75601d;
        if (gVar2 != null) {
            g gVar3 = this.f75600c;
            if (i.a(gVar2, gVar3) || (gVar = this.f75601d) == null) {
                return;
            }
            gVar.a(gVar3);
        }
    }

    @Nullable
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "569967955") ? (String) iSurgeon.surgeon$dispatch("569967955", new Object[]{this}) : this.f75599b;
    }

    @NotNull
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-502285878") ? (String) iSurgeon.surgeon$dispatch("-502285878", new Object[]{this}) : this.f75598a;
    }

    @NotNull
    public final g d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-200672026") ? (g) iSurgeon.surgeon$dispatch("-200672026", new Object[]{this}) : this.f75600c;
    }

    public final void e(@NotNull g perInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1210696787")) {
            iSurgeon.surgeon$dispatch("1210696787", new Object[]{this, perInfo});
            return;
        }
        i.f(perInfo, "perInfo");
        this.f75601d = perInfo;
        a();
    }
}
