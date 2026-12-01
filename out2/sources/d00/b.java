package d00;

import android.taobao.windvane.extra.uc.m;
import androidx.credentials.d1;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.srp.module.appbar.filter.types.RapidFilterDisplayType;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.Map;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final RapidFilterDisplayType a;

    @NotNull
    public final String b;

    @NotNull
    public final String c;
    public final boolean d;

    @NotNull
    public final String e;

    @NotNull
    public final String f;

    @NotNull
    public final String g;

    @NotNull
    public final String h;

    @NotNull
    public final c i;

    @Nullable
    public final Map<String, String> j;

    public b(@NotNull RapidFilterDisplayType rapidFilterDisplayType, @NotNull String str, @NotNull String str2, boolean z, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, @NotNull c cVar, @Nullable Map<String, String> map) {
        i.f(rapidFilterDisplayType, "displayType");
        i.f(cVar, "trace");
        this.a = rapidFilterDisplayType;
        this.b = str;
        this.c = str2;
        this.d = z;
        this.e = str3;
        this.f = str4;
        this.g = str5;
        this.h = str6;
        this.i = cVar;
        this.j = map;
    }

    @NotNull
    public final RapidFilterDisplayType a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-695882318") ? (RapidFilterDisplayType) iSurgeon.surgeon$dispatch("-695882318", new Object[]{this}) : this.a;
    }

    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "777273180") ? (String) iSurgeon.surgeon$dispatch("777273180", new Object[]{this}) : this.g;
    }

    @NotNull
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-755438576") ? (String) iSurgeon.surgeon$dispatch("-755438576", new Object[]{this}) : this.e;
    }

    @NotNull
    public final String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2012904885") ? (String) iSurgeon.surgeon$dispatch("-2012904885", new Object[]{this}) : this.f;
    }

    @NotNull
    public final String e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1653766809") ? (String) iSurgeon.surgeon$dispatch("-1653766809", new Object[]{this}) : this.h;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1381495055")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1381495055", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.a == bVar.a && i.a(this.b, bVar.b) && i.a(this.c, bVar.c) && this.d == bVar.d && i.a(this.e, bVar.e) && i.a(this.f, bVar.f) && i.a(this.g, bVar.g) && i.a(this.h, bVar.h) && i.a(this.i, bVar.i) && i.a(this.j, bVar.j);
    }

    @Nullable
    public final Map<String, String> f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1930456878") ? (Map) iSurgeon.surgeon$dispatch("1930456878", new Object[]{this}) : this.j;
    }

    public final boolean g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-358332243") ? ((Boolean) iSurgeon.surgeon$dispatch("-358332243", new Object[]{this})).booleanValue() : this.d;
    }

    @NotNull
    public final String h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1375015216") ? (String) iSurgeon.surgeon$dispatch("-1375015216", new Object[]{this}) : this.c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r2v6, types: [int] */
    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "678036648")) {
            return ((Integer) iSurgeon.surgeon$dispatch("678036648", new Object[]{this})).intValue();
        }
        int iA = d1.a(d1.a(this.a.hashCode() * 31, 31, this.b), 31, this.c);
        boolean z = this.d;
        int iHashCode = (this.i.hashCode() + d1.a(d1.a(d1.a(d1.a((iA + (z ? 1 : z)) * 31, 31, this.e), 31, this.f), 31, this.g), 31, this.h)) * 31;
        Map<String, String> map = this.j;
        return iHashCode + (map != null ? map.hashCode() : 0);
    }

    @NotNull
    public final String i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "518195497") ? (String) iSurgeon.surgeon$dispatch("518195497", new Object[]{this}) : this.b;
    }

    @NotNull
    public final c j() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2070104280") ? (c) iSurgeon.surgeon$dispatch("2070104280", new Object[]{this}) : this.i;
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1235002460")) {
            return (String) iSurgeon.surgeon$dispatch("1235002460", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("FilterItemDTO(displayType=");
        sb.append(this.a);
        sb.append(", text=");
        sb.append(this.b);
        sb.append(", selectedValue=");
        sb.append(this.c);
        sb.append(", selected=");
        sb.append(this.d);
        sb.append(", imageUrl=");
        sb.append(this.e);
        sb.append(", imageUrlSelected=");
        sb.append(this.f);
        sb.append(", imageHeight=");
        sb.append(this.g);
        sb.append(", imageWidth=");
        sb.append(this.h);
        sb.append(", trace=");
        sb.append(this.i);
        sb.append(", searchUrlParams=");
        return m.b(sb, this.j, ')');
    }

    public b() {
        this(RapidFilterDisplayType.TEXT, InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, false, InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, new c(0), null);
    }
}
