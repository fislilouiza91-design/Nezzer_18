package a60;

import aa0.z0;
import androidx.credentials.d1;
import aq0.a0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.types.DialogData;
import java.util.List;
import kotlin.collections.EmptyList;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public abstract class c {

    public static final class a extends c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final String a;

        @NotNull
        public final String b;

        @NotNull
        public final List<C0000a> c;

        @NotNull
        public final String d;

        /* JADX INFO: renamed from: a60.c$a$a, reason: collision with other inner class name */
        public static final class C0000a {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @NotNull
            public final String a;

            @NotNull
            public final String b;

            @NotNull
            public final String c;

            @NotNull
            public final String d;

            public C0000a(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4) {
                this.a = str;
                this.b = str2;
                this.c = str3;
                this.d = str4;
            }

            @NotNull
            public final String a() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1444425008")) {
                    return (String) iSurgeon.surgeon$dispatch("-1444425008", new Object[]{this});
                }
                String str = this.a;
                return str.length() == 0 ? this.b : str;
            }

            @NotNull
            public final String b() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "1581700471") ? (String) iSurgeon.surgeon$dispatch("1581700471", new Object[]{this}) : this.d;
            }

            @NotNull
            public final String c() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "382421814") ? (String) iSurgeon.surgeon$dispatch("382421814", new Object[]{this}) : this.b;
            }

            public final boolean equals(@Nullable Object obj) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "2010472330")) {
                    return ((Boolean) iSurgeon.surgeon$dispatch("2010472330", new Object[]{this, obj})).booleanValue();
                }
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C0000a)) {
                    return false;
                }
                C0000a c0000a = (C0000a) obj;
                return kotlin.jvm.internal.i.a(this.a, c0000a.a) && kotlin.jvm.internal.i.a(this.b, c0000a.b) && kotlin.jvm.internal.i.a(this.c, c0000a.c) && kotlin.jvm.internal.i.a(this.d, c0000a.d);
            }

            public final int hashCode() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-191518911") ? ((Integer) iSurgeon.surgeon$dispatch("-191518911", new Object[]{this})).intValue() : this.d.hashCode() + d1.a(d1.a(this.a.hashCode() * 31, 31, this.b), 31, this.c);
            }

            @NotNull
            public final String toString() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-988191005")) {
                    return (String) iSurgeon.surgeon$dispatch("-988191005", new Object[]{this});
                }
                StringBuilder sb = new StringBuilder("Factor(text=");
                sb.append(this.a);
                sb.append(", rawText=");
                sb.append(this.b);
                sb.append(", type=");
                sb.append(this.c);
                sb.append(", iconUrl=");
                return z0.b(sb, this.d, ')');
            }
        }

        public a(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull List list) {
            kotlin.jvm.internal.i.f(list, "factors");
            this.a = str;
            this.b = str2;
            this.c = list;
            this.d = str3;
        }

        @NotNull
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1092289793") ? (String) iSurgeon.surgeon$dispatch("-1092289793", new Object[]{this}) : this.d;
        }

        @NotNull
        public final List<C0000a> b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1628756873") ? (List) iSurgeon.surgeon$dispatch("1628756873", new Object[]{this}) : this.c;
        }

        @NotNull
        public final String c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1428240272") ? (String) iSurgeon.surgeon$dispatch("1428240272", new Object[]{this}) : this.b;
        }

        @NotNull
        public final String d() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-141116042") ? (String) iSurgeon.surgeon$dispatch("-141116042", new Object[]{this}) : this.a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "870410381")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("870410381", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return kotlin.jvm.internal.i.a(this.a, aVar.a) && kotlin.jvm.internal.i.a(this.b, aVar.b) && kotlin.jvm.internal.i.a(this.c, aVar.c) && kotlin.jvm.internal.i.a(this.d, aVar.d);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "794957380") ? ((Integer) iSurgeon.surgeon$dispatch("794957380", new Object[]{this})).intValue() : this.d.hashCode() + android.taobao.windvane.embed.a.b(d1.a(this.a.hashCode() * 31, 31, this.b), 31, this.c);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1970373056")) {
                return (String) iSurgeon.surgeon$dispatch("-1970373056", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder("AIGuideSummaryItem(title=");
            sb.append(this.a);
            sb.append(", subTitle=");
            sb.append(this.b);
            sb.append(", factors=");
            sb.append(this.c);
            sb.append(", actionTarget=");
            return z0.b(sb, this.d, ')');
        }
    }

    public static final class b extends c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final String a;

        @NotNull
        public final String b;

        @NotNull
        public final String c;

        @NotNull
        public final String d;

        public b(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4) {
            kotlin.jvm.internal.i.f(str3, "summaryHtml");
            this.a = str;
            this.b = str2;
            this.c = str3;
            this.d = str4;
        }

        @NotNull
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-949232928") ? (String) iSurgeon.surgeon$dispatch("-949232928", new Object[]{this}) : this.b;
        }

        @NotNull
        public final String b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1851703660") ? (String) iSurgeon.surgeon$dispatch("1851703660", new Object[]{this}) : this.c;
        }

        @NotNull
        public final String c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1559616160") ? (String) iSurgeon.surgeon$dispatch("1559616160", new Object[]{this}) : this.a;
        }

        @NotNull
        public final String d() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1565833086") ? (String) iSurgeon.surgeon$dispatch("-1565833086", new Object[]{this}) : this.d;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1547822960")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1547822960", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return kotlin.jvm.internal.i.a(this.a, bVar.a) && kotlin.jvm.internal.i.a(this.b, bVar.b) && kotlin.jvm.internal.i.a(this.c, bVar.c) && kotlin.jvm.internal.i.a(this.d, bVar.d);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "170732615") ? ((Integer) iSurgeon.surgeon$dispatch("170732615", new Object[]{this})).intValue() : this.d.hashCode() + d1.a(d1.a(this.a.hashCode() * 31, 31, this.b), 31, this.c);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "373804701")) {
                return (String) iSurgeon.surgeon$dispatch("373804701", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder("DescSummaryItem(titleText=");
            sb.append(this.a);
            sb.append(", subTitleText=");
            sb.append(this.b);
            sb.append(", summaryHtml=");
            sb.append(this.c);
            sb.append(", viewMoreText=");
            return z0.b(sb, this.d, ')');
        }
    }

    /* JADX INFO: renamed from: a60.c$c, reason: collision with other inner class name */
    public static final class C0001c extends c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final String a;

        public C0001c(String str) {
            kotlin.jvm.internal.i.f(str, DialogData.ActionBtn.ACTION_URL);
            this.a = str;
        }

        @NotNull
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "602932912") ? (String) iSurgeon.surgeon$dispatch("602932912", new Object[]{this}) : this.a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1717606902")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1717606902", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            return (obj instanceof C0001c) && kotlin.jvm.internal.i.a(this.a, ((C0001c) obj).a);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-197349951") ? ((Integer) iSurgeon.surgeon$dispatch("-197349951", new Object[]{this})).intValue() : this.a.hashCode() * 961;
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-594530205") ? (String) iSurgeon.surgeon$dispatch("-594530205", new Object[]{this}) : a0.b(new StringBuilder("ImageItem(url="), this.a, ", width=0, height=0)");
        }
    }

    public static final class d extends c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final String a;

        public d(@NotNull String str) {
            kotlin.jvm.internal.i.f(str, DialogData.ActionBtn.ACTION_URL);
            this.a = str;
        }

        @NotNull
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "409687641") ? (String) iSurgeon.surgeon$dispatch("409687641", new Object[]{this}) : this.a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "881724289")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("881724289", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            return (obj instanceof d) && kotlin.jvm.internal.i.a(this.a, ((d) obj).a);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-42262216") ? ((Integer) iSurgeon.surgeon$dispatch("-42262216", new Object[]{this})).intValue() : this.a.hashCode();
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1619641908") ? (String) iSurgeon.surgeon$dispatch("-1619641908", new Object[]{this}) : z0.b(new StringBuilder("PostSkuImageItem(url="), this.a, ')');
        }
    }

    public static final class e extends c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final boolean a;

        public e(boolean z) {
            this.a = z;
        }

        public final boolean a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-452045461") ? ((Boolean) iSurgeon.surgeon$dispatch("-452045461", new Object[]{this})).booleanValue() : this.a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "395467494")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("395467494", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            return (obj instanceof e) && this.a == ((e) obj).a;
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1911760227")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-1911760227", new Object[]{this})).intValue();
            }
            boolean z = this.a;
            if (z) {
                return 1;
            }
            return z ? 1 : 0;
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "486266631") ? (String) iSurgeon.surgeon$dispatch("486266631", new Object[]{this}) : androidx.recyclerview.widget.c.c(new StringBuilder("RecommendationItem(newUI="), this.a, ')');
        }
    }

    public static final class f extends c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final String a;

        @NotNull
        public final String b;
        public final float c;

        public f(@NotNull String str, @NotNull String str2, float f) {
            this.a = str;
            this.b = str2;
            this.c = f;
        }

        @NotNull
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1074842652") ? (String) iSurgeon.surgeon$dispatch("1074842652", new Object[]{this}) : this.b;
        }

        @NotNull
        public final String b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1981983902") ? (String) iSurgeon.surgeon$dispatch("1981983902", new Object[]{this}) : this.a;
        }

        public final float c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1334782881") ? ((Float) iSurgeon.surgeon$dispatch("1334782881", new Object[]{this})).floatValue() : this.c;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1319047207")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1319047207", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof f)) {
                return false;
            }
            f fVar = (f) obj;
            return kotlin.jvm.internal.i.a(this.a, fVar.a) && kotlin.jvm.internal.i.a(this.b, fVar.b) && Float.valueOf(this.c).equals(Float.valueOf(fVar.c));
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1585040930") ? ((Integer) iSurgeon.surgeon$dispatch("-1585040930", new Object[]{this})).intValue() : Float.floatToIntBits(this.c) + d1.a(this.a.hashCode() * 31, 31, this.b);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-947533338")) {
                return (String) iSurgeon.surgeon$dispatch("-947533338", new Object[]{this});
            }
            return "ReviewItem(imgUrl=" + this.a + ", buyerFeedback=" + this.b + ", rating=" + this.c + ')';
        }
    }

    public static final class h extends c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final String a;

        @NotNull
        public final String b;

        @NotNull
        public final List<String> c;

        @NotNull
        public final List<List<String>> d;

        @NotNull
        public final String e;

        public h(@NotNull String str, @NotNull String str2, @NotNull List list, @NotNull String str3, @NotNull List list2) {
            kotlin.jvm.internal.i.f(list, "columns");
            kotlin.jvm.internal.i.f(list2, "rows");
            this.a = str;
            this.b = str2;
            this.c = list;
            this.d = list2;
            this.e = str3;
        }

        @NotNull
        public final List<String> a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-2035627961") ? (List) iSurgeon.surgeon$dispatch("-2035627961", new Object[]{this}) : this.c;
        }

        @NotNull
        public final String b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1118534733") ? (String) iSurgeon.surgeon$dispatch("-1118534733", new Object[]{this}) : this.e;
        }

        @NotNull
        public final List<List<String>> c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1685520211") ? (List) iSurgeon.surgeon$dispatch("1685520211", new Object[]{this}) : this.d;
        }

        @NotNull
        public final String d() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-116572309") ? (String) iSurgeon.surgeon$dispatch("-116572309", new Object[]{this}) : this.b;
        }

        @NotNull
        public final String e() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1998383003") ? (String) iSurgeon.surgeon$dispatch("1998383003", new Object[]{this}) : this.a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1770710472")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1770710472", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof h)) {
                return false;
            }
            h hVar = (h) obj;
            return kotlin.jvm.internal.i.a(this.a, hVar.a) && kotlin.jvm.internal.i.a(this.b, hVar.b) && kotlin.jvm.internal.i.a(this.c, hVar.c) && kotlin.jvm.internal.i.a(this.d, hVar.d) && kotlin.jvm.internal.i.a(this.e, hVar.e);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-320116353") ? ((Integer) iSurgeon.surgeon$dispatch("-320116353", new Object[]{this})).intValue() : this.e.hashCode() + android.taobao.windvane.embed.a.b(android.taobao.windvane.embed.a.b(d1.a(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "169125989")) {
                return (String) iSurgeon.surgeon$dispatch("169125989", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder("SizeChartItem(title=");
            sb.append(this.a);
            sb.append(", subtitle=");
            sb.append(this.b);
            sb.append(", columns=");
            sb.append(this.c);
            sb.append(", rows=");
            sb.append(this.d);
            sb.append(", fullChartUrl=");
            return z0.b(sb, this.e, ')');
        }
    }

    public static final class i extends c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final String a;

        @NotNull
        public final String b;

        @NotNull
        public final String c;

        public i(@NotNull String str, @NotNull String str2, @NotNull String str3) {
            kotlin.jvm.internal.i.f(str, DialogData.ActionBtn.ACTION_URL);
            kotlin.jvm.internal.i.f(str2, "propertyValueId");
            kotlin.jvm.internal.i.f(str3, "propertyValueName");
            this.a = str;
            this.b = str2;
            this.c = str3;
        }

        @NotNull
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1848566271") ? (String) iSurgeon.surgeon$dispatch("-1848566271", new Object[]{this}) : this.b;
        }

        @NotNull
        public final String b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1715157169") ? (String) iSurgeon.surgeon$dispatch("1715157169", new Object[]{this}) : this.c;
        }

        @NotNull
        public final String c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "623987481") ? (String) iSurgeon.surgeon$dispatch("623987481", new Object[]{this}) : this.a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1064915263")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1064915263", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof i)) {
                return false;
            }
            i iVar = (i) obj;
            return kotlin.jvm.internal.i.a(this.a, iVar.a) && kotlin.jvm.internal.i.a(this.b, iVar.b) && kotlin.jvm.internal.i.a(this.c, iVar.c);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1403143288") ? ((Integer) iSurgeon.surgeon$dispatch("1403143288", new Object[]{this})).intValue() : this.c.hashCode() + d1.a(this.a.hashCode() * 31, 31, this.b);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1835925876")) {
                return (String) iSurgeon.surgeon$dispatch("-1835925876", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder("SkuImageItem(url=");
            sb.append(this.a);
            sb.append(", propertyValueId=");
            sb.append(this.b);
            sb.append(", propertyValueName=");
            return z0.b(sb, this.c, ')');
        }
    }

    public static final class j extends c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final String a;

        @NotNull
        public final String b;

        public j(@NotNull String str, @NotNull String str2) {
            kotlin.jvm.internal.i.f(str2, "videoUrl");
            this.a = str;
            this.b = str2;
        }

        @NotNull
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-582646355") ? (String) iSurgeon.surgeon$dispatch("-582646355", new Object[]{this}) : this.a;
        }

        @NotNull
        public final String b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1335240809") ? (String) iSurgeon.surgeon$dispatch("1335240809", new Object[]{this}) : this.b;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "779869930")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("779869930", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof j)) {
                return false;
            }
            j jVar = (j) obj;
            return kotlin.jvm.internal.i.a(this.a, jVar.a) && kotlin.jvm.internal.i.a(this.b, jVar.b);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1608967841") ? ((Integer) iSurgeon.surgeon$dispatch("1608967841", new Object[]{this})).intValue() : this.b.hashCode() + (this.a.hashCode() * 31);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-482159741")) {
                return (String) iSurgeon.surgeon$dispatch("-482159741", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder("VideoItem(coverUrl=");
            sb.append(this.a);
            sb.append(", videoUrl=");
            return z0.b(sb, this.b, ')');
        }
    }

    public static final class g extends c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final List<e> a;

        @NotNull
        public final List<d> b;

        @NotNull
        public final List<C0002c> c;

        @NotNull
        public final List<b> d;

        @Nullable
        public final a e;

        public static final class a {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @NotNull
            public final String a;

            @NotNull
            public final String b;

            public a(@NotNull String str, @NotNull String str2) {
                this.a = str;
                this.b = str2;
            }

            @NotNull
            public final String a() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-823854827") ? (String) iSurgeon.surgeon$dispatch("-823854827", new Object[]{this}) : this.a;
            }

            public final boolean equals(@Nullable Object obj) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-215014273")) {
                    return ((Boolean) iSurgeon.surgeon$dispatch("-215014273", new Object[]{this, obj})).booleanValue();
                }
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof a)) {
                    return false;
                }
                a aVar = (a) obj;
                return kotlin.jvm.internal.i.a(this.a, aVar.a) && kotlin.jvm.internal.i.a(this.b, aVar.b);
            }

            public final int hashCode() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "1136260662") ? ((Integer) iSurgeon.surgeon$dispatch("1136260662", new Object[]{this})).intValue() : this.b.hashCode() + (this.a.hashCode() * 31);
            }

            @NotNull
            public final String toString() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1258798962")) {
                    return (String) iSurgeon.surgeon$dispatch("-1258798962", new Object[]{this});
                }
                StringBuilder sb = new StringBuilder("ActionEntry(name=");
                sb.append(this.a);
                sb.append(", target=");
                return z0.b(sb, this.b, ')');
            }
        }

        public static final class b {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @NotNull
            public final String a;

            @NotNull
            public final String b;

            @NotNull
            public final String c;

            @NotNull
            public final String d;

            @NotNull
            public final String e;

            @NotNull
            public final String f;

            @NotNull
            public final String g;

            @NotNull
            public final String h;

            @NotNull
            public final String i;

            @NotNull
            public final String j;

            public b(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, @NotNull String str7, @NotNull String str8, @NotNull String str9, @NotNull String str10) {
                this.a = str;
                this.b = str2;
                this.c = str3;
                this.d = str4;
                this.e = str5;
                this.f = str6;
                this.g = str7;
                this.h = str8;
                this.i = str9;
                this.j = str10;
            }

            @NotNull
            public final String a() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-1450479466") ? (String) iSurgeon.surgeon$dispatch("-1450479466", new Object[]{this}) : this.e;
            }

            @NotNull
            public final String b() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "2041058204") ? (String) iSurgeon.surgeon$dispatch("2041058204", new Object[]{this}) : this.b;
            }

            @NotNull
            public final String c() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-1535300453") ? (String) iSurgeon.surgeon$dispatch("-1535300453", new Object[]{this}) : this.f;
            }

            public final boolean equals(@Nullable Object obj) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1406442093")) {
                    return ((Boolean) iSurgeon.surgeon$dispatch("1406442093", new Object[]{this, obj})).booleanValue();
                }
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof b)) {
                    return false;
                }
                b bVar = (b) obj;
                return kotlin.jvm.internal.i.a(this.a, bVar.a) && kotlin.jvm.internal.i.a(this.b, bVar.b) && kotlin.jvm.internal.i.a(this.c, bVar.c) && kotlin.jvm.internal.i.a(this.d, bVar.d) && kotlin.jvm.internal.i.a(this.e, bVar.e) && kotlin.jvm.internal.i.a(this.f, bVar.f) && kotlin.jvm.internal.i.a(this.g, bVar.g) && kotlin.jvm.internal.i.a(this.h, bVar.h) && kotlin.jvm.internal.i.a(this.i, bVar.i) && kotlin.jvm.internal.i.a(this.j, bVar.j);
            }

            public final int hashCode() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-1263204316") ? ((Integer) iSurgeon.surgeon$dispatch("-1263204316", new Object[]{this})).intValue() : this.j.hashCode() + d1.a(d1.a(d1.a(d1.a(d1.a(d1.a(d1.a(d1.a(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31, this.f), 31, this.g), 31, this.h), 31, this.i);
            }

            @NotNull
            public final String toString() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1761708128")) {
                    return (String) iSurgeon.surgeon$dispatch("1761708128", new Object[]{this});
                }
                StringBuilder sb = new StringBuilder("EvaEntry(evaluationId=");
                sb.append(this.a);
                sb.append(", buyerName=");
                sb.append(this.b);
                sb.append(", buyerCountry=");
                sb.append(this.c);
                sb.append(", buyerEval=");
                sb.append(this.d);
                sb.append(", buyerFeedback=");
                sb.append(this.e);
                sb.append(", buyerTranslationFeedback=");
                sb.append(this.f);
                sb.append(", evalDate=");
                sb.append(this.g);
                sb.append(", skuInfo=");
                sb.append(this.h);
                sb.append(", upVoteCount=");
                sb.append(this.i);
                sb.append(", downVoteCount=");
                return z0.b(sb, this.j, ')');
            }
        }

        /* JADX INFO: renamed from: a60.c$g$c, reason: collision with other inner class name */
        public static final class C0002c {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @NotNull
            public final String a;

            @NotNull
            public final String b;

            public C0002c(@NotNull String str, @NotNull String str2) {
                this.a = str;
                this.b = str2;
            }

            @NotNull
            public final String a() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-1258716053") ? (String) iSurgeon.surgeon$dispatch("-1258716053", new Object[]{this}) : this.b;
            }

            public final boolean equals(@Nullable Object obj) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1574210961")) {
                    return ((Boolean) iSurgeon.surgeon$dispatch("-1574210961", new Object[]{this, obj})).booleanValue();
                }
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C0002c)) {
                    return false;
                }
                C0002c c0002c = (C0002c) obj;
                return kotlin.jvm.internal.i.a(this.a, c0002c.a) && kotlin.jvm.internal.i.a(this.b, c0002c.b);
            }

            public final int hashCode() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-1552931802") ? ((Integer) iSurgeon.surgeon$dispatch("-1552931802", new Object[]{this})).intValue() : this.b.hashCode() + (this.a.hashCode() * 31);
            }

            @NotNull
            public final String toString() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-444223330")) {
                    return (String) iSurgeon.surgeon$dispatch("-444223330", new Object[]{this});
                }
                StringBuilder sb = new StringBuilder("GalleryEntry(mediaType=");
                sb.append(this.a);
                sb.append(", postUrl=");
                return z0.b(sb, this.b, ')');
            }
        }

        public static final class d {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @NotNull
            public final String a;

            @NotNull
            public final String b;

            @NotNull
            public final String c;

            @NotNull
            public final String d;

            @NotNull
            public final String e;

            @NotNull
            public final String f;

            public d(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6) {
                this.a = str;
                this.b = str2;
                this.c = str3;
                this.d = str4;
                this.e = str5;
                this.f = str6;
            }

            @NotNull
            public final String a() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "1229603378") ? (String) iSurgeon.surgeon$dispatch("1229603378", new Object[]{this}) : this.a;
            }

            @NotNull
            public final String b() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "1400915000") ? (String) iSurgeon.surgeon$dispatch("1400915000", new Object[]{this}) : this.b;
            }

            @NotNull
            public final String c() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "1228806079") ? (String) iSurgeon.surgeon$dispatch("1228806079", new Object[]{this}) : this.c;
            }

            @NotNull
            public final String d() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-386231209") ? (String) iSurgeon.surgeon$dispatch("-386231209", new Object[]{this}) : this.f;
            }

            public final boolean equals(@Nullable Object obj) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1660692334")) {
                    return ((Boolean) iSurgeon.surgeon$dispatch("-1660692334", new Object[]{this, obj})).booleanValue();
                }
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof d)) {
                    return false;
                }
                d dVar = (d) obj;
                return kotlin.jvm.internal.i.a(this.a, dVar.a) && kotlin.jvm.internal.i.a(this.b, dVar.b) && kotlin.jvm.internal.i.a(this.c, dVar.c) && kotlin.jvm.internal.i.a(this.d, dVar.d) && kotlin.jvm.internal.i.a(this.e, dVar.e) && kotlin.jvm.internal.i.a(this.f, dVar.f);
            }

            public final int hashCode() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-291033015") ? ((Integer) iSurgeon.surgeon$dispatch("-291033015", new Object[]{this})).intValue() : this.f.hashCode() + d1.a(d1.a(d1.a(d1.a(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e);
            }

            @NotNull
            public final String toString() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1169821403")) {
                    return (String) iSurgeon.surgeon$dispatch("1169821403", new Object[]{this});
                }
                StringBuilder sb = new StringBuilder("ImpressionEntry(content=");
                sb.append(this.a);
                sb.append(", id=");
                sb.append(this.b);
                sb.append(", num=");
                sb.append(this.c);
                sb.append(", emotion=");
                sb.append(this.d);
                sb.append(", highlight=");
                sb.append(this.e);
                sb.append(", type=");
                return z0.b(sb, this.f, ')');
            }
        }

        public static final class e {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @NotNull
            public final String a;

            @NotNull
            public final String b;

            @NotNull
            public final String c;

            public e(@NotNull String str, @NotNull String str2, @NotNull String str3) {
                this.a = str;
                this.b = str2;
                this.c = str3;
            }

            @NotNull
            public final String a() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "2010152787") ? (String) iSurgeon.surgeon$dispatch("2010152787", new Object[]{this}) : this.b;
            }

            @NotNull
            public final String b() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-1747947184") ? (String) iSurgeon.surgeon$dispatch("-1747947184", new Object[]{this}) : this.a;
            }

            public final boolean equals(@Nullable Object obj) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1986769196")) {
                    return ((Boolean) iSurgeon.surgeon$dispatch("1986769196", new Object[]{this, obj})).booleanValue();
                }
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof e)) {
                    return false;
                }
                e eVar = (e) obj;
                return kotlin.jvm.internal.i.a(this.a, eVar.a) && kotlin.jvm.internal.i.a(this.b, eVar.b) && kotlin.jvm.internal.i.a(this.c, eVar.c);
            }

            public final int hashCode() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "1945599203") ? ((Integer) iSurgeon.surgeon$dispatch("1945599203", new Object[]{this})).intValue() : this.c.hashCode() + d1.a(this.a.hashCode() * 31, 31, this.b);
            }

            @NotNull
            public final String toString() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1722988159")) {
                    return (String) iSurgeon.surgeon$dispatch("-1722988159", new Object[]{this});
                }
                StringBuilder sb = new StringBuilder("StatisticsEntry(value=");
                sb.append(this.a);
                sb.append(", label=");
                sb.append(this.b);
                sb.append(", type=");
                return z0.b(sb, this.c, ')');
            }
        }

        public g(@NotNull List<e> list, @NotNull List<d> list2, @NotNull List<C0002c> list3, @NotNull List<b> list4, @Nullable a aVar) {
            kotlin.jvm.internal.i.f(list, "statistics");
            kotlin.jvm.internal.i.f(list2, "impressions");
            kotlin.jvm.internal.i.f(list3, "galleryList");
            kotlin.jvm.internal.i.f(list4, "evaList");
            this.a = list;
            this.b = list2;
            this.c = list3;
            this.d = list4;
            this.e = aVar;
        }

        @Nullable
        public final a a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1406430123") ? (a) iSurgeon.surgeon$dispatch("-1406430123", new Object[]{this}) : this.e;
        }

        @NotNull
        public final List<b> b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-214184247") ? (List) iSurgeon.surgeon$dispatch("-214184247", new Object[]{this}) : this.d;
        }

        @NotNull
        public final List<C0002c> c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "150004299") ? (List) iSurgeon.surgeon$dispatch("150004299", new Object[]{this}) : this.c;
        }

        @NotNull
        public final List<d> d() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "158958661") ? (List) iSurgeon.surgeon$dispatch("158958661", new Object[]{this}) : this.b;
        }

        @NotNull
        public final List<e> e() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-878697876") ? (List) iSurgeon.surgeon$dispatch("-878697876", new Object[]{this}) : this.a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1507827095")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1507827095", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof g)) {
                return false;
            }
            g gVar = (g) obj;
            return kotlin.jvm.internal.i.a(this.a, gVar.a) && kotlin.jvm.internal.i.a(this.b, gVar.b) && kotlin.jvm.internal.i.a(this.c, gVar.c) && kotlin.jvm.internal.i.a(this.d, gVar.d) && kotlin.jvm.internal.i.a(this.e, gVar.e);
        }

        public final boolean f() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2057547363")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-2057547363", new Object[]{this})).booleanValue();
            }
            return this.c.size() >= 8;
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "15703886")) {
                return ((Integer) iSurgeon.surgeon$dispatch("15703886", new Object[]{this})).intValue();
            }
            int iB = android.taobao.windvane.embed.a.b(android.taobao.windvane.embed.a.b(android.taobao.windvane.embed.a.b(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d);
            a aVar = this.e;
            return iB + (aVar != null ? aVar.hashCode() : 0);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "609675894")) {
                return (String) iSurgeon.surgeon$dispatch("609675894", new Object[]{this});
            }
            return "ReviewSummaryItem(statistics=" + this.a + ", impressions=" + this.b + ", galleryList=" + this.c + ", evaList=" + this.d + ", action=" + this.e + ')';
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public g() {
            EmptyList emptyList = EmptyList.INSTANCE;
            this(emptyList, emptyList, emptyList, emptyList, null);
        }
    }
}
