package fz;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f53203a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f53204b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f53205c;

    public d() {
        this(false, false, false);
    }

    public final boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-82856238") ? ((Boolean) iSurgeon.surgeon$dispatch("-82856238", new Object[]{this})).booleanValue() : this.f53203a;
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "995656269") ? ((Boolean) iSurgeon.surgeon$dispatch("995656269", new Object[]{this})).booleanValue() : this.f53205c;
    }

    public final boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1484658449") ? ((Boolean) iSurgeon.surgeon$dispatch("-1484658449", new Object[]{this})).booleanValue() : this.f53204b;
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
        return this.f53203a == dVar.f53203a && this.f53204b == dVar.f53204b && this.f53205c == dVar.f53205c;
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
        boolean z12 = this.f53203a;
        if (z12) {
            r1 = z12;
            r1 = 1;
        }
        r1 = z12;
        int i12 = r1 * 31;
        boolean z13 = this.f53204b;
        ?? r6 = z13;
        if (z13) {
            r6 = 1;
        }
        int i13 = (i12 + r6) * 31;
        boolean z14 = this.f53205c;
        return i13 + (z14 ? 1 : z14);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-738577239")) {
            return (String) iSurgeon.surgeon$dispatch("-738577239", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("DaiEdgeConfig(enable=");
        sb2.append(this.f53203a);
        sb2.append(", needTriggerRank=");
        sb2.append(this.f53204b);
        sb2.append(", enableRealExposure=");
        return androidx.recyclerview.widget.c.c(sb2, this.f53205c, ')');
    }

    public d(boolean z12, boolean z13, boolean z14) {
        this.f53203a = z12;
        this.f53204b = z13;
        this.f53205c = z14;
    }
}
