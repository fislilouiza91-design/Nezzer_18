package gv;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class h extends g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public long k;
    public long l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j11, boolean z, @NotNull List<b0> list) {
        super(j, j2, j3, j6, j7, j8, j9, j11, z, list);
        kotlin.jvm.internal.i.f(list, "states");
        this.k = j4;
        this.l = j5;
    }

    @Override // gv.g, gv.f
    @NotNull
    public final f a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "263916937") ? (f) iSurgeon.surgeon$dispatch("263916937", new Object[]{this}) : new h(c(), b(), i(), this.k, this.l, l(), j(), k(), h(), m(), e(), new ArrayList(d()));
    }

    @Override // gv.g, gv.f
    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1369092171")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1369092171", new Object[]{this, obj})).booleanValue();
        }
        if ((obj instanceof h) && super.equals(obj)) {
            h hVar = (h) obj;
            if (this.k == hVar.k && this.l == hVar.l) {
                return true;
            }
        }
        return false;
    }

    @Override // gv.g, gv.f
    @NotNull
    public final String f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1787350475")) {
            return (String) iSurgeon.surgeon$dispatch("1787350475", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder();
        sb.append(c() >> 20);
        sb.append(';');
        sb.append(b() >> 20);
        sb.append(';');
        sb.append(i() >> 20);
        sb.append(';');
        sb.append(this.k >> 20);
        sb.append(';');
        sb.append(this.l >> 20);
        sb.append(';');
        sb.append(l() >> 20);
        sb.append(';');
        sb.append(j() >> 20);
        sb.append(';');
        sb.append(k() >> 20);
        sb.append(';');
        sb.append(h() >> 20);
        sb.append(';');
        sb.append(m() >> 20);
        sb.append(';');
        sb.append(e() ? 1 : 0);
        sb.append(';');
        sb.append(d());
        return sb.toString();
    }

    @Override // gv.g, gv.f
    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-22459028")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-22459028", new Object[]{this})).intValue();
        }
        int iHashCode = super.hashCode() * 31;
        long j = this.k;
        int i = (((int) (j ^ (j >>> 32))) * 31) + iHashCode;
        long j2 = this.l;
        return i + ((int) (j2 ^ (j2 >>> 32)));
    }

    public final long o() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-43372606") ? ((Long) iSurgeon.surgeon$dispatch("-43372606", new Object[]{this})).longValue() : this.k;
    }

    public final void p(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j11, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-525821030")) {
            iSurgeon.surgeon$dispatch("-525821030", new Object[]{this, Long.valueOf(j), Long.valueOf(j2), Long.valueOf(j3), Long.valueOf(j4), Long.valueOf(j5), Long.valueOf(j6), Long.valueOf(j7), Long.valueOf(j8), Long.valueOf(j9), Long.valueOf(j11), Boolean.valueOf(z)});
            return;
        }
        n(j, j2, j3, j6, j7, j8, j9, j11, z);
        this.k = j4;
        this.l = j5;
    }

    @Override // gv.g, gv.f
    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1619491864")) {
            return (String) iSurgeon.surgeon$dispatch("1619491864", new Object[]{this});
        }
        return "FrameData(frameStartNanos=" + c() + ", frameDurationUiNanos=" + b() + ", frameDurationCpuNanos=" + i() + ", frameDurationTotalNanos=" + this.k + ", frameOverrunNanos=" + this.l + ", frameDurationLayoutMeasureNanos=" + l() + ", frameDurationDrawNanos=" + j() + ", frameDurationInputHandlingNanos=" + k() + ", frameDurationAnimationNanos=" + h() + ", frameDurationUnknownNanos=" + m() + ", isJank=" + e() + ", states=" + d() + ')';
    }
}
