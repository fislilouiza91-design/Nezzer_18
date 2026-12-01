package dr;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final g f51522a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f51523b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f51524c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f51525d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f51526e;

    public f(@NotNull g gVar) {
        this.f51522a = gVar;
    }

    public final long a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2093237827") ? ((Long) iSurgeon.surgeon$dispatch("-2093237827", new Object[]{this})).longValue() : this.f51524c;
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1681054699") ? ((Boolean) iSurgeon.surgeon$dispatch("1681054699", new Object[]{this})).booleanValue() : this.f51526e;
    }

    public final boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-435814382") ? ((Boolean) iSurgeon.surgeon$dispatch("-435814382", new Object[]{this})).booleanValue() : this.f51523b;
    }

    @NotNull
    public final g d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1205459474") ? (g) iSurgeon.surgeon$dispatch("1205459474", new Object[]{this}) : this.f51522a;
    }

    public final int e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1017875381") ? ((Integer) iSurgeon.surgeon$dispatch("-1017875381", new Object[]{this})).intValue() : this.f51525d;
    }

    public final void f(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "454201231")) {
            iSurgeon.surgeon$dispatch("454201231", new Object[]{this, Long.valueOf(j12)});
        } else {
            this.f51524c = j12;
        }
    }

    public final void g(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1493167425")) {
            iSurgeon.surgeon$dispatch("1493167425", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.f51526e = z12;
        }
    }

    public final void h(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "148832914")) {
            iSurgeon.surgeon$dispatch("148832914", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.f51523b = z12;
        }
    }

    public final void i(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-569302241")) {
            iSurgeon.surgeon$dispatch("-569302241", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.f51525d = i12;
        }
    }
}
