package c60;

import aa0.z0;
import androidx.credentials.d1;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final String a;

    @NotNull
    public final String b;

    @NotNull
    public final String c;

    @Nullable
    public final String d;

    @NotNull
    public final List<String> e;

    @Nullable
    public final String f;
    public final boolean g;
    public final boolean h;
    public final boolean i;
    public final boolean j;
    public final boolean k;

    @Nullable
    public final String l;

    @Nullable
    public final List<e.a> m;

    @Nullable
    public final String n;

    @Nullable
    public final String o;

    public f(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable String str4, @NotNull List<String> list, @Nullable String str5, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, @Nullable String str6, @Nullable List<e.a> list2, @Nullable String str7, @Nullable String str8) {
        i.f(str, "propertyValueId");
        i.f(str2, "parentId");
        i.f(list, "imgPathList");
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = list;
        this.f = str5;
        this.g = z;
        this.h = z2;
        this.i = z3;
        this.j = z4;
        this.k = z5;
        this.l = str6;
        this.m = list2;
        this.n = str7;
        this.o = str8;
    }

    public static f a(f fVar, boolean z, boolean z2, boolean z3, String str, int i) {
        String str2 = fVar.a;
        String str3 = fVar.b;
        String str4 = fVar.c;
        String str5 = fVar.d;
        List<String> list = fVar.e;
        String str6 = fVar.f;
        boolean z4 = (i & 64) != 0 ? fVar.g : z;
        boolean z5 = (i & 128) != 0 ? fVar.h : z2;
        boolean z6 = fVar.i;
        boolean z7 = z4;
        boolean z8 = z5;
        boolean z9 = fVar.j;
        boolean z11 = (i & 1024) != 0 ? fVar.k : z3;
        String str7 = (i & 2048) != 0 ? fVar.l : str;
        List<e.a> list2 = fVar.m;
        String str8 = fVar.n;
        String str9 = fVar.o;
        fVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        String str10 = str7;
        if (InstrumentAPI.support(iSurgeon, "1730843762")) {
            return (f) iSurgeon.surgeon$dispatch("1730843762", new Object[]{fVar, str2, str3, str4, str5, list, str6, Boolean.valueOf(z7), Boolean.valueOf(z8), Boolean.valueOf(z6), Boolean.valueOf(z9), Boolean.valueOf(z11), str10, list2, str8, str9});
        }
        i.f(str2, "propertyValueId");
        i.f(str3, "parentId");
        i.f(str4, "name");
        i.f(list, "imgPathList");
        return new f(str2, str3, str4, str5, list, str6, z7, z8, z6, z9, z11, str10, list2, str8, str9);
    }

    @Nullable
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1934807") ? (String) iSurgeon.surgeon$dispatch("1934807", new Object[]{this}) : this.n;
    }

    @Nullable
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1023062530") ? (String) iSurgeon.surgeon$dispatch("-1023062530", new Object[]{this}) : this.f;
    }

    public final boolean d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-38135049") ? ((Boolean) iSurgeon.surgeon$dispatch("-38135049", new Object[]{this})).booleanValue() : this.j;
    }

    public final boolean e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1862453966") ? ((Boolean) iSurgeon.surgeon$dispatch("-1862453966", new Object[]{this})).booleanValue() : this.i;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "761154405")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("761154405", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return i.a(this.a, fVar.a) && i.a(this.b, fVar.b) && i.a(this.c, fVar.c) && i.a(this.d, fVar.d) && i.a(this.e, fVar.e) && i.a(this.f, fVar.f) && this.g == fVar.g && this.h == fVar.h && this.i == fVar.i && this.j == fVar.j && this.k == fVar.k && i.a(this.l, fVar.l) && i.a(this.m, fVar.m) && i.a(this.n, fVar.n) && i.a(this.o, fVar.o);
    }

    @Nullable
    public final String f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2115833817") ? (String) iSurgeon.surgeon$dispatch("2115833817", new Object[]{this}) : this.l;
    }

    @Nullable
    public final String g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2068021490") ? (String) iSurgeon.surgeon$dispatch("-2068021490", new Object[]{this}) : this.d;
    }

    @NotNull
    public final List<String> h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1910171661") ? (List) iSurgeon.surgeon$dispatch("-1910171661", new Object[]{this}) : this.e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r4v11, types: [int] */
    /* JADX WARN: Type inference failed for: r4v13, types: [int] */
    /* JADX WARN: Type inference failed for: r4v15, types: [int] */
    /* JADX WARN: Type inference failed for: r4v17, types: [int] */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v26 */
    /* JADX WARN: Type inference failed for: r4v27 */
    /* JADX WARN: Type inference failed for: r4v28 */
    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-219174628")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-219174628", new Object[]{this})).intValue();
        }
        int iA = d1.a(d1.a(this.a.hashCode() * 31, 31, this.b), 31, this.c);
        String str = this.d;
        int iB = android.taobao.windvane.embed.a.b((iA + (str == null ? 0 : str.hashCode())) * 31, 31, this.e);
        String str2 = this.f;
        int iHashCode = (iB + (str2 == null ? 0 : str2.hashCode())) * 31;
        boolean z = this.g;
        ?? r4 = z;
        if (z) {
            r4 = 1;
        }
        int i = (iHashCode + r4) * 31;
        boolean z2 = this.h;
        ?? r5 = z2;
        if (z2) {
            r5 = 1;
        }
        int i2 = (i + r5) * 31;
        boolean z3 = this.i;
        ?? r6 = z3;
        if (z3) {
            r6 = 1;
        }
        int i3 = (i2 + r6) * 31;
        boolean z4 = this.j;
        ?? r7 = z4;
        if (z4) {
            r7 = 1;
        }
        int i4 = (i3 + r7) * 31;
        boolean z5 = this.k;
        int i5 = (i4 + (z5 ? 1 : z5)) * 31;
        String str3 = this.l;
        int iHashCode2 = (i5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<e.a> list = this.m;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        String str4 = this.n;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.o;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    @NotNull
    public final String i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "152313851") ? (String) iSurgeon.surgeon$dispatch("152313851", new Object[]{this}) : this.c;
    }

    @Nullable
    public final List<e.a> j() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1847470653") ? (List) iSurgeon.surgeon$dispatch("-1847470653", new Object[]{this}) : this.m;
    }

    @NotNull
    public final String k() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1221725475") ? (String) iSurgeon.surgeon$dispatch("-1221725475", new Object[]{this}) : this.a;
    }

    public final boolean l() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-189308761")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-189308761", new Object[]{this})).booleanValue();
        }
        String str = this.d;
        return ((str == null || str.length() == 0) && this.e.isEmpty()) ? false : true;
    }

    public final boolean m() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1657399109") ? ((Boolean) iSurgeon.surgeon$dispatch("-1657399109", new Object[]{this})).booleanValue() : this.h;
    }

    public final boolean n() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1140343673") ? ((Boolean) iSurgeon.surgeon$dispatch("-1140343673", new Object[]{this})).booleanValue() : this.k;
    }

    public final boolean o() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1920319645") ? ((Boolean) iSurgeon.surgeon$dispatch("-1920319645", new Object[]{this})).booleanValue() : this.g;
    }

    public final boolean p(boolean z) {
        boolean zBooleanValue;
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1298549282")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1298549282", new Object[]{this, Boolean.valueOf(z)})).booleanValue();
        }
        if (!l()) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1285531805")) {
                zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("1285531805", new Object[]{this, Boolean.valueOf(z)})).booleanValue();
            } else {
                zBooleanValue = (!z || (str = this.f) == null || str.length() == 0) ? false : true;
            }
            if (!zBooleanValue) {
                return false;
            }
        }
        return true;
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1062341016")) {
            return (String) iSurgeon.surgeon$dispatch("-1062341016", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("SkuPropertyValue(propertyValueId=");
        sb.append(this.a);
        sb.append(", parentId=");
        sb.append(this.b);
        sb.append(", name=");
        sb.append(this.c);
        sb.append(", imgPath=");
        sb.append(this.d);
        sb.append(", imgPathList=");
        sb.append(this.e);
        sb.append(", colorValue=");
        sb.append(this.f);
        sb.append(", isSelected=");
        sb.append(this.g);
        sb.append(", isEnable=");
        sb.append(this.h);
        sb.append(", hide=");
        sb.append(this.i);
        sb.append(", forceClick=");
        sb.append(this.j);
        sb.append(", isHot=");
        sb.append(this.k);
        sb.append(", hotIconUrl=");
        sb.append(this.l);
        sb.append(", propertySizeChartInfo=");
        sb.append(this.m);
        sb.append(", actionTarget=");
        sb.append(this.n);
        sb.append(", toast=");
        return z0.b(sb, this.o, ')');
    }

    public f(String str, String str2, String str3, String str4, List list, String str5, boolean z, String str6, List list2, String str7, String str8, int i) {
        this(str, str2, str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? EmptyList.INSTANCE : list, (i & 32) != 0 ? null : str5, false, true, false, false, (i & 1024) != 0 ? false : z, (i & 2048) != 0 ? null : str6, (i & 4096) != 0 ? null : list2, (i & 8192) != 0 ? null : str7, (i & 16384) != 0 ? null : str8);
    }
}
