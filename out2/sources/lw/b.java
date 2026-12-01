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
        public final int a;

        @Nullable
        public final String b;
        public final boolean c;

        @Nullable
        public final String d;

        @Nullable
        public final String e;

        @NotNull
        public final DisplayMode f;

        @Nullable
        public final String g;

        @Nullable
        public final String h;
        public final boolean i;

        @Nullable
        public final String j;

        @Nullable
        public final String k;

        @Nullable
        public final String l;

        @Nullable
        public final String m;

        @Nullable
        public final String n;

        public a(int i, @Nullable String str, boolean z, @Nullable String str2, @Nullable String str3, @NotNull DisplayMode displayMode, @Nullable String str4, @Nullable String str5, boolean z2, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable String str10) {
            kotlin.jvm.internal.i.f(displayMode, "displayMode");
            this.a = i;
            this.b = str;
            this.c = z;
            this.d = str2;
            this.e = str3;
            this.f = displayMode;
            this.g = str4;
            this.h = str5;
            this.i = z2;
            this.j = str6;
            this.k = str7;
            this.l = str8;
            this.m = str9;
            this.n = str10;
        }

        @Nullable
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1608760931") ? (String) iSurgeon.surgeon$dispatch("-1608760931", new Object[]{this}) : this.e;
        }

        @Nullable
        public final String b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1570166019") ? (String) iSurgeon.surgeon$dispatch("1570166019", new Object[]{this}) : this.n;
        }

        @Nullable
        public final String c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "342041454") ? (String) iSurgeon.surgeon$dispatch("342041454", new Object[]{this}) : this.h;
        }

        @Nullable
        public final String d() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1037466087") ? (String) iSurgeon.surgeon$dispatch("-1037466087", new Object[]{this}) : this.l;
        }

        @Nullable
        public final String e() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1140948940") ? (String) iSurgeon.surgeon$dispatch("-1140948940", new Object[]{this}) : this.b;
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
            return this.a == aVar.a && kotlin.jvm.internal.i.a(this.b, aVar.b) && this.c == aVar.c && kotlin.jvm.internal.i.a(this.d, aVar.d) && kotlin.jvm.internal.i.a(this.e, aVar.e) && this.f == aVar.f && kotlin.jvm.internal.i.a(this.g, aVar.g) && kotlin.jvm.internal.i.a(this.h, aVar.h) && this.i == aVar.i && kotlin.jvm.internal.i.a(this.j, aVar.j) && kotlin.jvm.internal.i.a(this.k, aVar.k) && kotlin.jvm.internal.i.a(this.l, aVar.l) && kotlin.jvm.internal.i.a(this.m, aVar.m) && kotlin.jvm.internal.i.a(this.n, aVar.n);
        }

        public final int f() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-22176367") ? ((Integer) iSurgeon.surgeon$dispatch("-22176367", new Object[]{this})).intValue() : this.a;
        }

        @NotNull
        public final DisplayMode g() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-517924661") ? (DisplayMode) iSurgeon.surgeon$dispatch("-517924661", new Object[]{this}) : this.f;
        }

        @Nullable
        public final String h() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "454420248") ? (String) iSurgeon.surgeon$dispatch("454420248", new Object[]{this}) : this.k;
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
            int i = this.a * 31;
            String str = this.b;
            int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
            boolean z = this.c;
            ?? r3 = z;
            if (z) {
                r3 = 1;
            }
            int i2 = (iHashCode + r3) * 31;
            String str2 = this.d;
            int iHashCode2 = (i2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.e;
            int iHashCode3 = (this.f.hashCode() + ((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31)) * 31;
            String str4 = this.g;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.h;
            int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
            boolean z2 = this.i;
            int i3 = (iHashCode5 + (z2 ? 1 : z2)) * 31;
            String str6 = this.j;
            int iHashCode6 = (i3 + (str6 == null ? 0 : str6.hashCode())) * 31;
            String str7 = this.k;
            int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
            String str8 = this.l;
            int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
            String str9 = this.m;
            int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
            String str10 = this.n;
            return iHashCode9 + (str10 != null ? str10.hashCode() : 0);
        }

        @Nullable
        public final String i() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-452211170") ? (String) iSurgeon.surgeon$dispatch("-452211170", new Object[]{this}) : this.d;
        }

        @Nullable
        public final String j() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1549854351") ? (String) iSurgeon.surgeon$dispatch("1549854351", new Object[]{this}) : this.m;
        }

        @Nullable
        public final String k() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-813815276") ? (String) iSurgeon.surgeon$dispatch("-813815276", new Object[]{this}) : this.g;
        }

        @Nullable
        public final String l() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "397490345") ? (String) iSurgeon.surgeon$dispatch("397490345", new Object[]{this}) : this.j;
        }

        public final boolean m() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "488819453") ? ((Boolean) iSurgeon.surgeon$dispatch("488819453", new Object[]{this})).booleanValue() : this.i;
        }

        public final boolean n() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1936291837") ? ((Boolean) iSurgeon.surgeon$dispatch("1936291837", new Object[]{this})).booleanValue() : this.c;
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "775059558")) {
                return (String) iSurgeon.surgeon$dispatch("775059558", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder("CoinOnly(coinCount=");
            sb.append(this.a);
            sb.append(", badgeText=");
            sb.append(this.b);
            sb.append(", showRedDot=");
            sb.append(this.c);
            sb.append(", imgUrl=");
            sb.append(this.d);
            sb.append(", actionUrl=");
            sb.append(this.e);
            sb.append(", displayMode=");
            sb.append(this.f);
            sb.append(", lottieUrl=");
            sb.append(this.g);
            sb.append(", appendCoinString=");
            sb.append(this.h);
            sb.append(", shouldPlayExpandAnimation=");
            sb.append(this.i);
            sb.append(", pillBgColor=");
            sb.append(this.j);
            sb.append(", fontColor=");
            sb.append(this.k);
            sb.append(", arrowImgUrl=");
            sb.append(this.l);
            sb.append(", itemBgColor=");
            sb.append(this.m);
            sb.append(", amountTextOverride=");
            return z0.b(sb, this.n, ')');
        }
    }

    /* JADX INFO: renamed from: lw.b$b, reason: collision with other inner class name */
    public static final class C0163b extends b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        public final String a;

        @Nullable
        public final String b;

        @Nullable
        public final String c;

        public C0163b(@Nullable String str, @Nullable String str2, @Nullable String str3) {
            this.a = str;
            this.b = str2;
            this.c = str3;
        }

        @Nullable
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-60172958") ? (String) iSurgeon.surgeon$dispatch("-60172958", new Object[]{this}) : this.b;
        }

        @Nullable
        public final String b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-398239623") ? (String) iSurgeon.surgeon$dispatch("-398239623", new Object[]{this}) : this.a;
        }

        @Nullable
        public final String c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-610755308") ? (String) iSurgeon.surgeon$dispatch("-610755308", new Object[]{this}) : this.c;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1629419202")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1629419202", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0163b)) {
                return false;
            }
            C0163b c0163b = (C0163b) obj;
            return kotlin.jvm.internal.i.a(this.a, c0163b.a) && kotlin.jvm.internal.i.a(this.b, c0163b.b) && kotlin.jvm.internal.i.a(this.c, c0163b.c);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1851478407")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-1851478407", new Object[]{this})).intValue();
            }
            String str = this.a;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.b;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.c;
            return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "84063915")) {
                return (String) iSurgeon.surgeon$dispatch("84063915", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder("Fallback(imgUrl=");
            sb.append(this.a);
            sb.append(", actionUrl=");
            sb.append(this.b);
            sb.append(", itemBgColor=");
            return z0.b(sb, this.c, ')');
        }
    }

    public static final class c extends b {

        @NotNull
        public static final c a = new c();
    }

    public static final class d extends b {

        @NotNull
        public static final d a = new d();
    }
}
