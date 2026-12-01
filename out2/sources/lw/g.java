package lw;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.List;
import kotlin.collections.EmptyList;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final String a;

    @Nullable
    public final String b;

    @NotNull
    public final List<h> c;

    @Nullable
    public final String d;

    @Nullable
    public final String e;

    @Nullable
    public final String f;

    @Nullable
    public final String g;

    @Nullable
    public final String h;

    @Nullable
    public final String i;
    public final boolean j;
    public final boolean k;

    public g() {
        this(0);
    }

    @Nullable
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1076579371") ? (String) iSurgeon.surgeon$dispatch("-1076579371", new Object[]{this}) : this.f;
    }

    @Nullable
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1278939474") ? (String) iSurgeon.surgeon$dispatch("1278939474", new Object[]{this}) : this.i;
    }

    @Nullable
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "5434513") ? (String) iSurgeon.surgeon$dispatch("5434513", new Object[]{this}) : this.h;
    }

    public final boolean d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2047075176") ? ((Boolean) iSurgeon.surgeon$dispatch("-2047075176", new Object[]{this})).booleanValue() : this.j;
    }

    @NotNull
    public final List<h> e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1525271580") ? (List) iSurgeon.surgeon$dispatch("-1525271580", new Object[]{this}) : this.c;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "982795406")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("982795406", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return kotlin.jvm.internal.i.a(this.a, gVar.a) && kotlin.jvm.internal.i.a(this.b, gVar.b) && kotlin.jvm.internal.i.a(this.c, gVar.c) && kotlin.jvm.internal.i.a(this.d, gVar.d) && kotlin.jvm.internal.i.a(this.e, gVar.e) && kotlin.jvm.internal.i.a(this.f, gVar.f) && kotlin.jvm.internal.i.a(this.g, gVar.g) && kotlin.jvm.internal.i.a(this.h, gVar.h) && kotlin.jvm.internal.i.a(this.i, gVar.i) && this.j == gVar.j && this.k == gVar.k;
    }

    @Nullable
    public final String f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "779938262") ? (String) iSurgeon.surgeon$dispatch("779938262", new Object[]{this}) : this.b;
    }

    @Nullable
    public final String g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "666146906") ? (String) iSurgeon.surgeon$dispatch("666146906", new Object[]{this}) : this.e;
    }

    public final boolean h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "627857549") ? ((Boolean) iSurgeon.surgeon$dispatch("627857549", new Object[]{this})).booleanValue() : this.k;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r2v20, types: [int] */
    /* JADX WARN: Type inference failed for: r2v22, types: [int] */
    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1663505477")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1663505477", new Object[]{this})).intValue();
        }
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iB = android.taobao.windvane.embed.a.b((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.c);
        String str3 = this.d;
        int iHashCode2 = (iB + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.e;
        int iHashCode3 = (iHashCode2 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f;
        int iHashCode4 = (iHashCode3 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.g;
        int iHashCode5 = (iHashCode4 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.h;
        int iHashCode6 = (iHashCode5 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.i;
        int iHashCode7 = (iHashCode6 + (str8 != null ? str8.hashCode() : 0)) * 31;
        boolean z = this.j;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int i = (iHashCode7 + r0) * 31;
        boolean z2 = this.k;
        return i + (z2 ? 1 : z2);
    }

    @Nullable
    public final String i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1581071390") ? (String) iSurgeon.surgeon$dispatch("-1581071390", new Object[]{this}) : this.g;
    }

    @Nullable
    public final String j() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1107817292") ? (String) iSurgeon.surgeon$dispatch("1107817292", new Object[]{this}) : this.d;
    }

    @Nullable
    public final String k() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "558685692") ? (String) iSurgeon.surgeon$dispatch("558685692", new Object[]{this}) : this.a;
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1513562719")) {
            return (String) iSurgeon.surgeon$dispatch("1513562719", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("TopBarFloorData(titleImage=");
        sb.append(this.a);
        sb.append(", lightTitleImage=");
        sb.append(this.b);
        sb.append(", items=");
        sb.append(this.c);
        sb.append(", spmc=");
        sb.append(this.d);
        sb.append(", lottieUrlStr=");
        sb.append(this.e);
        sb.append(", appendCoinString=");
        sb.append(this.f);
        sb.append(", pillBgColor=");
        sb.append(this.g);
        sb.append(", fontColor=");
        sb.append(this.h);
        sb.append(", arrowImgUrl=");
        sb.append(this.i);
        sb.append(", hideCoin=");
        sb.append(this.j);
        sb.append(", needShowPigRedPoint=");
        return androidx.recyclerview.widget.c.c(sb, this.k, ')');
    }

    public g(@Nullable String str, @Nullable String str2, @NotNull List<h> list, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, boolean z, boolean z2) {
        kotlin.jvm.internal.i.f(list, "items");
        this.a = str;
        this.b = str2;
        this.c = list;
        this.d = str3;
        this.e = str4;
        this.f = str5;
        this.g = str6;
        this.h = str7;
        this.i = str8;
        this.j = z;
        this.k = z2;
    }

    public g(int i) {
        this(null, null, EmptyList.INSTANCE, null, null, null, null, null, null, false, true);
    }
}
