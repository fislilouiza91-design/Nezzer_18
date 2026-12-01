package c60;

import aa0.z0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.List;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final String a;

    @Nullable
    public final String b;

    @Nullable
    public final String c;

    @Nullable
    public final String d;

    @Nullable
    public final String e;

    @Nullable
    public final String f;

    @Nullable
    public final String g;
    public final int h;

    @Nullable
    public final String i;

    @NotNull
    public final List<f> j;
    public final boolean k;

    @Nullable
    public final String l;
    public final int m;

    @Nullable
    public final a n;

    @Nullable
    public final String o;

    @Nullable
    public final String p;

    @Nullable
    public final String q;

    @Nullable
    public final b r;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        public final Integer a;

        @Nullable
        public final String b;

        @Nullable
        public final String c;

        public a() {
            this(null, null, null);
        }

        @Nullable
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-349214432") ? (String) iSurgeon.surgeon$dispatch("-349214432", new Object[]{this}) : this.b;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-283699598")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-283699598", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return i.a(this.a, aVar.a) && i.a(this.b, aVar.b) && i.a(this.c, aVar.c);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "531770921")) {
                return ((Integer) iSurgeon.surgeon$dispatch("531770921", new Object[]{this})).intValue();
            }
            Integer num = this.a;
            int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
            String str = this.b;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.c;
            return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "906923259")) {
                return (String) iSurgeon.surgeon$dispatch("906923259", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder("LimitBuyInfo(limitBuyCount=");
            sb.append(this.a);
            sb.append(", limitBuyTips=");
            sb.append(this.b);
            sb.append(", skuId=");
            return z0.b(sb, this.c, ')');
        }

        public a(@Nullable Integer num, @Nullable String str, @Nullable String str2) {
            this.a = num;
            this.b = str;
            this.c = str2;
        }
    }

    public static final class b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        public final String a;

        @Nullable
        public final String b;
        public final int c;

        public b() {
            this(null, null, 0);
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1264829321")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1264829321", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return i.a(this.a, bVar.a) && i.a(this.b, bVar.b) && this.c == bVar.c;
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1401290286")) {
                return ((Integer) iSurgeon.surgeon$dispatch("1401290286", new Object[]{this})).intValue();
            }
            String str = this.a;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.b;
            return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.c;
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "556672918")) {
                return (String) iSurgeon.surgeon$dispatch("556672918", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder("SkuDailyAmount(currency=");
            sb.append(this.a);
            sb.append(", formatedAmount=");
            sb.append(this.b);
            sb.append(", value=");
            return android.taobao.windvane.webview.c.a(sb, this.c, ')');
        }

        public b(@Nullable String str, @Nullable String str2, int i) {
            this.a = str;
            this.b = str2;
            this.c = i;
        }
    }

    public c(@NotNull String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, int i, @Nullable String str8, @NotNull List<f> list, boolean z, @Nullable String str9, int i2, @Nullable a aVar, @Nullable String str10, @Nullable String str11, @Nullable String str12, @Nullable b bVar) {
        i.f(list, "propValueList");
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = str7;
        this.h = i;
        this.i = str8;
        this.j = list;
        this.k = z;
        this.l = str9;
        this.m = i2;
        this.n = aVar;
        this.o = str10;
        this.p = str11;
        this.q = str12;
        this.r = bVar;
    }

    @Nullable
    public final a a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1267250513") ? (a) iSurgeon.surgeon$dispatch("-1267250513", new Object[]{this}) : this.n;
    }

    public final int b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-346295050") ? ((Integer) iSurgeon.surgeon$dispatch("-346295050", new Object[]{this})).intValue() : this.m;
    }

    public final boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1990525980") ? ((Boolean) iSurgeon.surgeon$dispatch("1990525980", new Object[]{this})).booleanValue() : this.k;
    }

    @Nullable
    public final String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1305988862") ? (String) iSurgeon.surgeon$dispatch("1305988862", new Object[]{this}) : this.c;
    }

    @Nullable
    public final String e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1700846415") ? (String) iSurgeon.surgeon$dispatch("-1700846415", new Object[]{this}) : this.o;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-921006373")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-921006373", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return i.a(this.a, cVar.a) && i.a(this.b, cVar.b) && i.a(this.c, cVar.c) && i.a(this.d, cVar.d) && i.a(this.e, cVar.e) && i.a(this.f, cVar.f) && i.a(this.g, cVar.g) && this.h == cVar.h && i.a(this.i, cVar.i) && i.a(this.j, cVar.j) && this.k == cVar.k && i.a(this.l, cVar.l) && this.m == cVar.m && i.a(this.n, cVar.n) && i.a(this.o, cVar.o) && i.a(this.p, cVar.p) && i.a(this.q, cVar.q) && i.a(this.r, cVar.r);
    }

    @NotNull
    public final String f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1453674920") ? (String) iSurgeon.surgeon$dispatch("1453674920", new Object[]{this}) : this.a;
    }

    @Nullable
    public final String g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "139883244") ? (String) iSurgeon.surgeon$dispatch("139883244", new Object[]{this}) : this.b;
    }

    public final int h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "791700781") ? ((Integer) iSurgeon.surgeon$dispatch("791700781", new Object[]{this})).intValue() : this.h;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v24 */
    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1004693358")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1004693358", new Object[]{this})).intValue();
        }
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.d;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.e;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.g;
        int iHashCode7 = (((iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31) + this.h) * 31;
        String str7 = this.i;
        int iB = android.taobao.windvane.embed.a.b((iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31, 31, this.j);
        boolean z = this.k;
        int i = (iB + (z ? 1 : z)) * 31;
        String str8 = this.l;
        int iHashCode8 = (((i + (str8 == null ? 0 : str8.hashCode())) * 31) + this.m) * 31;
        a aVar = this.n;
        int iHashCode9 = (iHashCode8 + (aVar == null ? 0 : aVar.hashCode())) * 31;
        String str9 = this.o;
        int iHashCode10 = (iHashCode9 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.p;
        int iHashCode11 = (iHashCode10 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.q;
        int iHashCode12 = (iHashCode11 + (str11 == null ? 0 : str11.hashCode())) * 31;
        b bVar = this.r;
        return iHashCode12 + (bVar != null ? bVar.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1669717582")) {
            return (String) iSurgeon.surgeon$dispatch("-1669717582", new Object[]{this});
        }
        return "SkuInfo(skuId=" + this.a + ", skuPropertyIds=" + this.b + ", skuAttr=" + this.c + ", displayPrice=" + this.d + ", originPrice=" + this.e + ", activityPrice=" + this.f + ", bulkPrice=" + this.g + ", stock=" + this.h + ", skuImage=" + this.i + ", propValueList=" + this.j + ", salable=" + this.k + ", freightCommitDay=" + this.l + ", maxBuyCount=" + this.m + ", limitBuyInfo=" + this.n + ", skuExtraTips=" + this.o + ", freightExt=" + this.p + ", stockExtraInfo=" + this.q + ", skuDailyAmount=" + this.r + ')';
    }
}
