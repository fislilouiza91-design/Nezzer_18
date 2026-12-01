package d00;

import android.taobao.windvane.extra.uc.m;
import androidx.credentials.d1;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final String a;

    @NotNull
    public final String b;
    public final boolean c;

    @NotNull
    public final String d;

    @NotNull
    public final String e;

    @NotNull
    public final String f;

    @Nullable
    public final Map<String, String> g;

    @Nullable
    public final Map<String, String> h;

    public d(@NotNull String str, @NotNull String str2, boolean z, @NotNull String str3, @NotNull String str4, @NotNull String str5, @Nullable Map<String, String> map, @Nullable Map<String, String> map2) {
        i.f(str, "paramName");
        i.f(str2, "selectedValue");
        this.a = str;
        this.b = str2;
        this.c = z;
        this.d = str3;
        this.e = str4;
        this.f = str5;
        this.g = map;
        this.h = map2;
    }

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-117372379") ? (String) iSurgeon.surgeon$dispatch("-117372379", new Object[]{this}) : this.d;
    }

    @Nullable
    public final Map<String, String> b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1514312336") ? (Map) iSurgeon.surgeon$dispatch("-1514312336", new Object[]{this}) : this.g;
    }

    @NotNull
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "822553336") ? (String) iSurgeon.surgeon$dispatch("822553336", new Object[]{this}) : this.e;
    }

    @Nullable
    public final Map<String, String> d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1258231004") ? (Map) iSurgeon.surgeon$dispatch("1258231004", new Object[]{this}) : this.h;
    }

    @NotNull
    public final String e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2066727535") ? (String) iSurgeon.surgeon$dispatch("-2066727535", new Object[]{this}) : this.f;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-468393364")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-468393364", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return i.a(this.a, dVar.a) && i.a(this.b, dVar.b) && this.c == dVar.c && i.a(this.d, dVar.d) && i.a(this.e, dVar.e) && i.a(this.f, dVar.f) && i.a(this.g, dVar.g) && i.a(this.h, dVar.h);
    }

    @NotNull
    public final String f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "823892951") ? (String) iSurgeon.surgeon$dispatch("823892951", new Object[]{this}) : this.a;
    }

    @NotNull
    public final String g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-660286027") ? (String) iSurgeon.surgeon$dispatch("-660286027", new Object[]{this}) : this.b;
    }

    public final boolean h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1151620792") ? ((Boolean) iSurgeon.surgeon$dispatch("-1151620792", new Object[]{this})).booleanValue() : this.c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r2v5, types: [int] */
    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "178990627")) {
            return ((Integer) iSurgeon.surgeon$dispatch("178990627", new Object[]{this})).intValue();
        }
        int iA = d1.a(this.a.hashCode() * 31, 31, this.b);
        boolean z = this.c;
        int iA2 = d1.a(d1.a(d1.a((iA + (z ? 1 : z)) * 31, 31, this.d), 31, this.e), 31, this.f);
        Map<String, String> map = this.g;
        int iHashCode = (iA2 + (map == null ? 0 : map.hashCode())) * 31;
        Map<String, String> map2 = this.h;
        return iHashCode + (map2 != null ? map2.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-523616191")) {
            return (String) iSurgeon.surgeon$dispatch("-523616191", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("RapidFilterParam(paramName=");
        sb.append(this.a);
        sb.append(", selectedValue=");
        sb.append(this.b);
        sb.append(", isDeselect=");
        sb.append(this.c);
        sb.append(", groupModName=");
        sb.append(this.d);
        sb.append(", groupType=");
        sb.append(this.e);
        sb.append(", itemTermId=");
        sb.append(this.f);
        sb.append(", groupSearchUrlParams=");
        sb.append(this.g);
        sb.append(", itemSearchUrlParams=");
        return m.b(sb, this.h, ')');
    }
}
