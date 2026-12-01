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

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f50675a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f50676b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f50677c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final String f50678d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final String f50679e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final String f50680f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public final Map<String, String> f50681g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public final Map<String, String> f50682h;

    public d(@NotNull String paramName, @NotNull String selectedValue, boolean z12, @NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable Map<String, String> map, @Nullable Map<String, String> map2) {
        i.f(paramName, "paramName");
        i.f(selectedValue, "selectedValue");
        this.f50675a = paramName;
        this.f50676b = selectedValue;
        this.f50677c = z12;
        this.f50678d = str;
        this.f50679e = str2;
        this.f50680f = str3;
        this.f50681g = map;
        this.f50682h = map2;
    }

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-117372379") ? (String) iSurgeon.surgeon$dispatch("-117372379", new Object[]{this}) : this.f50678d;
    }

    @Nullable
    public final Map<String, String> b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1514312336") ? (Map) iSurgeon.surgeon$dispatch("-1514312336", new Object[]{this}) : this.f50681g;
    }

    @NotNull
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "822553336") ? (String) iSurgeon.surgeon$dispatch("822553336", new Object[]{this}) : this.f50679e;
    }

    @Nullable
    public final Map<String, String> d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1258231004") ? (Map) iSurgeon.surgeon$dispatch("1258231004", new Object[]{this}) : this.f50682h;
    }

    @NotNull
    public final String e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2066727535") ? (String) iSurgeon.surgeon$dispatch("-2066727535", new Object[]{this}) : this.f50680f;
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
        return i.a(this.f50675a, dVar.f50675a) && i.a(this.f50676b, dVar.f50676b) && this.f50677c == dVar.f50677c && i.a(this.f50678d, dVar.f50678d) && i.a(this.f50679e, dVar.f50679e) && i.a(this.f50680f, dVar.f50680f) && i.a(this.f50681g, dVar.f50681g) && i.a(this.f50682h, dVar.f50682h);
    }

    @NotNull
    public final String f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "823892951") ? (String) iSurgeon.surgeon$dispatch("823892951", new Object[]{this}) : this.f50675a;
    }

    @NotNull
    public final String g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-660286027") ? (String) iSurgeon.surgeon$dispatch("-660286027", new Object[]{this}) : this.f50676b;
    }

    public final boolean h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1151620792") ? ((Boolean) iSurgeon.surgeon$dispatch("-1151620792", new Object[]{this})).booleanValue() : this.f50677c;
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
        int iA = d1.a(this.f50675a.hashCode() * 31, 31, this.f50676b);
        boolean z12 = this.f50677c;
        int iA2 = d1.a(d1.a(d1.a((iA + (z12 ? 1 : z12)) * 31, 31, this.f50678d), 31, this.f50679e), 31, this.f50680f);
        Map<String, String> map = this.f50681g;
        int iHashCode = (iA2 + (map == null ? 0 : map.hashCode())) * 31;
        Map<String, String> map2 = this.f50682h;
        return iHashCode + (map2 != null ? map2.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-523616191")) {
            return (String) iSurgeon.surgeon$dispatch("-523616191", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("RapidFilterParam(paramName=");
        sb2.append(this.f50675a);
        sb2.append(", selectedValue=");
        sb2.append(this.f50676b);
        sb2.append(", isDeselect=");
        sb2.append(this.f50677c);
        sb2.append(", groupModName=");
        sb2.append(this.f50678d);
        sb2.append(", groupType=");
        sb2.append(this.f50679e);
        sb2.append(", itemTermId=");
        sb2.append(this.f50680f);
        sb2.append(", groupSearchUrlParams=");
        sb2.append(this.f50681g);
        sb2.append(", itemSearchUrlParams=");
        return m.b(sb2, this.f50682h, ')');
    }
}
