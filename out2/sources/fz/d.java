package fz;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final boolean a;
    public final boolean b;
    public final boolean c;

    public d() {
        this(false, false, false);
    }

    public final boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-82856238") ? ((Boolean) iSurgeon.surgeon$dispatch("-82856238", new Object[]{this})).booleanValue() : this.a;
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "995656269") ? ((Boolean) iSurgeon.surgeon$dispatch("995656269", new Object[]{this})).booleanValue() : this.c;
    }

    public final boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1484658449") ? ((Boolean) iSurgeon.surgeon$dispatch("-1484658449", new Object[]{this})).booleanValue() : this.b;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1168064252")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1168064252", new Object[]{this, obj})).booleanValue();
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
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r1v2, types: [int] */
    /* JADX WARN: Type inference failed for: r1v4, types: [int] */
    /* JADX WARN: Type inference failed for: r1v6, types: [int] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r2v2, types: [int] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    public final int hashCode() {
        ?? r1;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-906543941")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-906543941", new Object[]{this})).intValue();
        }
        boolean z = this.a;
        if (z) {
            r1 = z;
            r1 = 1;
        }
        r1 = z;
        int i = r1 * 31;
        boolean z2 = this.b;
        ?? r2 = z2;
        if (z2) {
            r2 = 1;
        }
        int i2 = (i + r2) * 31;
        boolean z3 = this.c;
        return i2 + (z3 ? 1 : z3);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-738577239")) {
            return (String) iSurgeon.surgeon$dispatch("-738577239", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("DaiEdgeConfig(enable=");
        sb.append(this.a);
        sb.append(", needTriggerRank=");
        sb.append(this.b);
        sb.append(", enableRealExposure=");
        return androidx.recyclerview.widget.c.c(sb, this.c, ')');
    }

    public d(boolean z, boolean z2, boolean z3) {
        this.a = z;
        this.b = z2;
        this.c = z3;
    }
}
