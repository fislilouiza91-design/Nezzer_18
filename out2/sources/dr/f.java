package dr;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final g a;
    public boolean b = true;
    public long c = -1;
    public int d = -1;
    public boolean e;

    public f(@NotNull g gVar) {
        this.a = gVar;
    }

    public final long a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2093237827") ? ((Long) iSurgeon.surgeon$dispatch("-2093237827", new Object[]{this})).longValue() : this.c;
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1681054699") ? ((Boolean) iSurgeon.surgeon$dispatch("1681054699", new Object[]{this})).booleanValue() : this.e;
    }

    public final boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-435814382") ? ((Boolean) iSurgeon.surgeon$dispatch("-435814382", new Object[]{this})).booleanValue() : this.b;
    }

    @NotNull
    public final g d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1205459474") ? (g) iSurgeon.surgeon$dispatch("1205459474", new Object[]{this}) : this.a;
    }

    public final int e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1017875381") ? ((Integer) iSurgeon.surgeon$dispatch("-1017875381", new Object[]{this})).intValue() : this.d;
    }

    public final void f(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "454201231")) {
            iSurgeon.surgeon$dispatch("454201231", new Object[]{this, Long.valueOf(j)});
        } else {
            this.c = j;
        }
    }

    public final void g(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1493167425")) {
            iSurgeon.surgeon$dispatch("1493167425", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.e = z;
        }
    }

    public final void h(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "148832914")) {
            iSurgeon.surgeon$dispatch("148832914", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.b = z;
        }
    }

    public final void i(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-569302241")) {
            iSurgeon.surgeon$dispatch("-569302241", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.d = i;
        }
    }
}
