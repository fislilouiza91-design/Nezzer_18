package g00;

import androidx.credentials.d1;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final String a;

    @NotNull
    public final String b;
    public final boolean c;

    @NotNull
    public final List<d> d;
    public final boolean e;

    public c(boolean z, @NotNull List list, boolean z2, @NotNull String str, @NotNull String str2) {
        this.a = str;
        this.b = str2;
        this.c = z;
        this.d = list;
        this.e = z2;
    }

    public static c a(c cVar, ArrayList arrayList) {
        String str = cVar.a;
        String str2 = cVar.b;
        ISurgeon iSurgeon = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon, "-1966402896");
        boolean z = cVar.c;
        boolean z2 = cVar.e;
        return zSupport ? (c) iSurgeon.surgeon$dispatch("-1966402896", new Object[]{cVar, str, str2, Boolean.valueOf(z), arrayList, Boolean.valueOf(z2)}) : new c(z, arrayList, z2, str, str2);
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1408346863") ? ((Boolean) iSurgeon.surgeon$dispatch("1408346863", new Object[]{this})).booleanValue() : this.c;
    }

    @NotNull
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-95242998") ? (String) iSurgeon.surgeon$dispatch("-95242998", new Object[]{this}) : this.b;
    }

    @NotNull
    public final List<d> d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1888207546") ? (List) iSurgeon.surgeon$dispatch("-1888207546", new Object[]{this}) : this.d;
    }

    @NotNull
    public final String e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "298412916") ? (String) iSurgeon.surgeon$dispatch("298412916", new Object[]{this}) : this.a;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2118021007")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2118021007", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return i.a(this.a, cVar.a) && i.a(this.b, cVar.b) && this.c == cVar.c && i.a(this.d, cVar.d) && this.e == cVar.e;
    }

    public final boolean f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-102559935") ? ((Boolean) iSurgeon.surgeon$dispatch("-102559935", new Object[]{this})).booleanValue() : this.e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r1v5, types: [int] */
    /* JADX WARN: Type inference failed for: r1v8, types: [int] */
    /* JADX WARN: Type inference failed for: r3v3, types: [int] */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6 */
    public final int hashCode() {
        ?? r3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "649496104")) {
            return ((Integer) iSurgeon.surgeon$dispatch("649496104", new Object[]{this})).intValue();
        }
        int iA = d1.a(this.a.hashCode() * 31, 31, this.b);
        boolean z = this.c;
        if (z) {
            r3 = z;
            r3 = 1;
        }
        r3 = z;
        int iB = android.taobao.windvane.embed.a.b((iA + r3) * 31, 31, this.d);
        boolean z2 = this.e;
        return iB + (z2 ? 1 : z2);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-122465572")) {
            return (String) iSurgeon.surgeon$dispatch("-122465572", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("SortItemData(sortType=");
        sb.append(this.a);
        sb.append(", sortMultiCopy=");
        sb.append(this.b);
        sb.append(", hideSortIcon=");
        sb.append(this.c);
        sb.append(", sortOrders=");
        sb.append(this.d);
        sb.append(", isPriceSort=");
        return androidx.recyclerview.widget.c.c(sb, this.e, ')');
    }
}
