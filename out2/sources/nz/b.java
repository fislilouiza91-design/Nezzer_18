package nz;

import androidx.credentials.d1;
import com.alibaba.aliexpresshd.home.ui.j;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.order.ui.OrderSearchActivity;
import java.util.Map;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final String a;

    @NotNull
    public final String b;

    @NotNull
    public final String c;

    @NotNull
    public final Map<String, String> d;

    @NotNull
    public final String e;

    @NotNull
    public final String f;
    public final int g;
    public final boolean h;
    public final boolean i;
    public final boolean j;

    public b() {
        throw null;
    }

    public b(String str, String str2, String str3, String str4, Map map) {
        i.f(str, "query");
        this.a = OrderSearchActivity.CLICK_CONTROL_SPM;
        this.b = str;
        this.c = str2;
        this.d = map;
        this.e = str3;
        this.f = str4;
        this.g = 20;
        this.h = true;
        this.i = true;
        this.j = true;
    }

    public final boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "776453514") ? ((Boolean) iSurgeon.surgeon$dispatch("776453514", new Object[]{this})).booleanValue() : this.h;
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-103391470") ? ((Boolean) iSurgeon.surgeon$dispatch("-103391470", new Object[]{this})).booleanValue() : this.j;
    }

    public final boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "48650247") ? ((Boolean) iSurgeon.surgeon$dispatch("48650247", new Object[]{this})).booleanValue() : this.i;
    }

    @NotNull
    public final Map<String, String> d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "714098102") ? (Map) iSurgeon.surgeon$dispatch("714098102", new Object[]{this}) : this.d;
    }

    @NotNull
    public final String e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-516077877") ? (String) iSurgeon.surgeon$dispatch("-516077877", new Object[]{this}) : this.c;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1257523458")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1257523458", new Object[]{this, obj})).booleanValue();
        }
        if (this != obj) {
            if (obj instanceof b) {
                b bVar = (b) obj;
                if (i.a(this.a, bVar.a) && i.a(this.b, bVar.b) && i.a(this.c, bVar.c) && i.a(this.d, bVar.d) && i.a(this.e, bVar.e) && i.a(this.f, bVar.f) && this.g == bVar.g && this.h == bVar.h && this.i == bVar.i && this.j == bVar.j) {
                }
            }
            return false;
        }
        return true;
    }

    @NotNull
    public final String f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-494045625") ? (String) iSurgeon.surgeon$dispatch("-494045625", new Object[]{this}) : this.f;
    }

    public final int g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-102539722") ? ((Integer) iSurgeon.surgeon$dispatch("-102539722", new Object[]{this})).intValue() : this.g;
    }

    @NotNull
    public final String h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-795915759") ? (String) iSurgeon.surgeon$dispatch("-795915759", new Object[]{this}) : this.b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r1v11, types: [int] */
    /* JADX WARN: Type inference failed for: r1v13, types: [int] */
    /* JADX WARN: Type inference failed for: r1v15, types: [int] */
    /* JADX WARN: Type inference failed for: r3v10, types: [int] */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v8, types: [int] */
    public final int hashCode() {
        ?? r3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1696169799")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1696169799", new Object[]{this})).intValue();
        }
        int iA = (d1.a(d1.a(j.b(d1.a(d1.a(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31, this.f) + this.g) * 31;
        boolean z = this.h;
        if (z) {
            r3 = z;
            r3 = 1;
        }
        r3 = z;
        int i = (iA + r3) * 31;
        boolean z2 = this.i;
        ?? r4 = z2;
        if (z2) {
            r4 = 1;
        }
        int i2 = (i + r4) * 31;
        boolean z3 = this.j;
        return i2 + (z3 ? 1 : z3);
    }

    @NotNull
    public final String i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "180994005") ? (String) iSurgeon.surgeon$dispatch("180994005", new Object[]{this}) : this.a;
    }

    @NotNull
    public final String j() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1297067489") ? (String) iSurgeon.surgeon$dispatch("-1297067489", new Object[]{this}) : this.e;
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1440197739")) {
            return (String) iSurgeon.surgeon$dispatch("1440197739", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("SearchListConfig(scene=");
        sb.append(this.a);
        sb.append(", query=");
        sb.append(this.b);
        sb.append(", osf=");
        sb.append(this.c);
        sb.append(", extraParams=");
        sb.append(this.d);
        sb.append(", spmB=");
        sb.append(this.e);
        sb.append(", pageName=");
        sb.append(this.f);
        sb.append(", pageSize=");
        sb.append(this.g);
        sb.append(", enableAutoLoadMore=");
        sb.append(this.h);
        sb.append(", enableSkeleton=");
        sb.append(this.i);
        sb.append(", enableSearchHistory=");
        return androidx.recyclerview.widget.c.c(sb, this.j, ')');
    }
}
