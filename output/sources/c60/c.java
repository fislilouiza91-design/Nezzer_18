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

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f6440a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final String f6441b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final String f6442c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final String f6443d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public final String f6444e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public final String f6445f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public final String f6446g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f6447h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public final String f6448i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public final List<f> f6449j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f6450k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @Nullable
    public final String f6451l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f6452m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @Nullable
    public final a f6453n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    public final String f6454o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    public final String f6455p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    public final String f6456q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    public final b f6457r;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        public final Integer f6458a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public final String f6459b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        public final String f6460c;

        public a() {
            this(null, null, null);
        }

        @Nullable
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-349214432") ? (String) iSurgeon.surgeon$dispatch("-349214432", new Object[]{this}) : this.f6459b;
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
            return i.a(this.f6458a, aVar.f6458a) && i.a(this.f6459b, aVar.f6459b) && i.a(this.f6460c, aVar.f6460c);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "531770921")) {
                return ((Integer) iSurgeon.surgeon$dispatch("531770921", new Object[]{this})).intValue();
            }
            Integer num = this.f6458a;
            int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
            String str = this.f6459b;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.f6460c;
            return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "906923259")) {
                return (String) iSurgeon.surgeon$dispatch("906923259", new Object[]{this});
            }
            StringBuilder sb2 = new StringBuilder("LimitBuyInfo(limitBuyCount=");
            sb2.append(this.f6458a);
            sb2.append(", limitBuyTips=");
            sb2.append(this.f6459b);
            sb2.append(", skuId=");
            return z0.b(sb2, this.f6460c, ')');
        }

        public a(@Nullable Integer num, @Nullable String str, @Nullable String str2) {
            this.f6458a = num;
            this.f6459b = str;
            this.f6460c = str2;
        }
    }

    public static final class b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        public final String f6461a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public final String f6462b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f6463c;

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
            return i.a(this.f6461a, bVar.f6461a) && i.a(this.f6462b, bVar.f6462b) && this.f6463c == bVar.f6463c;
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1401290286")) {
                return ((Integer) iSurgeon.surgeon$dispatch("1401290286", new Object[]{this})).intValue();
            }
            String str = this.f6461a;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.f6462b;
            return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.f6463c;
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "556672918")) {
                return (String) iSurgeon.surgeon$dispatch("556672918", new Object[]{this});
            }
            StringBuilder sb2 = new StringBuilder("SkuDailyAmount(currency=");
            sb2.append(this.f6461a);
            sb2.append(", formatedAmount=");
            sb2.append(this.f6462b);
            sb2.append(", value=");
            return android.taobao.windvane.webview.c.a(sb2, this.f6463c, ')');
        }

        public b(@Nullable String str, @Nullable String str2, int i12) {
            this.f6461a = str;
            this.f6462b = str2;
            this.f6463c = i12;
        }
    }

    public c(@NotNull String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, int i12, @Nullable String str8, @NotNull List<f> propValueList, boolean z12, @Nullable String str9, int i13, @Nullable a aVar, @Nullable String str10, @Nullable String str11, @Nullable String str12, @Nullable b bVar) {
        i.f(propValueList, "propValueList");
        this.f6440a = str;
        this.f6441b = str2;
        this.f6442c = str3;
        this.f6443d = str4;
        this.f6444e = str5;
        this.f6445f = str6;
        this.f6446g = str7;
        this.f6447h = i12;
        this.f6448i = str8;
        this.f6449j = propValueList;
        this.f6450k = z12;
        this.f6451l = str9;
        this.f6452m = i13;
        this.f6453n = aVar;
        this.f6454o = str10;
        this.f6455p = str11;
        this.f6456q = str12;
        this.f6457r = bVar;
    }

    @Nullable
    public final a a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1267250513") ? (a) iSurgeon.surgeon$dispatch("-1267250513", new Object[]{this}) : this.f6453n;
    }

    public final int b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-346295050") ? ((Integer) iSurgeon.surgeon$dispatch("-346295050", new Object[]{this})).intValue() : this.f6452m;
    }

    public final boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1990525980") ? ((Boolean) iSurgeon.surgeon$dispatch("1990525980", new Object[]{this})).booleanValue() : this.f6450k;
    }

    @Nullable
    public final String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1305988862") ? (String) iSurgeon.surgeon$dispatch("1305988862", new Object[]{this}) : this.f6442c;
    }

    @Nullable
    public final String e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1700846415") ? (String) iSurgeon.surgeon$dispatch("-1700846415", new Object[]{this}) : this.f6454o;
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
        return i.a(this.f6440a, cVar.f6440a) && i.a(this.f6441b, cVar.f6441b) && i.a(this.f6442c, cVar.f6442c) && i.a(this.f6443d, cVar.f6443d) && i.a(this.f6444e, cVar.f6444e) && i.a(this.f6445f, cVar.f6445f) && i.a(this.f6446g, cVar.f6446g) && this.f6447h == cVar.f6447h && i.a(this.f6448i, cVar.f6448i) && i.a(this.f6449j, cVar.f6449j) && this.f6450k == cVar.f6450k && i.a(this.f6451l, cVar.f6451l) && this.f6452m == cVar.f6452m && i.a(this.f6453n, cVar.f6453n) && i.a(this.f6454o, cVar.f6454o) && i.a(this.f6455p, cVar.f6455p) && i.a(this.f6456q, cVar.f6456q) && i.a(this.f6457r, cVar.f6457r);
    }

    @NotNull
    public final String f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1453674920") ? (String) iSurgeon.surgeon$dispatch("1453674920", new Object[]{this}) : this.f6440a;
    }

    @Nullable
    public final String g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "139883244") ? (String) iSurgeon.surgeon$dispatch("139883244", new Object[]{this}) : this.f6441b;
    }

    public final int h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "791700781") ? ((Integer) iSurgeon.surgeon$dispatch("791700781", new Object[]{this})).intValue() : this.f6447h;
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
        int iHashCode = this.f6440a.hashCode() * 31;
        String str = this.f6441b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f6442c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f6443d;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f6444e;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f6445f;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.f6446g;
        int iHashCode7 = (((iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31) + this.f6447h) * 31;
        String str7 = this.f6448i;
        int iB = android.taobao.windvane.embed.a.b((iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31, 31, this.f6449j);
        boolean z12 = this.f6450k;
        int i12 = (iB + (z12 ? 1 : z12)) * 31;
        String str8 = this.f6451l;
        int iHashCode8 = (((i12 + (str8 == null ? 0 : str8.hashCode())) * 31) + this.f6452m) * 31;
        a aVar = this.f6453n;
        int iHashCode9 = (iHashCode8 + (aVar == null ? 0 : aVar.hashCode())) * 31;
        String str9 = this.f6454o;
        int iHashCode10 = (iHashCode9 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.f6455p;
        int iHashCode11 = (iHashCode10 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.f6456q;
        int iHashCode12 = (iHashCode11 + (str11 == null ? 0 : str11.hashCode())) * 31;
        b bVar = this.f6457r;
        return iHashCode12 + (bVar != null ? bVar.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1669717582")) {
            return (String) iSurgeon.surgeon$dispatch("-1669717582", new Object[]{this});
        }
        return "SkuInfo(skuId=" + this.f6440a + ", skuPropertyIds=" + this.f6441b + ", skuAttr=" + this.f6442c + ", displayPrice=" + this.f6443d + ", originPrice=" + this.f6444e + ", activityPrice=" + this.f6445f + ", bulkPrice=" + this.f6446g + ", stock=" + this.f6447h + ", skuImage=" + this.f6448i + ", propValueList=" + this.f6449j + ", salable=" + this.f6450k + ", freightCommitDay=" + this.f6451l + ", maxBuyCount=" + this.f6452m + ", limitBuyInfo=" + this.f6453n + ", skuExtraTips=" + this.f6454o + ", freightExt=" + this.f6455p + ", stockExtraInfo=" + this.f6456q + ", skuDailyAmount=" + this.f6457r + ')';
    }
}
