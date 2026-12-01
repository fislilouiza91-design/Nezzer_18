package a60;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final int a;
    public final boolean b;
    public final long c;

    public d(int i, long j, boolean z) {
        this.a = i;
        this.b = z;
        this.c = j;
    }

    public final long a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1287453100") ? ((Long) iSurgeon.surgeon$dispatch("-1287453100", new Object[]{this})).longValue() : this.c;
    }

    public final int b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1275553739") ? ((Integer) iSurgeon.surgeon$dispatch("1275553739", new Object[]{this})).intValue() : this.a;
    }

    public final boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1648488783") ? ((Boolean) iSurgeon.surgeon$dispatch("1648488783", new Object[]{this})).booleanValue() : this.b;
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
        return this.a == dVar.a && this.b == dVar.b && this.c == dVar.c;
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
        int i = this.a * 31;
        boolean z = this.b;
        ?? r0 = z ? 1 : z;
        long j = this.c;
        return ((i + r0) * 31) + ((int) (j ^ (j >>> 32)));
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "224820761")) {
            return (String) iSurgeon.surgeon$dispatch("224820761", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("HeaderImagePositionTrigger(position=");
        sb.append(this.a);
        sb.append(", isSkuImage=");
        sb.append(this.b);
        sb.append(", nanoTime=");
        return androidx.appcompat.view.menu.a.b(sb, this.c, ')');
    }
}
