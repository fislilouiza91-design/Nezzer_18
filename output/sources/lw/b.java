package lw;

import aa0.z0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aehome.modules.topBar.types.DisplayMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public abstract class b {

    public static final class a extends b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f61442a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public final String f61443b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f61444c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @Nullable
        public final String f61445d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @Nullable
        public final String f61446e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @NotNull
        public final DisplayMode f61447f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @Nullable
        public final String f61448g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @Nullable
        public final String f61449h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final boolean f61450i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        @Nullable
        public final String f61451j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        @Nullable
        public final String f61452k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        @Nullable
        public final String f61453l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        @Nullable
        public final String f61454m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        @Nullable
        public final String f61455n;

        public a(int i12, @Nullable String str, boolean z12, @Nullable String str2, @Nullable String str3, @NotNull DisplayMode displayMode, @Nullable String str4, @Nullable String str5, boolean z13, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable String str10) {
            kotlin.jvm.internal.i.f(displayMode, "displayMode");
            this.f61442a = i12;
            this.f61443b = str;
            this.f61444c = z12;
            this.f61445d = str2;
            this.f61446e = str3;
            this.f61447f = displayMode;
            this.f61448g = str4;
            this.f61449h = str5;
            this.f61450i = z13;
            this.f61451j = str6;
            this.f61452k = str7;
            this.f61453l = str8;
            this.f61454m = str9;
            this.f61455n = str10;
        }

        @Nullable
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1608760931") ? (String) iSurgeon.surgeon$dispatch("-1608760931", new Object[]{this}) : this.f61446e;
        }

        @Nullable
        public final String b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1570166019") ? (String) iSurgeon.surgeon$dispatch("1570166019", new Object[]{this}) : this.f61455n;
        }

        @Nullable
        public final String c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "342041454") ? (String) iSurgeon.surgeon$dispatch("342041454", new Object[]{this}) : this.f61449h;
        }

        @Nullable
        public final String d() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1037466087") ? (String) iSurgeon.surgeon$dispatch("-1037466087", new Object[]{this}) : this.f61453l;
        }

        @Nullable
        public final String e() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1140948940") ? (String) iSurgeon.surgeon$dispatch("-1140948940", new Object[]{this}) : this.f61443b;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "543330727")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("543330727", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f61442a == aVar.f61442a && kotlin.jvm.internal.i.a(this.f61443b, aVar.f61443b) && this.f61444c == aVar.f61444c && kotlin.jvm.internal.i.a(this.f61445d, aVar.f61445d) && kotlin.jvm.internal.i.a(this.f61446e, aVar.f61446e) && this.f61447f == aVar.f61447f && kotlin.jvm.internal.i.a(this.f61448g, aVar.f61448g) && kotlin.jvm.internal.i.a(this.f61449h, aVar.f61449h) && this.f61450i == aVar.f61450i && kotlin.jvm.internal.i.a(this.f61451j, aVar.f61451j) && kotlin.jvm.internal.i.a(this.f61452k, aVar.f61452k) && kotlin.jvm.internal.i.a(this.f61453l, aVar.f61453l) && kotlin.jvm.internal.i.a(this.f61454m, aVar.f61454m) && kotlin.jvm.internal.i.a(this.f61455n, aVar.f61455n);
        }

        public final int f() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-22176367") ? ((Integer) iSurgeon.surgeon$dispatch("-22176367", new Object[]{this})).intValue() : this.f61442a;
        }

        @NotNull
        public final DisplayMode g() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-517924661") ? (DisplayMode) iSurgeon.surgeon$dispatch("-517924661", new Object[]{this}) : this.f61447f;
        }

        @Nullable
        public final String h() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "454420248") ? (String) iSurgeon.surgeon$dispatch("454420248", new Object[]{this}) : this.f61452k;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v0 */
        /* JADX WARN: Type inference failed for: r1v1, types: [int] */
        /* JADX WARN: Type inference failed for: r1v19 */
        /* JADX WARN: Type inference failed for: r3v33 */
        /* JADX WARN: Type inference failed for: r3v35 */
        /* JADX WARN: Type inference failed for: r3v5, types: [int] */
        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "830255966")) {
                return ((Integer) iSurgeon.surgeon$dispatch("830255966", new Object[]{this})).intValue();
            }
            int i12 = this.f61442a * 31;
            String str = this.f61443b;
            int iHashCode = (i12 + (str == null ? 0 : str.hashCode())) * 31;
            boolean z12 = this.f61444c;
            ?? r6 = z12;
            if (z12) {
                r6 = 1;
            }
            int i13 = (iHashCode + r6) * 31;
            String str2 = this.f61445d;
            int iHashCode2 = (i13 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.f61446e;
            int iHashCode3 = (this.f61447f.hashCode() + ((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31)) * 31;
            String str4 = this.f61448g;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.f61449h;
            int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
            boolean z13 = this.f61450i;
            int i14 = (iHashCode5 + (z13 ? 1 : z13)) * 31;
            String str6 = this.f61451j;
            int iHashCode6 = (i14 + (str6 == null ? 0 : str6.hashCode())) * 31;
            String str7 = this.f61452k;
            int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
            String str8 = this.f61453l;
            int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
            String str9 = this.f61454m;
            int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
            String str10 = this.f61455n;
            return iHashCode9 + (str10 != null ? str10.hashCode() : 0);
        }

        @Nullable
        public final String i() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-452211170") ? (String) iSurgeon.surgeon$dispatch("-452211170", new Object[]{this}) : this.f61445d;
        }

        @Nullable
        public final String j() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1549854351") ? (String) iSurgeon.surgeon$dispatch("1549854351", new Object[]{this}) : this.f61454m;
        }

        @Nullable
        public final String k() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-813815276") ? (String) iSurgeon.surgeon$dispatch("-813815276", new Object[]{this}) : this.f61448g;
        }

        @Nullable
        public final String l() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "397490345") ? (String) iSurgeon.surgeon$dispatch("397490345", new Object[]{this}) : this.f61451j;
        }

        public final boolean m() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "488819453") ? ((Boolean) iSurgeon.surgeon$dispatch("488819453", new Object[]{this})).booleanValue() : this.f61450i;
        }

        public final boolean n() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1936291837") ? ((Boolean) iSurgeon.surgeon$dispatch("1936291837", new Object[]{this})).booleanValue() : this.f61444c;
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "775059558")) {
                return (String) iSurgeon.surgeon$dispatch("775059558", new Object[]{this});
            }
            StringBuilder sb2 = new StringBuilder("CoinOnly(coinCount=");
            sb2.append(this.f61442a);
            sb2.append(", badgeText=");
            sb2.append(this.f61443b);
            sb2.append(", showRedDot=");
            sb2.append(this.f61444c);
            sb2.append(", imgUrl=");
            sb2.append(this.f61445d);
            sb2.append(", actionUrl=");
            sb2.append(this.f61446e);
            sb2.append(", displayMode=");
            sb2.append(this.f61447f);
            sb2.append(", lottieUrl=");
            sb2.append(this.f61448g);
            sb2.append(", appendCoinString=");
            sb2.append(this.f61449h);
            sb2.append(", shouldPlayExpandAnimation=");
            sb2.append(this.f61450i);
            sb2.append(", pillBgColor=");
            sb2.append(this.f61451j);
            sb2.append(", fontColor=");
            sb2.append(this.f61452k);
            sb2.append(", arrowImgUrl=");
            sb2.append(this.f61453l);
            sb2.append(", itemBgColor=");
            sb2.append(this.f61454m);
            sb2.append(", amountTextOverride=");
            return z0.b(sb2, this.f61455n, ')');
        }
    }

    /* JADX INFO: renamed from: lw.b$b, reason: collision with other inner class name */
    public static final class C0754b extends b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        public final String f61456a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public final String f61457b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        public final String f61458c;

        public C0754b(@Nullable String str, @Nullable String str2, @Nullable String str3) {
            this.f61456a = str;
            this.f61457b = str2;
            this.f61458c = str3;
        }

        @Nullable
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-60172958") ? (String) iSurgeon.surgeon$dispatch("-60172958", new Object[]{this}) : this.f61457b;
        }

        @Nullable
        public final String b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-398239623") ? (String) iSurgeon.surgeon$dispatch("-398239623", new Object[]{this}) : this.f61456a;
        }

        @Nullable
        public final String c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-610755308") ? (String) iSurgeon.surgeon$dispatch("-610755308", new Object[]{this}) : this.f61458c;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1629419202")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1629419202", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0754b)) {
                return false;
            }
            C0754b c0754b = (C0754b) obj;
            return kotlin.jvm.internal.i.a(this.f61456a, c0754b.f61456a) && kotlin.jvm.internal.i.a(this.f61457b, c0754b.f61457b) && kotlin.jvm.internal.i.a(this.f61458c, c0754b.f61458c);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1851478407")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-1851478407", new Object[]{this})).intValue();
            }
            String str = this.f61456a;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.f61457b;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.f61458c;
            return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "84063915")) {
                return (String) iSurgeon.surgeon$dispatch("84063915", new Object[]{this});
            }
            StringBuilder sb2 = new StringBuilder("Fallback(imgUrl=");
            sb2.append(this.f61456a);
            sb2.append(", actionUrl=");
            sb2.append(this.f61457b);
            sb2.append(", itemBgColor=");
            return z0.b(sb2, this.f61458c, ')');
        }
    }

    public static final class c extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public static final c f61459a = new c();
    }

    public static final class d extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public static final d f61460a = new d();
    }
}
