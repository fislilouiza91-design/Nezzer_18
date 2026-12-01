package gv;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class g extends f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f53968e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f53969f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f53970g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f53971h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f53972i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f53973j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, boolean z12, @NotNull List<b0> states) {
        super(j12, j13, z12, states);
        kotlin.jvm.internal.i.f(states, "states");
        this.f53968e = j14;
        this.f53969f = j15;
        this.f53970g = j16;
        this.f53971h = j17;
        this.f53972i = j18;
        this.f53973j = j19;
    }

    @Override // gv.f
    @NotNull
    public f a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-718137563") ? (f) iSurgeon.surgeon$dispatch("-718137563", new Object[]{this}) : new g(c(), b(), this.f53968e, this.f53969f, this.f53970g, this.f53971h, this.f53972i, this.f53973j, e(), new ArrayList(d()));
    }

    @Override // gv.f
    public boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1685943727")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1685943727", new Object[]{this, obj})).booleanValue();
        }
        return (obj instanceof g) && super.equals(obj) && this.f53968e == ((g) obj).f53968e;
    }

    @Override // gv.f
    @NotNull
    public String f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1281449113")) {
            return (String) iSurgeon.surgeon$dispatch("-1281449113", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(c() >> 20);
        sb2.append(';');
        sb2.append(b() >> 20);
        sb2.append(';');
        sb2.append(this.f53968e >> 20);
        sb2.append(';');
        sb2.append(this.f53969f >> 20);
        sb2.append(';');
        sb2.append(this.f53970g >> 20);
        sb2.append(';');
        sb2.append(this.f53971h >> 20);
        sb2.append(';');
        sb2.append(this.f53972i >> 20);
        sb2.append(';');
        sb2.append(this.f53973j >> 20);
        sb2.append(';');
        sb2.append(e() ? 1 : 0);
        sb2.append(';');
        sb2.append(d());
        return sb2.toString();
    }

    public final long h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "635771806") ? ((Long) iSurgeon.surgeon$dispatch("635771806", new Object[]{this})).longValue() : this.f53972i;
    }

    @Override // gv.f
    public int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1248280584")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1248280584", new Object[]{this})).intValue();
        }
        int iHashCode = super.hashCode() * 31;
        long j12 = this.f53968e;
        return iHashCode + ((int) (j12 ^ (j12 >>> 32)));
    }

    public final long i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1987657278") ? ((Long) iSurgeon.surgeon$dispatch("-1987657278", new Object[]{this})).longValue() : this.f53968e;
    }

    public final long j() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "450032894") ? ((Long) iSurgeon.surgeon$dispatch("450032894", new Object[]{this})).longValue() : this.f53970g;
    }

    public final long k() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1228185623") ? ((Long) iSurgeon.surgeon$dispatch("-1228185623", new Object[]{this})).longValue() : this.f53971h;
    }

    public final long l() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-429664530") ? ((Long) iSurgeon.surgeon$dispatch("-429664530", new Object[]{this})).longValue() : this.f53969f;
    }

    public final long m() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1774513564") ? ((Long) iSurgeon.surgeon$dispatch("-1774513564", new Object[]{this})).longValue() : this.f53973j;
    }

    public final void n(long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "547911478")) {
            iSurgeon.surgeon$dispatch("547911478", new Object[]{this, Long.valueOf(j12), Long.valueOf(j13), Long.valueOf(j14), Long.valueOf(j15), Long.valueOf(j16), Long.valueOf(j17), Long.valueOf(j18), Long.valueOf(j19), Boolean.valueOf(z12)});
            return;
        }
        g(j12, j13, z12);
        this.f53968e = j14;
        this.f53969f = j15;
        this.f53970g = j16;
        this.f53971h = j17;
        this.f53972i = j18;
        this.f53973j = j19;
    }

    @Override // gv.f
    @NotNull
    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "387028220")) {
            return (String) iSurgeon.surgeon$dispatch("387028220", new Object[]{this});
        }
        return "FrameData(frameStartNanos=" + c() + ", frameDurationUiNanos=" + b() + ", frameDurationCpuNanos=" + this.f53968e + ", frameDurationLayoutMeasureNanos=" + this.f53969f + ", frameDurationDrawNanos=" + this.f53970g + ", frameDurationInputHandlingNanos=" + this.f53971h + ", frameDurationAnimationNanos=" + this.f53972i + ", frameDurationUnknownNanos=" + this.f53973j + ", isJank=" + e() + ", states=" + d() + ')';
    }
}
