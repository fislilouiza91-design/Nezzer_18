package n00;

import aa0.z0;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.alibaba.aliexpresshd.home.ui.j;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.srp.module.buildin.types.BuildInFilterType;
import java.util.Map;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final BuildInFilterType a;

    @Nullable
    public final Object b;
    public final int c;

    @Nullable
    public final Object d;
    public final int e;
    public final int f;

    @Nullable
    public final Lambda g;

    @NotNull
    public final Map<String, AHETemplateItem> h;

    @Nullable
    public final String i;

    public a() {
        throw null;
    }

    public a(BuildInFilterType buildInFilterType, JSONObject jSONObject, int i, d00.a aVar, int i2, int i3, kv1.a aVar2, Map map, String str, int i4) {
        jSONObject = (i4 & 2) != 0 ? null : jSONObject;
        i = (i4 & 4) != 0 ? -1 : i;
        aVar = (i4 & 8) != 0 ? null : aVar;
        i.f(buildInFilterType, "type");
        this.a = buildInFilterType;
        this.b = jSONObject;
        this.c = i;
        this.d = aVar;
        this.e = i2;
        this.f = i3;
        this.g = (Lambda) aVar2;
        this.h = map;
        this.i = str;
    }

    @NotNull
    public final Map<String, AHETemplateItem> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1437684697") ? (Map) iSurgeon.surgeon$dispatch("-1437684697", new Object[]{this}) : this.h;
    }

    public final int b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1525565125") ? ((Integer) iSurgeon.surgeon$dispatch("1525565125", new Object[]{this})).intValue() : this.f;
    }

    public final int c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "29343235") ? ((Integer) iSurgeon.surgeon$dispatch("29343235", new Object[]{this})).intValue() : this.e;
    }

    @Nullable
    public final Object d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1754275065") ? iSurgeon.surgeon$dispatch("-1754275065", new Object[]{this}) : this.d;
    }

    @Nullable
    public final kv1.a<l> e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1540108610") ? (kv1.a) iSurgeon.surgeon$dispatch("1540108610", new Object[]{this}) : this.g;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2142740961")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2142740961", new Object[]{this, obj})).booleanValue();
        }
        if (this != obj) {
            if (obj instanceof a) {
                a aVar = (a) obj;
                if (this.a == aVar.a && i.a(this.b, aVar.b) && this.c == aVar.c && i.a(this.d, aVar.d) && this.e == aVar.e && this.f == aVar.f && i.a(this.g, aVar.g) && i.a(this.h, aVar.h) && i.a(this.i, aVar.i)) {
                }
            }
            return false;
        }
        return true;
    }

    @Nullable
    public final Object f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1289611171") ? iSurgeon.surgeon$dispatch("1289611171", new Object[]{this}) : this.b;
    }

    @NotNull
    public final BuildInFilterType g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1609922631") ? (BuildInFilterType) iSurgeon.surgeon$dispatch("1609922631", new Object[]{this}) : this.a;
    }

    @Nullable
    public final String h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1034296320") ? (String) iSurgeon.surgeon$dispatch("1034296320", new Object[]{this}) : this.i;
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "481980374")) {
            return ((Integer) iSurgeon.surgeon$dispatch("481980374", new Object[]{this})).intValue();
        }
        int iHashCode = this.a.hashCode() * 31;
        Object obj = this.b;
        int iHashCode2 = (((iHashCode + (obj == null ? 0 : obj.hashCode())) * 31) + this.c) * 31;
        Object obj2 = this.d;
        int iHashCode3 = (((((iHashCode2 + (obj2 == null ? 0 : obj2.hashCode())) * 31) + this.e) * 31) + this.f) * 961;
        Lambda lambda = this.g;
        int iB = j.b((iHashCode3 + (lambda == null ? 0 : lambda.hashCode())) * 31, 31, this.h);
        String str = this.i;
        return iB + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-888784146")) {
            return (String) iSurgeon.surgeon$dispatch("-888784146", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("BuildInFilterOpenEvent(type=");
        sb.append(this.a);
        sb.append(", searchRapidFilters=");
        sb.append(this.b);
        sb.append(", filterIndex=");
        sb.append(this.c);
        sb.append(", model=");
        sb.append(this.d);
        sb.append(", locationY=");
        sb.append(this.e);
        sb.append(", filterBarHeight=");
        sb.append(this.f);
        sb.append(", attrId=null, onClose=");
        sb.append(this.g);
        sb.append(", aheTemplateMap=");
        sb.append(this.h);
        sb.append(", webViewUrl=");
        return z0.b(sb, this.i, ')');
    }
}
