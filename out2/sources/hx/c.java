package hx;

import androidx.credentials.d1;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.EmptyList;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final String a;

    @Nullable
    public final JSONObject b;

    @Nullable
    public final JSONObject c;

    @Nullable
    public final JSONObject d;

    @NotNull
    public final String e;

    @NotNull
    public final String f;

    @NotNull
    public final List<d> g;
    public final boolean h;

    public c() {
        this(CommonSearchBar.STROKE_ALPHA_OPAQUE);
    }

    public static c a(c cVar, ArrayList arrayList) {
        String str = cVar.a;
        JSONObject jSONObject = cVar.b;
        JSONObject jSONObject2 = cVar.c;
        JSONObject jSONObject3 = cVar.d;
        String str2 = cVar.e;
        String str3 = cVar.f;
        boolean z = cVar.h;
        cVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1704681855")) {
            return (c) iSurgeon.surgeon$dispatch("1704681855", new Object[]{cVar, str, jSONObject, jSONObject2, jSONObject3, str2, str3, arrayList, Boolean.valueOf(z)});
        }
        kotlin.jvm.internal.i.f(str, "hasViewAll");
        kotlin.jvm.internal.i.f(str2, "type");
        kotlin.jvm.internal.i.f(str3, "selectedTab");
        return new c(str, jSONObject, jSONObject2, jSONObject3, str2, str3, arrayList, z);
    }

    @NotNull
    public final List<d> b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1832708913") ? (List) iSurgeon.surgeon$dispatch("1832708913", new Object[]{this}) : this.g;
    }

    @Nullable
    public final JSONObject c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "875684762") ? (JSONObject) iSurgeon.surgeon$dispatch("875684762", new Object[]{this}) : this.b;
    }

    @Nullable
    public final JSONObject d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-773004335") ? (JSONObject) iSurgeon.surgeon$dispatch("-773004335", new Object[]{this}) : this.c;
    }

    @Nullable
    public final JSONObject e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "308780029") ? (JSONObject) iSurgeon.surgeon$dispatch("308780029", new Object[]{this}) : this.d;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2000975585")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("2000975585", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return kotlin.jvm.internal.i.a(this.a, cVar.a) && kotlin.jvm.internal.i.a(this.b, cVar.b) && kotlin.jvm.internal.i.a(this.c, cVar.c) && kotlin.jvm.internal.i.a(this.d, cVar.d) && kotlin.jvm.internal.i.a(this.e, cVar.e) && kotlin.jvm.internal.i.a(this.f, cVar.f) && kotlin.jvm.internal.i.a(this.g, cVar.g) && this.h == cVar.h;
    }

    public final boolean f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1069982582") ? ((Boolean) iSurgeon.surgeon$dispatch("1069982582", new Object[]{this})).booleanValue() : this.h;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [int] */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "171199640")) {
            return ((Integer) iSurgeon.surgeon$dispatch("171199640", new Object[]{this})).intValue();
        }
        int iHashCode = this.a.hashCode() * 31;
        JSONObject jSONObject = this.b;
        int iHashCode2 = (iHashCode + (jSONObject == null ? 0 : jSONObject.hashCode())) * 31;
        JSONObject jSONObject2 = this.c;
        int iHashCode3 = (iHashCode2 + (jSONObject2 == null ? 0 : jSONObject2.hashCode())) * 31;
        JSONObject jSONObject3 = this.d;
        int iB = android.taobao.windvane.embed.a.b(d1.a(d1.a((iHashCode3 + (jSONObject3 != null ? jSONObject3.hashCode() : 0)) * 31, 31, this.e), 31, this.f), 31, this.g);
        boolean z = this.h;
        return iB + (z ? 1 : z);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1282590100")) {
            return (String) iSurgeon.surgeon$dispatch("-1282590100", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("CategoryFilterFloorModel(hasViewAll=");
        sb.append(this.a);
        sb.append(", template=");
        sb.append(this.b);
        sb.append(", trace=");
        sb.append(this.c);
        sb.append(", utLogMap=");
        sb.append(this.d);
        sb.append(", type=");
        sb.append(this.e);
        sb.append(", selectedTab=");
        sb.append(this.f);
        sb.append(", items=");
        sb.append(this.g);
        sb.append(", isCache=");
        return androidx.recyclerview.widget.c.c(sb, this.h, ')');
    }

    public c(@NotNull String str, @Nullable JSONObject jSONObject, @Nullable JSONObject jSONObject2, @Nullable JSONObject jSONObject3, @NotNull String str2, @NotNull String str3, @NotNull List<d> list, boolean z) {
        kotlin.jvm.internal.i.f(list, "items");
        this.a = str;
        this.b = jSONObject;
        this.c = jSONObject2;
        this.d = jSONObject3;
        this.e = str2;
        this.f = str3;
        this.g = list;
        this.h = z;
    }

    public c(int i) {
        this(InitSecurityBridge.BLANK_STRING, null, null, null, InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, EmptyList.INSTANCE, false);
    }
}
