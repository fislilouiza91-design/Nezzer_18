package hx;

import androidx.credentials.d1;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.List;
import kotlin.collections.EmptyList;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final String a;

    @NotNull
    public final String b;

    @NotNull
    public final String c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final boolean g;

    @NotNull
    public final String h;
    public final int i;

    @NotNull
    public final String j;

    @NotNull
    public final String k;

    @Nullable
    public final JSONObject l;

    @NotNull
    public final List<g> m;

    public f() {
        this(0);
    }

    public final boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1190824391") ? ((Boolean) iSurgeon.surgeon$dispatch("1190824391", new Object[]{this})).booleanValue() : this.f;
    }

    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1228171304") ? (String) iSurgeon.surgeon$dispatch("1228171304", new Object[]{this}) : this.j;
    }

    public final boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "579280984") ? ((Boolean) iSurgeon.surgeon$dispatch("579280984", new Object[]{this})).booleanValue() : this.d;
    }

    @NotNull
    public final String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-306334028") ? (String) iSurgeon.surgeon$dispatch("-306334028", new Object[]{this}) : this.b;
    }

    @NotNull
    public final List<g> e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-778900380") ? (List) iSurgeon.surgeon$dispatch("-778900380", new Object[]{this}) : this.m;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1649501170")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1649501170", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return kotlin.jvm.internal.i.a(this.a, fVar.a) && kotlin.jvm.internal.i.a(this.b, fVar.b) && kotlin.jvm.internal.i.a(this.c, fVar.c) && this.d == fVar.d && this.e == fVar.e && this.f == fVar.f && this.g == fVar.g && kotlin.jvm.internal.i.a(this.h, fVar.h) && this.i == fVar.i && kotlin.jvm.internal.i.a(this.j, fVar.j) && kotlin.jvm.internal.i.a(this.k, fVar.k) && kotlin.jvm.internal.i.a(this.l, fVar.l) && kotlin.jvm.internal.i.a(this.m, fVar.m);
    }

    @NotNull
    public final String f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1495334857") ? (String) iSurgeon.surgeon$dispatch("-1495334857", new Object[]{this}) : this.c;
    }

    @NotNull
    public final String g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-948962795") ? (String) iSurgeon.surgeon$dispatch("-948962795", new Object[]{this}) : this.a;
    }

    @NotNull
    public final String h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1155576905") ? (String) iSurgeon.surgeon$dispatch("1155576905", new Object[]{this}) : this.k;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r2v10, types: [int] */
    /* JADX WARN: Type inference failed for: r2v12, types: [int] */
    /* JADX WARN: Type inference failed for: r2v6, types: [int] */
    /* JADX WARN: Type inference failed for: r2v8, types: [int] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v4, types: [int] */
    /* JADX WARN: Type inference failed for: r4v6, types: [int] */
    /* JADX WARN: Type inference failed for: r4v8, types: [int] */
    public final int hashCode() {
        ?? r4;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1222667205")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1222667205", new Object[]{this})).intValue();
        }
        int iA = d1.a(d1.a(this.a.hashCode() * 31, 31, this.b), 31, this.c);
        boolean z = this.d;
        if (z) {
            r4 = z;
            r4 = 1;
        }
        r4 = z;
        int i = (iA + r4) * 31;
        boolean z2 = this.e;
        ?? r5 = z2;
        if (z2) {
            r5 = 1;
        }
        int i2 = (i + r5) * 31;
        boolean z3 = this.f;
        ?? r6 = z3;
        if (z3) {
            r6 = 1;
        }
        int i3 = (i2 + r6) * 31;
        boolean z4 = this.g;
        int iA2 = d1.a(d1.a((d1.a((i3 + (z4 ? 1 : z4)) * 31, 31, this.h) + this.i) * 31, 31, this.j), 31, this.k);
        JSONObject jSONObject = this.l;
        return this.m.hashCode() + ((iA2 + (jSONObject != null ? jSONObject.hashCode() : 0)) * 31);
    }

    @Nullable
    public final JSONObject i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "187434416") ? (JSONObject) iSurgeon.surgeon$dispatch("187434416", new Object[]{this}) : this.l;
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1516747487")) {
            return (String) iSurgeon.surgeon$dispatch("1516747487", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("CategoryLv3FloorModel(title=");
        sb.append(this.a);
        sb.append(", id=");
        sb.append(this.b);
        sb.append(", selectedTab=");
        sb.append(this.c);
        sb.append(", hasMore=");
        sb.append(this.d);
        sb.append(", hasViewAll=");
        sb.append(this.e);
        sb.append(", enableFold=");
        sb.append(this.f);
        sb.append(", enableExpand=");
        sb.append(this.g);
        sb.append(", expandContent=");
        sb.append(this.h);
        sb.append(", initialCount=");
        sb.append(this.i);
        sb.append(", expInfo=");
        sb.append(this.j);
        sb.append(", titleImageUrl=");
        sb.append(this.k);
        sb.append(", utLogMap=");
        sb.append(this.l);
        sb.append(", items=");
        return d20.c.a(sb, this.m, ')');
    }

    public f(@NotNull String str, @NotNull String str2, @NotNull String str3, boolean z, boolean z2, boolean z3, boolean z4, @NotNull String str4, int i, @NotNull String str5, @NotNull String str6, @Nullable JSONObject jSONObject, @NotNull List<g> list) {
        kotlin.jvm.internal.i.f(list, "items");
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = z;
        this.e = z2;
        this.f = z3;
        this.g = z4;
        this.h = str4;
        this.i = i;
        this.j = str5;
        this.k = str6;
        this.l = jSONObject;
        this.m = list;
    }

    public f(int i) {
        this(InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, false, false, true, true, InitSecurityBridge.BLANK_STRING, 0, InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, null, EmptyList.INSTANCE);
    }
}
