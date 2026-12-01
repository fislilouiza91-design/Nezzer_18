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

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f72856a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final String f72857b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final String f72858c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f72859d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final Map<String, String> f72860e;

    public g() {
        this(63, null, null, null, null, false);
    }

    public final boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1819405702") ? ((Boolean) iSurgeon.surgeon$dispatch("1819405702", new Object[]{this})).booleanValue() : this.f72859d;
    }

    @Nullable
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1942443021") ? (String) iSurgeon.surgeon$dispatch("-1942443021", new Object[]{this}) : this.f72857b;
    }

    @NotNull
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1460527240") ? (String) iSurgeon.surgeon$dispatch("-1460527240", new Object[]{this}) : this.f72856a;
    }

    @Nullable
    public final String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1221021891") ? (String) iSurgeon.surgeon$dispatch("1221021891", new Object[]{this}) : this.f72858c;
    }

    @NotNull
    public final Map<String, String> e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1032836341") ? (Map) iSurgeon.surgeon$dispatch("-1032836341", new Object[]{this}) : this.f72860e;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1588242198")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1588242198", new Object[]{this, obj})).booleanValue();
        }
        if (this != obj) {
            if (obj instanceof g) {
                g gVar = (g) obj;
                if (kotlin.jvm.internal.i.a(this.f72856a, gVar.f72856a) && kotlin.jvm.internal.i.a(this.f72857b, gVar.f72857b) && kotlin.jvm.internal.i.a(this.f72858c, gVar.f72858c) && this.f72859d == gVar.f72859d && kotlin.jvm.internal.i.a(this.f72860e, gVar.f72860e)) {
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
        int iHashCode = this.f72856a.hashCode() * 31;
        String str = this.f72857b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f72858c;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 961;
        boolean z12 = this.f72859d;
        return this.f72860e.hashCode() + ((iHashCode3 + (z12 ? 1 : z12)) * 31);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1192423209")) {
            return (String) iSurgeon.surgeon$dispatch("-1192423209", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("OrderListParams(statusTab=");
        sb2.append(this.f72856a);
        sb2.append(", searchWord=");
        sb2.append(this.f72857b);
        sb2.append(", timeOption=");
        sb2.append(this.f72858c);
        sb2.append(", shipToCountry=null, hideSearchBar=");
        sb2.append(this.f72859d);
        sb2.append(", urlParams=");
        return android.taobao.windvane.extra.uc.m.b(sb2, this.f72860e, ')');
    }

    public g(int i12, String statusTab, String str, String str2, Map map, boolean z12) {
        statusTab = (i12 & 1) != 0 ? "aeAllOrders" : statusTab;
        str = (i12 & 2) != 0 ? null : str;
        str2 = (i12 & 4) != 0 ? null : str2;
        z12 = (i12 & 16) != 0 ? false : z12;
        map = (i12 & 32) != 0 ? i0.e() : map;
        kotlin.jvm.internal.i.f(statusTab, "statusTab");
        this.f72856a = statusTab;
        this.f72857b = str;
        this.f72858c = str2;
        this.f72859d = z12;
        this.f72860e = map;
    }
}
