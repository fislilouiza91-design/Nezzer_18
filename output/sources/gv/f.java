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

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final List<b0> f53964a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f53965b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f53966c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f53967d;

    public f(long j12, long j13, boolean z12, @NotNull List<b0> states) {
        kotlin.jvm.internal.i.f(states, "states");
        this.f53964a = states;
        this.f53965b = j12;
        this.f53966c = j13;
        this.f53967d = z12;
    }

    @NotNull
    public f a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1270904593") ? (f) iSurgeon.surgeon$dispatch("1270904593", new Object[]{this}) : new f(this.f53965b, this.f53966c, this.f53967d, new ArrayList(this.f53964a));
    }

    public final long b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "784273378") ? ((Long) iSurgeon.surgeon$dispatch("784273378", new Object[]{this})).longValue() : this.f53966c;
    }

    public final long c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "526151068") ? ((Long) iSurgeon.surgeon$dispatch("526151068", new Object[]{this})).longValue() : this.f53965b;
    }

    @NotNull
    public final List<b0> d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-729877839") ? (List) iSurgeon.surgeon$dispatch("-729877839", new Object[]{this}) : this.f53964a;
    }

    public final boolean e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-701599102") ? ((Boolean) iSurgeon.surgeon$dispatch("-701599102", new Object[]{this})).booleanValue() : this.f53967d;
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
        return this.f53965b == fVar.f53965b && this.f53966c == fVar.f53966c && this.f53967d == fVar.f53967d && kotlin.jvm.internal.i.a(this.f53964a, fVar.f53964a);
    }

    @NotNull
    public String f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2011406509")) {
            return (String) iSurgeon.surgeon$dispatch("-2011406509", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f53965b >> 20);
        sb2.append(';');
        sb2.append(this.f53966c >> 20);
        sb2.append(';');
        sb2.append(this.f53967d ? 1 : 0);
        sb2.append(';');
        sb2.append(this.f53964a);
        return sb2.toString();
    }

    public final void g(long j12, long j13, boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1808895198")) {
            iSurgeon.surgeon$dispatch("-1808895198", new Object[]{this, Long.valueOf(j12), Long.valueOf(j13), Boolean.valueOf(z12)});
            return;
        }
        this.f53965b = j12;
        this.f53966c = j13;
        this.f53967d = z12;
    }

    public int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-346892")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-346892", new Object[]{this})).intValue();
        }
        long j12 = this.f53965b;
        long j13 = this.f53966c;
        return this.f53964a.hashCode() + (((((((int) (j12 ^ (j12 >>> 32))) * 31) + ((int) (j13 ^ (j13 >>> 32)))) * 31) + (this.f53967d ? 1231 : 1237)) * 31);
    }

    @NotNull
    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "718345616")) {
            return (String) iSurgeon.surgeon$dispatch("718345616", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("FrameData(frameStartNanos=");
        sb2.append(this.f53965b);
        sb2.append(", frameDurationUiNanos=");
        sb2.append(this.f53966c);
        sb2.append(", isJank=");
        sb2.append(this.f53967d);
        sb2.append(", states=");
        return d20.c.a(sb2, this.f53964a, ')');
    }
}
