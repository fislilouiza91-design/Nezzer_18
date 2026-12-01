package x70;

import aa0.z0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class j {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final ArrayList a;

    @Nullable
    public final String b;
    public final boolean c;

    @Nullable
    public final String d;

    @Nullable
    public final String e;

    @Nullable
    public final String f;

    @Nullable
    public final String g;
    public final boolean h;

    @Nullable
    public final String i;
    public final boolean j;

    @Nullable
    public final String k;

    public j(@Nullable ArrayList arrayList, @Nullable String str, boolean z, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, boolean z2, @Nullable String str6, boolean z3, @Nullable String str7) {
        this.a = arrayList;
        this.b = str;
        this.c = z;
        this.d = str2;
        this.e = str3;
        this.f = str4;
        this.g = str5;
        this.h = z2;
        this.i = str6;
        this.j = z3;
        this.k = str7;
    }

    @Nullable
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1090227080") ? (String) iSurgeon.surgeon$dispatch("-1090227080", new Object[]{this}) : this.e;
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "224399405") ? ((Boolean) iSurgeon.surgeon$dispatch("224399405", new Object[]{this})).booleanValue() : this.j;
    }

    @Nullable
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1400878874") ? (String) iSurgeon.surgeon$dispatch("-1400878874", new Object[]{this}) : this.k;
    }

    public final boolean d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-4723180") ? ((Boolean) iSurgeon.surgeon$dispatch("-4723180", new Object[]{this})).booleanValue() : this.h;
    }

    @Nullable
    public final String e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "702413123") ? (String) iSurgeon.surgeon$dispatch("702413123", new Object[]{this}) : this.i;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1981400668")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1981400668", new Object[]{this, obj})).booleanValue();
        }
        if (this != obj) {
            if (obj instanceof j) {
                j jVar = (j) obj;
                if (kotlin.jvm.internal.i.a(this.a, jVar.a) && kotlin.jvm.internal.i.a(this.b, jVar.b) && this.c == jVar.c && kotlin.jvm.internal.i.a(this.d, jVar.d) && kotlin.jvm.internal.i.a(this.e, jVar.e) && kotlin.jvm.internal.i.a(this.f, jVar.f) && kotlin.jvm.internal.i.a(this.g, jVar.g) && this.h == jVar.h && kotlin.jvm.internal.i.a(this.i, jVar.i) && this.j == jVar.j && kotlin.jvm.internal.i.a(this.k, jVar.k)) {
                }
            }
            return false;
        }
        return true;
    }

    @Nullable
    public final String f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-994862079") ? (String) iSurgeon.surgeon$dispatch("-994862079", new Object[]{this}) : this.g;
    }

    @Nullable
    public final String g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1618081194") ? (String) iSurgeon.surgeon$dispatch("1618081194", new Object[]{this}) : this.d;
    }

    @Nullable
    public final String h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2126364463") ? (String) iSurgeon.surgeon$dispatch("-2126364463", new Object[]{this}) : this.b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r3v19, types: [int] */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v30 */
    /* JADX WARN: Type inference failed for: r3v32 */
    /* JADX WARN: Type inference failed for: r3v33 */
    /* JADX WARN: Type inference failed for: r3v5, types: [int] */
    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-339610277")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-339610277", new Object[]{this})).intValue();
        }
        ArrayList arrayList = this.a;
        int iHashCode = (arrayList == null ? 0 : arrayList.hashCode()) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        boolean z = this.c;
        ?? r3 = z;
        if (z) {
            r3 = 1;
        }
        int i = (iHashCode2 + r3) * 31;
        String str2 = this.d;
        int iHashCode3 = (i + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.e;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.g;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        boolean z2 = this.h;
        ?? r4 = z2;
        if (z2) {
            r4 = 1;
        }
        int i2 = (iHashCode6 + r4) * 31;
        String str6 = this.i;
        int iHashCode7 = (i2 + (str6 == null ? 0 : str6.hashCode())) * 31;
        boolean z3 = this.j;
        int i3 = (iHashCode7 + (z3 ? 1 : z3)) * 31;
        String str7 = this.k;
        return i3 + (str7 != null ? str7.hashCode() : 0);
    }

    @Nullable
    public final List<n> i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1889009695") ? (List) iSurgeon.surgeon$dispatch("1889009695", new Object[]{this}) : this.a;
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-182202359")) {
            return (String) iSurgeon.surgeon$dispatch("-182202359", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("OrderSearchInfo(timeOptions=");
        sb.append(this.a);
        sb.append(", timeOption=");
        sb.append(this.b);
        sb.append(", timeOptionHighlight=");
        sb.append(this.c);
        sb.append(", statusTab=");
        sb.append(this.d);
        sb.append(", deletedTabCode=");
        sb.append(this.e);
        sb.append(", disableTimeOptionMessage=");
        sb.append(this.f);
        sb.append(", searchWord=");
        sb.append(this.g);
        sb.append(", hideSearchBar=");
        sb.append(this.h);
        sb.append(", inputReminder=");
        sb.append(this.i);
        sb.append(", disableSearch=");
        sb.append(this.j);
        sb.append(", disableSearchMessage=");
        return z0.b(sb, this.k, ')');
    }
}
