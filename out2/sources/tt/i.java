package tt;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class i extends b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public int b;
    public int c;
    public boolean d;
    public boolean e;

    @NotNull
    public final a b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "577084784") ? (a) iSurgeon.surgeon$dispatch("577084784", new Object[]{this}) : new h(this);
    }

    public final int c(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1512219145")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1512219145", new Object[]{this, Boolean.valueOf(z)})).intValue();
        }
        if (z) {
            int i = this.b;
            if (i > 0) {
                return i;
            }
        } else {
            int i2 = this.c;
            if (i2 > 0) {
                return i2;
            }
        }
        return 0;
    }

    @NotNull
    public final i d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "146382514")) {
            return (i) iSurgeon.surgeon$dispatch("146382514", new Object[]{this, Float.valueOf(6.0f)});
        }
        this.c = wt.f.a.a(a(), 6.0f);
        return this;
    }

    @NotNull
    public final i e(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1321436790")) {
            return (i) iSurgeon.surgeon$dispatch("-1321436790", new Object[]{this, Boolean.valueOf(z)});
        }
        this.e = z;
        return this;
    }

    @NotNull
    public final i f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "573872976")) {
            return (i) iSurgeon.surgeon$dispatch("573872976", new Object[]{this, Boolean.TRUE});
        }
        this.d = true;
        return this;
    }

    public final boolean g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-650999590") ? ((Boolean) iSurgeon.surgeon$dispatch("-650999590", new Object[]{this})).booleanValue() : this.e;
    }

    public final boolean h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1141835432") ? ((Boolean) iSurgeon.surgeon$dispatch("1141835432", new Object[]{this})).booleanValue() : this.d;
    }

    @NotNull
    public final i i(float f) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1724650852")) {
            return (i) iSurgeon.surgeon$dispatch("1724650852", new Object[]{this, Float.valueOf(f)});
        }
        this.b = wt.f.a.a(a(), f);
        return this;
    }
}
