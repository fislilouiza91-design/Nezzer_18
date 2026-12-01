package oy;

import aa0.z0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final e a;
    public final boolean b;

    @NotNull
    public final String c;

    public b() {
        this(null, null, 7);
    }

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-239810189") ? (String) iSurgeon.surgeon$dispatch("-239810189", new Object[]{this}) : this.c;
    }

    @Nullable
    public final e b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1636247919") ? (e) iSurgeon.surgeon$dispatch("-1636247919", new Object[]{this}) : this.a;
    }

    public final boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-91704851")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-91704851", new Object[]{this})).booleanValue();
        }
        return this.a != null && this.c.length() == 0;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1355566473")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1355566473", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return kotlin.jvm.internal.i.a(this.a, bVar.a) && this.b == bVar.b && kotlin.jvm.internal.i.a(this.c, bVar.c);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v5 */
    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "827224896")) {
            return ((Integer) iSurgeon.surgeon$dispatch("827224896", new Object[]{this})).intValue();
        }
        e eVar = this.a;
        int iHashCode = (eVar != null ? eVar.hashCode() : 0) * 31;
        boolean z = this.b;
        return this.c.hashCode() + ((iHashCode + (z ? 1 : z)) * 31);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "184563908")) {
            return (String) iSurgeon.surgeon$dispatch("184563908", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("CommonRecommendLoadResult(page=");
        sb.append(this.a);
        sb.append(", fromCache=");
        sb.append(this.b);
        sb.append(", errorMessage=");
        return z0.b(sb, this.c, ')');
    }

    public b(e eVar, String str, int i) {
        eVar = (i & 1) != 0 ? null : eVar;
        boolean z = (i & 2) == 0;
        str = (i & 4) != 0 ? InitSecurityBridge.BLANK_STRING : str;
        kotlin.jvm.internal.i.f(str, "errorMessage");
        this.a = eVar;
        this.b = z;
        this.c = str;
    }
}
