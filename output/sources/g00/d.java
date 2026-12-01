package g00;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f53266a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f53267b;

    public d(@NotNull String str, boolean z12) {
        this.f53266a = str;
        this.f53267b = z12;
    }

    public static d a(d dVar, boolean z12) {
        String str = dVar.f53266a;
        dVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1903785649") ? (d) iSurgeon.surgeon$dispatch("-1903785649", new Object[]{dVar, str, Boolean.valueOf(z12)}) : new d(str, z12);
    }

    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1932239691") ? (String) iSurgeon.surgeon$dispatch("-1932239691", new Object[]{this}) : this.f53266a;
    }

    public final boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1731340646") ? ((Boolean) iSurgeon.surgeon$dispatch("-1731340646", new Object[]{this})).booleanValue() : this.f53267b;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1283410468")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1283410468", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return i.a(this.f53266a, dVar.f53266a) && this.f53267b == dVar.f53267b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r1v4, types: [int] */
    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1886648869")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1886648869", new Object[]{this})).intValue();
        }
        int iHashCode = this.f53266a.hashCode() * 31;
        boolean z12 = this.f53267b;
        return iHashCode + (z12 ? 1 : z12);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2052272247")) {
            return (String) iSurgeon.surgeon$dispatch("-2052272247", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("SortOrderData(order=");
        sb2.append(this.f53266a);
        sb2.append(", selected=");
        return androidx.recyclerview.widget.c.c(sb2, this.f53267b, ')');
    }
}
