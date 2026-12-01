package t60;

import aa0.z0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import kotlin.text.t;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final g a = new g();

    public static abstract class a {

        /* JADX INFO: renamed from: t60.g$a$a, reason: collision with other inner class name */
        public static final class C0206a extends a {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;
            public final int a;

            @NotNull
            public final String b;

            public C0206a(int i, @NotNull String str) {
                i.f(str, "tipText");
                this.a = i;
                this.b = str;
            }

            @NotNull
            public final String a() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "1296222356") ? (String) iSurgeon.surgeon$dispatch("1296222356", new Object[]{this}) : this.b;
            }

            public final boolean equals(@Nullable Object obj) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1645198977")) {
                    return ((Boolean) iSurgeon.surgeon$dispatch("-1645198977", new Object[]{this, obj})).booleanValue();
                }
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C0206a)) {
                    return false;
                }
                C0206a c0206a = (C0206a) obj;
                return this.a == c0206a.a && i.a(this.b, c0206a.b);
            }

            public final int hashCode() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "1179980598") ? ((Integer) iSurgeon.surgeon$dispatch("1179980598", new Object[]{this})).intValue() : this.b.hashCode() + (this.a * 31);
            }

            @NotNull
            public final String toString() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1650115470")) {
                    return (String) iSurgeon.surgeon$dispatch("1650115470", new Object[]{this});
                }
                StringBuilder sb = new StringBuilder("ExceedMaxLimit(maxLimit=");
                sb.append(this.a);
                sb.append(", tipText=");
                return z0.b(sb, this.b, ')');
            }
        }

        public static final class b extends a {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;
            public final int a;

            public b(int i) {
                this.a = i;
            }

            public final int a() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-352993074") ? ((Integer) iSurgeon.surgeon$dispatch("-352993074", new Object[]{this})).intValue() : this.a;
            }

            public final boolean equals(@Nullable Object obj) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "435907213")) {
                    return ((Boolean) iSurgeon.surgeon$dispatch("435907213", new Object[]{this, obj})).booleanValue();
                }
                if (this == obj) {
                    return true;
                }
                return (obj instanceof b) && this.a == ((b) obj).a;
            }

            public final int hashCode() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "1035999300") ? ((Integer) iSurgeon.surgeon$dispatch("1035999300", new Object[]{this})).intValue() : this.a;
            }

            @NotNull
            public final String toString() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "1739897920") ? (String) iSurgeon.surgeon$dispatch("1739897920", new Object[]{this}) : android.taobao.windvane.webview.c.a(new StringBuilder("InsufficientStock(availableStock="), this.a, ')');
            }
        }

        public static final class c extends a {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @NotNull
            public final String a;

            public c(@NotNull String str) {
                i.f(str, "tipText");
                this.a = str;
            }

            @NotNull
            public final String a() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-475358866") ? (String) iSurgeon.surgeon$dispatch("-475358866", new Object[]{this}) : this.a;
            }

            public final boolean equals(@Nullable Object obj) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1080274661")) {
                    return ((Boolean) iSurgeon.surgeon$dispatch("1080274661", new Object[]{this, obj})).booleanValue();
                }
                if (this == obj) {
                    return true;
                }
                return (obj instanceof c) && i.a(this.a, ((c) obj).a);
            }

            public final int hashCode() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-131330916") ? ((Integer) iSurgeon.surgeon$dispatch("-131330916", new Object[]{this})).intValue() : this.a.hashCode();
            }

            @NotNull
            public final String toString() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "240452328") ? (String) iSurgeon.surgeon$dispatch("240452328", new Object[]{this}) : z0.b(new StringBuilder("NotSalable(tipText="), this.a, ')');
            }
        }

        public static final class d extends a {

            @NotNull
            public static final d a = new d();
        }
    }

    @NotNull
    public final a a(int i, int i2, boolean z, @Nullable Integer num, @Nullable String str, @Nullable String str2, @Nullable String str3) {
        String strP;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "392359173")) {
            return (a) iSurgeon.surgeon$dispatch("392359173", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2), Boolean.valueOf(z), num, str, str2, str3});
        }
        if (i > i2) {
            return new a.b(i2);
        }
        if (!z) {
            if (str == null || str.length() <= 0) {
                str = "Out of stock";
            }
            return new a.c(str);
        }
        if (num == null || i <= num.intValue()) {
            return a.d.a;
        }
        if (str3 == null || str3.length() <= 0) {
            strP = "Maximum purchase limit: " + num;
        } else {
            strP = t.p(str3, "{0}", num.toString());
        }
        return new a.C0206a(num.intValue(), strP);
    }
}
