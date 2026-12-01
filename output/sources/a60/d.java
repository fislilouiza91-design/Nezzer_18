package a60;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f227a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f228b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f229c;

    public d(int i12, long j12, boolean z12) {
        this.f227a = i12;
        this.f228b = z12;
        this.f229c = j12;
    }

    public final long a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1287453100") ? ((Long) iSurgeon.surgeon$dispatch("-1287453100", new Object[]{this})).longValue() : this.f229c;
    }

    public final int b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1275553739") ? ((Integer) iSurgeon.surgeon$dispatch("1275553739", new Object[]{this})).intValue() : this.f227a;
    }

    public final boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1648488783") ? ((Boolean) iSurgeon.surgeon$dispatch("1648488783", new Object[]{this})).booleanValue() : this.f228b;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "109939092")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("109939092", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f227a == dVar.f227a && this.f228b == dVar.f228b && this.f229c == dVar.f229c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r1v3, types: [int] */
    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2090392245")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-2090392245", new Object[]{this})).intValue();
        }
        int i12 = this.f227a * 31;
        boolean z12 = this.f228b;
        ?? r1 = z12 ? 1 : z12;
        long j12 = this.f229c;
        return ((i12 + r1) * 31) + ((int) (j12 ^ (j12 >>> 32)));
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "224820761")) {
            return (String) iSurgeon.surgeon$dispatch("224820761", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("HeaderImagePositionTrigger(position=");
        sb2.append(this.f227a);
        sb2.append(", isSkuImage=");
        sb2.append(this.f228b);
        sb2.append(", nanoTime=");
        return androidx.appcompat.view.menu.a.b(sb2, this.f229c, ')');
    }
}
