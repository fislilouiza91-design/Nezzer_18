package c60;

import aa0.z0;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final String a;

    @Nullable
    public final String b;

    @NotNull
    public final List<f> c;
    public final boolean d;
    public final boolean e;
    public final boolean f;

    @Nullable
    public final String g;

    @Nullable
    public final b h;

    @Nullable
    public final JSONArray i;

    @Nullable
    public final String j;

    @Nullable
    public final String k;

    @Nullable
    public final String l;

    @Nullable
    public final String m;

    @Nullable
    public final List<a> n;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        public final String a;

        @Nullable
        public final String b;

        public a(@Nullable String str, @Nullable String str2) {
            this.a = str;
            this.b = str2;
        }

        @Nullable
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "398544867") ? (String) iSurgeon.surgeon$dispatch("398544867", new Object[]{this}) : this.a;
        }

        @Nullable
        public final String b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-2044073137") ? (String) iSurgeon.surgeon$dispatch("-2044073137", new Object[]{this}) : this.b;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1007385421")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1007385421", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return i.a(this.a, aVar.a) && i.a(this.b, aVar.b);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "92907780")) {
                return ((Integer) iSurgeon.surgeon$dispatch("92907780", new Object[]{this})).intValue();
            }
            String str = this.a;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.b;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2019114112")) {
                return (String) iSurgeon.surgeon$dispatch("-2019114112", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder("SizeChartInfo(name=");
            sb.append(this.a);
            sb.append(", value=");
            return z0.b(sb, this.b, ')');
        }
    }

    public static final class b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        public final String a;

        @Nullable
        public final String b;

        @Nullable
        public final String c;
        public final boolean d;

        public b(@Nullable String str, @Nullable String str2, @Nullable String str3, boolean z) {
            this.a = str;
            this.b = str2;
            this.c = str3;
            this.d = z;
        }

        public final boolean a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-906699725") ? ((Boolean) iSurgeon.surgeon$dispatch("-906699725", new Object[]{this})).booleanValue() : this.d;
        }

        @Nullable
        public final String b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1177996903") ? (String) iSurgeon.surgeon$dispatch("1177996903", new Object[]{this}) : this.c;
        }

        @Nullable
        public final String c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-490670624") ? (String) iSurgeon.surgeon$dispatch("-490670624", new Object[]{this}) : this.a;
        }

        @Nullable
        public final String d() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-2075954505") ? (String) iSurgeon.surgeon$dispatch("-2075954505", new Object[]{this}) : this.b;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1136229091")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1136229091", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return i.a(this.a, bVar.a) && i.a(this.b, bVar.b) && i.a(this.c, bVar.c) && this.d == bVar.d;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v0 */
        /* JADX WARN: Type inference failed for: r1v1, types: [int] */
        /* JADX WARN: Type inference failed for: r1v2 */
        /* JADX WARN: Type inference failed for: r2v9, types: [int] */
        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-253389670")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-253389670", new Object[]{this})).intValue();
            }
            String str = this.a;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.b;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.c;
            int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
            boolean z = this.d;
            return iHashCode3 + (z ? 1 : z);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1975039658")) {
                return (String) iSurgeon.surgeon$dispatch("1975039658", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder("SizeInfo(title=");
            sb.append(this.a);
            sb.append(", url=");
            sb.append(this.b);
            sb.append(", icon=");
            sb.append(this.c);
            sb.append(", hasSizeInfo=");
            return androidx.recyclerview.widget.c.c(sb, this.d, ')');
        }
    }

    public e(int i, String str, boolean z, List list) {
        this(str, null, list, false, (i & 16) != 0 ? false : z, true, null, null, null, null, null, null, null, null);
    }

    public static e a(e eVar, ArrayList arrayList, int i) {
        String str = eVar.a;
        String str2 = eVar.b;
        List<f> list = (i & 4) != 0 ? eVar.c : arrayList;
        boolean z = eVar.d;
        boolean z2 = eVar.e;
        boolean z3 = (i & 32) != 0 ? eVar.f : false;
        String str3 = eVar.g;
        b bVar = eVar.h;
        JSONArray jSONArray = eVar.i;
        String str4 = eVar.j;
        String str5 = eVar.k;
        String str6 = eVar.l;
        String str7 = eVar.m;
        List<a> list2 = eVar.n;
        eVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "633691593")) {
            return (e) iSurgeon.surgeon$dispatch("633691593", new Object[]{eVar, str, str2, list, Boolean.valueOf(z), Boolean.valueOf(z2), Boolean.valueOf(z3), str3, bVar, jSONArray, str4, str5, str6, str7, list2});
        }
        i.f(str, "skuPropertyId");
        i.f(list, "propValues");
        return new e(str, str2, list, z, z2, z3, str3, bVar, jSONArray, str4, str5, str6, str7, list2);
    }

    @Nullable
    public final JSONArray b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-16759767") ? (JSONArray) iSurgeon.surgeon$dispatch("-16759767", new Object[]{this}) : this.i;
    }

    @Nullable
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-702251212") ? (String) iSurgeon.surgeon$dispatch("-702251212", new Object[]{this}) : this.j;
    }

    public final boolean d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1234799787") ? ((Boolean) iSurgeon.surgeon$dispatch("-1234799787", new Object[]{this})).booleanValue() : this.e;
    }

    public final boolean e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-665500452") ? ((Boolean) iSurgeon.surgeon$dispatch("-665500452", new Object[]{this})).booleanValue() : this.f;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "219318548")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("219318548", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return i.a(this.a, eVar.a) && i.a(this.b, eVar.b) && i.a(this.c, eVar.c) && this.d == eVar.d && this.e == eVar.e && this.f == eVar.f && i.a(this.g, eVar.g) && i.a(this.h, eVar.h) && i.a(this.i, eVar.i) && i.a(this.j, eVar.j) && i.a(this.k, eVar.k) && i.a(this.l, eVar.l) && i.a(this.m, eVar.m) && i.a(this.n, eVar.n);
    }

    @NotNull
    public final List<f> f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1761992661") ? (List) iSurgeon.surgeon$dispatch("-1761992661", new Object[]{this}) : this.c;
    }

    @Nullable
    public final List<a> g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "851179959") ? (List) iSurgeon.surgeon$dispatch("851179959", new Object[]{this}) : this.n;
    }

    @Nullable
    public final b h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1081113201") ? (b) iSurgeon.surgeon$dispatch("-1081113201", new Object[]{this}) : this.h;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v31 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v6, types: [int] */
    /* JADX WARN: Type inference failed for: r4v8, types: [int] */
    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1188766923")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1188766923", new Object[]{this})).intValue();
        }
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iB = android.taobao.windvane.embed.a.b((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.c);
        boolean z = this.d;
        ?? r4 = z;
        if (z) {
            r4 = 1;
        }
        int i = (iB + r4) * 31;
        boolean z2 = this.e;
        ?? r5 = z2;
        if (z2) {
            r5 = 1;
        }
        int i2 = (i + r5) * 31;
        boolean z3 = this.f;
        int i3 = (i2 + (z3 ? 1 : z3)) * 31;
        String str2 = this.g;
        int iHashCode2 = (i3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        b bVar = this.h;
        int iHashCode3 = (iHashCode2 + (bVar == null ? 0 : bVar.hashCode())) * 31;
        JSONArray jSONArray = this.i;
        int iHashCode4 = (iHashCode3 + (jSONArray == null ? 0 : jSONArray.hashCode())) * 31;
        String str3 = this.j;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.k;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.l;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.m;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        List<a> list = this.n;
        return iHashCode8 + (list != null ? list.hashCode() : 0);
    }

    @Nullable
    public final String i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-695544515") ? (String) iSurgeon.surgeon$dispatch("-695544515", new Object[]{this}) : this.m;
    }

    @NotNull
    public final String j() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1027518916") ? (String) iSurgeon.surgeon$dispatch("1027518916", new Object[]{this}) : this.a;
    }

    @Nullable
    public final String k() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-325916748") ? (String) iSurgeon.surgeon$dispatch("-325916748", new Object[]{this}) : this.b;
    }

    @Nullable
    public final String l() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-725719260") ? (String) iSurgeon.surgeon$dispatch("-725719260", new Object[]{this}) : this.l;
    }

    @Nullable
    public final String m() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1060744055") ? (String) iSurgeon.surgeon$dispatch("-1060744055", new Object[]{this}) : this.k;
    }

    public final boolean n() {
        String strD;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1565969222")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1565969222", new Object[]{this})).booleanValue();
        }
        b bVar = this.h;
        return bVar != null && bVar.a() && (strD = bVar.d()) != null && strD.length() > 0;
    }

    public final boolean o() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-977294759") ? ((Boolean) iSurgeon.surgeon$dispatch("-977294759", new Object[]{this})).booleanValue() : this.d;
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-679383399")) {
            return (String) iSurgeon.surgeon$dispatch("-679383399", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("SkuProperty(skuPropertyId=");
        sb.append(this.a);
        sb.append(", skuPropertyName=");
        sb.append(this.b);
        sb.append(", propValues=");
        sb.append(this.c);
        sb.append(", isShowTypeColor=");
        sb.append(this.d);
        sb.append(", hasSkuImage=");
        sb.append(this.e);
        sb.append(", needToDisplay=");
        sb.append(this.f);
        sb.append(", sizeChartUrl=");
        sb.append(this.g);
        sb.append(", sizeInfo=");
        sb.append(this.h);
        sb.append(", countryList=");
        sb.append(this.i);
        sb.append(", defaultCountry=");
        sb.append(this.j);
        sb.append(", skuSizePanelTitle=");
        sb.append(this.k);
        sb.append(", skuSizePanelButtonText=");
        sb.append(this.l);
        sb.append(", sizeTipTitle=");
        sb.append(this.m);
        sb.append(", propertySizeChartInfoForWigs=");
        return d20.c.a(sb, this.n, ')');
    }

    public e(@NotNull String str, @Nullable String str2, @NotNull List<f> list, boolean z, boolean z2, boolean z3, @Nullable String str3, @Nullable b bVar, @Nullable JSONArray jSONArray, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable List<a> list2) {
        i.f(str, "skuPropertyId");
        i.f(list, "propValues");
        this.a = str;
        this.b = str2;
        this.c = list;
        this.d = z;
        this.e = z2;
        this.f = z3;
        this.g = str3;
        this.h = bVar;
        this.i = jSONArray;
        this.j = str4;
        this.k = str5;
        this.l = str6;
        this.m = str7;
        this.n = list2;
    }
}
