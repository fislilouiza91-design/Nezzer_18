package oy;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final e a;
    public final boolean b;
    public final boolean c;

    public a(@NotNull e eVar, boolean z, boolean z2) {
        this.a = eVar;
        this.b = z;
        this.c = z2;
    }

    public final boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1022780171") ? ((Boolean) iSurgeon.surgeon$dispatch("1022780171", new Object[]{this})).booleanValue() : this.c;
    }

    @NotNull
    public final e b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "78934226") ? (e) iSurgeon.surgeon$dispatch("78934226", new Object[]{this}) : this.a;
    }

    public final boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1426174452") ? ((Boolean) iSurgeon.surgeon$dispatch("1426174452", new Object[]{this})).booleanValue() : this.b;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "442569162")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("442569162", new Object[]{this, obj})).booleanValue();
        }
        if (this != obj) {
            if (obj instanceof a) {
                a aVar = (a) obj;
                if (this.a.equals(aVar.a) && this.b == aVar.b && this.c == aVar.c) {
                }
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r1v4, types: [int] */
    /* JADX WARN: Type inference failed for: r1v6, types: [int] */
    /* JADX WARN: Type inference failed for: r2v2, types: [int] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    public final int hashCode() {
        ?? r2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1353852543")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1353852543", new Object[]{this})).intValue();
        }
        int iHashCode = this.a.hashCode() * 31;
        boolean z = this.b;
        if (z) {
            r2 = z;
            r2 = 1;
        }
        r2 = z;
        int i = (iHashCode + r2) * 31;
        boolean z2 = this.c;
        return i + (z2 ? 1 : z2);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1946418339")) {
            return (String) iSurgeon.surgeon$dispatch("1946418339", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("CommonRecommendLoadEvent(page=");
        sb.append(this.a);
        sb.append(", isRefresh=");
        sb.append(this.b);
        sb.append(", fromCache=");
        return androidx.recyclerview.widget.c.c(sb, this.c, ')');
    }
}
