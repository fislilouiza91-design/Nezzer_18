package gv;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final List<b0> a;
    public long b;
    public long c;
    public boolean d;

    public f(long j, long j2, boolean z, @NotNull List<b0> list) {
        kotlin.jvm.internal.i.f(list, "states");
        this.a = list;
        this.b = j;
        this.c = j2;
        this.d = z;
    }

    @NotNull
    public f a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1270904593") ? (f) iSurgeon.surgeon$dispatch("1270904593", new Object[]{this}) : new f(this.b, this.c, this.d, new ArrayList(this.a));
    }

    public final long b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "784273378") ? ((Long) iSurgeon.surgeon$dispatch("784273378", new Object[]{this})).longValue() : this.c;
    }

    public final long c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "526151068") ? ((Long) iSurgeon.surgeon$dispatch("526151068", new Object[]{this})).longValue() : this.b;
    }

    @NotNull
    public final List<b0> d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-729877839") ? (List) iSurgeon.surgeon$dispatch("-729877839", new Object[]{this}) : this.a;
    }

    public final boolean e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-701599102") ? ((Boolean) iSurgeon.surgeon$dispatch("-701599102", new Object[]{this})).booleanValue() : this.d;
    }

    public boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "541501245")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("541501245", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!getClass().equals(obj == null ? null : obj.getClass())) {
            return false;
        }
        if (obj == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.aliexpress.android.aeflash.health.rendering.metrics.FrameData");
        }
        f fVar = (f) obj;
        return this.b == fVar.b && this.c == fVar.c && this.d == fVar.d && kotlin.jvm.internal.i.a(this.a, fVar.a);
    }

    @NotNull
    public String f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2011406509")) {
            return (String) iSurgeon.surgeon$dispatch("-2011406509", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder();
        sb.append(this.b >> 20);
        sb.append(';');
        sb.append(this.c >> 20);
        sb.append(';');
        sb.append(this.d ? 1 : 0);
        sb.append(';');
        sb.append(this.a);
        return sb.toString();
    }

    public final void g(long j, long j2, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1808895198")) {
            iSurgeon.surgeon$dispatch("-1808895198", new Object[]{this, Long.valueOf(j), Long.valueOf(j2), Boolean.valueOf(z)});
            return;
        }
        this.b = j;
        this.c = j2;
        this.d = z;
    }

    public int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-346892")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-346892", new Object[]{this})).intValue();
        }
        long j = this.b;
        long j2 = this.c;
        return this.a.hashCode() + (((((((int) (j ^ (j >>> 32))) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31) + (this.d ? 1231 : 1237)) * 31);
    }

    @NotNull
    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "718345616")) {
            return (String) iSurgeon.surgeon$dispatch("718345616", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("FrameData(frameStartNanos=");
        sb.append(this.b);
        sb.append(", frameDurationUiNanos=");
        sb.append(this.c);
        sb.append(", isJank=");
        sb.append(this.d);
        sb.append(", states=");
        return d20.c.a(sb, this.a, ')');
    }
}
