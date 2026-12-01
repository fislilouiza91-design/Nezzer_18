package d00;

import android.taobao.windvane.extra.uc.m;
import androidx.credentials.d1;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.List;
import java.util.Map;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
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

    @NotNull
    public final List<b> g;

    @NotNull
    public final c h;

    @NotNull
    public final String i;

    @Nullable
    public final JSONObject j;

    @Nullable
    public final Map<String, String> k;

    public a() {
        this(InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, false, false, false, EmptyList.INSTANCE, new c(0), InitSecurityBridge.BLANK_STRING, null, null);
    }

    public final boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2018061700") ? ((Boolean) iSurgeon.surgeon$dispatch("-2018061700", new Object[]{this})).booleanValue() : this.f;
    }

    @NotNull
    public final List<b> b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "138021556") ? (List) iSurgeon.surgeon$dispatch("138021556", new Object[]{this}) : this.g;
    }

    @NotNull
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "879344069") ? (String) iSurgeon.surgeon$dispatch("879344069", new Object[]{this}) : this.c;
    }

    public final boolean d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-341494000") ? ((Boolean) iSurgeon.surgeon$dispatch("-341494000", new Object[]{this})).booleanValue() : this.d;
    }

    @Nullable
    public final JSONObject e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1441527137") ? (JSONObject) iSurgeon.surgeon$dispatch("1441527137", new Object[]{this}) : this.j;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1005275070")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1005275070", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return i.a(this.a, aVar.a) && i.a(this.b, aVar.b) && i.a(this.c, aVar.c) && this.d == aVar.d && this.e == aVar.e && this.f == aVar.f && i.a(this.g, aVar.g) && i.a(this.h, aVar.h) && i.a(this.i, aVar.i) && i.a(this.j, aVar.j) && i.a(this.k, aVar.k);
    }

    public final boolean f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-23911805") ? ((Boolean) iSurgeon.surgeon$dispatch("-23911805", new Object[]{this})).booleanValue() : this.e;
    }

    @Nullable
    public final Map<String, String> g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1050113285") ? (Map) iSurgeon.surgeon$dispatch("-1050113285", new Object[]{this}) : this.k;
    }

    @NotNull
    public final String h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-255277979") ? (String) iSurgeon.surgeon$dispatch("-255277979", new Object[]{this}) : this.b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r2v10, types: [int] */
    /* JADX WARN: Type inference failed for: r2v6, types: [int] */
    /* JADX WARN: Type inference failed for: r2v8, types: [int] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v4, types: [int] */
    /* JADX WARN: Type inference failed for: r4v6, types: [int] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    public final int hashCode() {
        ?? r4;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "969570165")) {
            return ((Integer) iSurgeon.surgeon$dispatch("969570165", new Object[]{this})).intValue();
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
        int iA2 = d1.a((this.h.hashCode() + android.taobao.windvane.embed.a.b((i2 + (z3 ? 1 : z3)) * 31, 31, this.g)) * 31, 31, this.i);
        JSONObject jSONObject = this.j;
        int iHashCode = (iA2 + (jSONObject == null ? 0 : jSONObject.hashCode())) * 31;
        Map<String, String> map = this.k;
        return iHashCode + (map != null ? map.hashCode() : 0);
    }

    @NotNull
    public final c i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "214363115") ? (c) iSurgeon.surgeon$dispatch("214363115", new Object[]{this}) : this.h;
    }

    @NotNull
    public final String j() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2015231101") ? (String) iSurgeon.surgeon$dispatch("-2015231101", new Object[]{this}) : this.a;
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2084534993")) {
            return (String) iSurgeon.surgeon$dispatch("-2084534993", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("FilterDTO(type=");
        sb.append(this.a);
        sb.append(", title=");
        sb.append(this.b);
        sb.append(", paramName=");
        sb.append(this.c);
        sb.append(", rapidTiling=");
        sb.append(this.d);
        sb.append(", refineTiling=");
        sb.append(this.e);
        sb.append(", existSelectedValue=");
        sb.append(this.f);
        sb.append(", items=");
        sb.append(this.g);
        sb.append(", trace=");
        sb.append(this.h);
        sb.append(", tItemType=");
        sb.append(this.i);
        sb.append(", rawData=");
        sb.append(this.j);
        sb.append(", searchUrlParams=");
        return m.b(sb, this.k, ')');
    }

    public a(@NotNull String str, @NotNull String str2, @NotNull String str3, boolean z, boolean z2, boolean z3, @NotNull List<b> list, @NotNull c cVar, @NotNull String str4, @Nullable JSONObject jSONObject, @Nullable Map<String, String> map) {
        i.f(list, "items");
        i.f(cVar, "trace");
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = z;
        this.e = z2;
        this.f = z3;
        this.g = list;
        this.h = cVar;
        this.i = str4;
        this.j = jSONObject;
        this.k = map;
    }
}
