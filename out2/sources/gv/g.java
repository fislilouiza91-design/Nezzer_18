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
    public long e;
    public long f;
    public long g;
    public long h;
    public long i;
    public long j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, boolean z, @NotNull List<b0> list) {
        super(j, j2, z, list);
        kotlin.jvm.internal.i.f(list, "states");
        this.e = j3;
        this.f = j4;
        this.g = j5;
        this.h = j6;
        this.i = j7;
        this.j = j8;
    }

    @Override // gv.f
    @NotNull
    public f a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-718137563") ? (f) iSurgeon.surgeon$dispatch("-718137563", new Object[]{this}) : new g(c(), b(), this.e, this.f, this.g, this.h, this.i, this.j, e(), new ArrayList(d()));
    }

    @Override // gv.f
    public boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1685943727")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1685943727", new Object[]{this, obj})).booleanValue();
        }
        return (obj instanceof g) && super.equals(obj) && this.e == ((g) obj).e;
    }

    @Override // gv.f
    @NotNull
    public String f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1281449113")) {
            return (String) iSurgeon.surgeon$dispatch("-1281449113", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder();
        sb.append(c() >> 20);
        sb.append(';');
        sb.append(b() >> 20);
        sb.append(';');
        sb.append(this.e >> 20);
        sb.append(';');
        sb.append(this.f >> 20);
        sb.append(';');
        sb.append(this.g >> 20);
        sb.append(';');
        sb.append(this.h >> 20);
        sb.append(';');
        sb.append(this.i >> 20);
        sb.append(';');
        sb.append(this.j >> 20);
        sb.append(';');
        sb.append(e() ? 1 : 0);
        sb.append(';');
        sb.append(d());
        return sb.toString();
    }

    public final long h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "635771806") ? ((Long) iSurgeon.surgeon$dispatch("635771806", new Object[]{this})).longValue() : this.i;
    }

    @Override // gv.f
    public int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1248280584")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1248280584", new Object[]{this})).intValue();
        }
        int iHashCode = super.hashCode() * 31;
        long j = this.e;
        return iHashCode + ((int) (j ^ (j >>> 32)));
    }

    public final long i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1987657278") ? ((Long) iSurgeon.surgeon$dispatch("-1987657278", new Object[]{this})).longValue() : this.e;
    }

    public final long j() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "450032894") ? ((Long) iSurgeon.surgeon$dispatch("450032894", new Object[]{this})).longValue() : this.g;
    }

    public final long k() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1228185623") ? ((Long) iSurgeon.surgeon$dispatch("-1228185623", new Object[]{this})).longValue() : this.h;
    }

    public final long l() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-429664530") ? ((Long) iSurgeon.surgeon$dispatch("-429664530", new Object[]{this})).longValue() : this.f;
    }

    public final long m() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1774513564") ? ((Long) iSurgeon.surgeon$dispatch("-1774513564", new Object[]{this})).longValue() : this.j;
    }

    public final void n(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "547911478")) {
            iSurgeon.surgeon$dispatch("547911478", new Object[]{this, Long.valueOf(j), Long.valueOf(j2), Long.valueOf(j3), Long.valueOf(j4), Long.valueOf(j5), Long.valueOf(j6), Long.valueOf(j7), Long.valueOf(j8), Boolean.valueOf(z)});
            return;
        }
        g(j, j2, z);
        this.e = j3;
        this.f = j4;
        this.g = j5;
        this.h = j6;
        this.i = j7;
        this.j = j8;
    }

    @Override // gv.f
    @NotNull
    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "387028220")) {
            return (String) iSurgeon.surgeon$dispatch("387028220", new Object[]{this});
        }
        return "FrameData(frameStartNanos=" + c() + ", frameDurationUiNanos=" + b() + ", frameDurationCpuNanos=" + this.e + ", frameDurationLayoutMeasureNanos=" + this.f + ", frameDurationDrawNanos=" + this.g + ", frameDurationInputHandlingNanos=" + this.h + ", frameDurationAnimationNanos=" + this.i + ", frameDurationUnknownNanos=" + this.j + ", isJank=" + e() + ", states=" + d() + ')';
    }
}
