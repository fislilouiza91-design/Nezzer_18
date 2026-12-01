package x70;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;
import kotlin.collections.i0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final String a;

    @Nullable
    public final String b;

    @Nullable
    public final String c;
    public final boolean d;

    @NotNull
    public final Map<String, String> e;

    public g() {
        this(63, null, null, null, null, false);
    }

    public final boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1819405702") ? ((Boolean) iSurgeon.surgeon$dispatch("1819405702", new Object[]{this})).booleanValue() : this.d;
    }

    @Nullable
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1942443021") ? (String) iSurgeon.surgeon$dispatch("-1942443021", new Object[]{this}) : this.b;
    }

    @NotNull
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1460527240") ? (String) iSurgeon.surgeon$dispatch("-1460527240", new Object[]{this}) : this.a;
    }

    @Nullable
    public final String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1221021891") ? (String) iSurgeon.surgeon$dispatch("1221021891", new Object[]{this}) : this.c;
    }

    @NotNull
    public final Map<String, String> e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1032836341") ? (Map) iSurgeon.surgeon$dispatch("-1032836341", new Object[]{this}) : this.e;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1588242198")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1588242198", new Object[]{this, obj})).booleanValue();
        }
        if (this != obj) {
            if (obj instanceof g) {
                g gVar = (g) obj;
                if (kotlin.jvm.internal.i.a(this.a, gVar.a) && kotlin.jvm.internal.i.a(this.b, gVar.b) && kotlin.jvm.internal.i.a(this.c, gVar.c) && this.d == gVar.d && kotlin.jvm.internal.i.a(this.e, gVar.e)) {
                }
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r2v8, types: [int] */
    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2145155379")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-2145155379", new Object[]{this})).intValue();
        }
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 961;
        boolean z = this.d;
        return this.e.hashCode() + ((iHashCode3 + (z ? 1 : z)) * 31);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1192423209")) {
            return (String) iSurgeon.surgeon$dispatch("-1192423209", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("OrderListParams(statusTab=");
        sb.append(this.a);
        sb.append(", searchWord=");
        sb.append(this.b);
        sb.append(", timeOption=");
        sb.append(this.c);
        sb.append(", shipToCountry=null, hideSearchBar=");
        sb.append(this.d);
        sb.append(", urlParams=");
        return android.taobao.windvane.extra.uc.m.b(sb, this.e, ')');
    }

    public g(int i, String str, String str2, String str3, Map map, boolean z) {
        str = (i & 1) != 0 ? "aeAllOrders" : str;
        str2 = (i & 2) != 0 ? null : str2;
        str3 = (i & 4) != 0 ? null : str3;
        z = (i & 16) != 0 ? false : z;
        map = (i & 32) != 0 ? i0.e() : map;
        kotlin.jvm.internal.i.f(str, "statusTab");
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = z;
        this.e = map;
    }
}
