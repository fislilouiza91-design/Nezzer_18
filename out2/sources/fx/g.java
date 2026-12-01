package fx;

import androidx.credentials.d1;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.floor.base.LayoutAreaType;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import hx.l;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final LinkedHashMap<String, List<wx.a>> a;

    @Nullable
    public l b;

    @NotNull
    public List<hx.a> c;

    @NotNull
    public String d;

    @NotNull
    public String e;

    @Nullable
    public h f;

    @Nullable
    public g g;

    @Nullable
    public final JSONObject h;

    @NotNull
    public final List<wx.a> i;

    @Nullable
    public fy.a j;

    @Nullable
    public JSONObject k;

    @Nullable
    public JSONObject l;

    @Nullable
    public JSONObject m;

    public g() {
        this(32767, null);
    }

    public final void a(@NotNull String str, @NotNull wx.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1142582606")) {
            iSurgeon.surgeon$dispatch("-1142582606", new Object[]{this, str, aVar});
            return;
        }
        if (str.equals("topStickyHeader")) {
            aVar.S0(LayoutAreaType.STICK_TOP_HEADER);
        } else if (str.equals("halfStickyHeader")) {
            aVar.S0(LayoutAreaType.HALF_STICKY_HEADER);
        }
        LinkedHashMap<String, List<wx.a>> linkedHashMap = this.a;
        List<wx.a> arrayList = linkedHashMap.get(str);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            linkedHashMap.put(str, arrayList);
        }
        arrayList.add(aVar);
    }

    @NotNull
    public final List<wx.a> b(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1571881789")) {
            return (List) iSurgeon.surgeon$dispatch("-1571881789", new Object[]{this, str});
        }
        List<wx.a> list = this.a.get(str);
        return list == null ? EmptyList.INSTANCE : list;
    }

    @NotNull
    public final List<wx.a> c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-649632886") ? (List) iSurgeon.surgeon$dispatch("-649632886", new Object[]{this}) : this.i;
    }

    @Nullable
    public final h d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-493944853") ? (h) iSurgeon.surgeon$dispatch("-493944853", new Object[]{this}) : this.f;
    }

    @Nullable
    public final fy.a e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "785288495") ? (fy.a) iSurgeon.surgeon$dispatch("785288495", new Object[]{this}) : this.j;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "745224409")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("745224409", new Object[]{this, obj})).booleanValue();
        }
        if (this != obj) {
            if (obj instanceof g) {
                g gVar = (g) obj;
                if (i.a(this.a, gVar.a) && i.a(this.b, gVar.b) && i.a(this.c, gVar.c) && i.a(this.d, gVar.d) && i.a(this.e, gVar.e) && i.a(this.f, gVar.f) && i.a(this.g, gVar.g) && i.a(this.h, gVar.h) && i.a(this.i, gVar.i) && i.a(this.j, gVar.j) && i.a(this.k, gVar.k) && i.a(this.l, gVar.l) && i.a(this.m, gVar.m)) {
                }
            }
            return false;
        }
        return true;
    }

    @Nullable
    public final JSONObject f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "907906640") ? (JSONObject) iSurgeon.surgeon$dispatch("907906640", new Object[]{this}) : this.l;
    }

    public final void g(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-94167977")) {
            iSurgeon.surgeon$dispatch("-94167977", new Object[]{this, str});
        } else {
            this.d = str;
        }
    }

    public final void h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1233604228")) {
            iSurgeon.surgeon$dispatch("-1233604228", new Object[]{this, Boolean.FALSE});
        }
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2051931792")) {
            return ((Integer) iSurgeon.surgeon$dispatch("2051931792", new Object[]{this})).intValue();
        }
        int iHashCode = this.a.hashCode() * 31;
        l lVar = this.b;
        int iA = d1.a(d1.a(android.taobao.windvane.embed.a.b((iHashCode + (lVar == null ? 0 : lVar.hashCode())) * 31, 31, this.c), 31, this.d), 29791, this.e);
        h hVar = this.f;
        int iHashCode2 = (iA + (hVar == null ? 0 : hVar.hashCode())) * 31;
        g gVar = this.g;
        int iHashCode3 = (iHashCode2 + (gVar == null ? 0 : gVar.hashCode())) * 31;
        JSONObject jSONObject = this.h;
        int iB = android.taobao.windvane.embed.a.b((iHashCode3 + (jSONObject == null ? 0 : jSONObject.hashCode())) * 31, 31, this.i);
        fy.a aVar = this.j;
        int iHashCode4 = (iB + (aVar == null ? 0 : aVar.hashCode())) * 31;
        JSONObject jSONObject2 = this.k;
        int iHashCode5 = (iHashCode4 + (jSONObject2 == null ? 0 : jSONObject2.hashCode())) * 31;
        JSONObject jSONObject3 = this.l;
        int iHashCode6 = (iHashCode5 + (jSONObject3 == null ? 0 : jSONObject3.hashCode())) * 31;
        JSONObject jSONObject4 = this.m;
        return iHashCode6 + (jSONObject4 != null ? jSONObject4.hashCode() : 0);
    }

    public final void i(@Nullable h hVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1445970659")) {
            iSurgeon.surgeon$dispatch("1445970659", new Object[]{this, hVar});
        } else {
            this.f = hVar;
        }
    }

    public final void j(@NotNull List<hx.a> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-807690799")) {
            iSurgeon.surgeon$dispatch("-807690799", new Object[]{this, list});
        } else {
            i.f(list, "<set-?>");
            this.c = list;
        }
    }

    public final void k(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "455834167")) {
            iSurgeon.surgeon$dispatch("455834167", new Object[]{this, jSONObject});
        } else {
            this.m = jSONObject;
        }
    }

    public final void l() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-445092006")) {
            iSurgeon.surgeon$dispatch("-445092006", new Object[]{this, Boolean.FALSE});
        }
    }

    public final void m(@Nullable fy.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-17891547")) {
            iSurgeon.surgeon$dispatch("-17891547", new Object[]{this, aVar});
        } else {
            this.j = aVar;
        }
    }

    public final void n(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-247440272")) {
            iSurgeon.surgeon$dispatch("-247440272", new Object[]{this, str});
        } else {
            this.e = str;
        }
    }

    public final void o(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "315816500")) {
            iSurgeon.surgeon$dispatch("315816500", new Object[]{this, jSONObject});
        } else {
            this.l = jSONObject;
        }
    }

    public final void p(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "134206797")) {
            iSurgeon.surgeon$dispatch("134206797", new Object[]{this, jSONObject});
        } else {
            this.k = jSONObject;
        }
    }

    public final void q(@Nullable g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "729046501")) {
            iSurgeon.surgeon$dispatch("729046501", new Object[]{this, gVar});
        } else {
            this.g = gVar;
        }
    }

    public final void r(@Nullable l lVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-689711072")) {
            iSurgeon.surgeon$dispatch("-689711072", new Object[]{this, lVar});
        } else {
            this.b = lVar;
        }
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1556170892")) {
            return (String) iSurgeon.surgeon$dispatch("-1556170892", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("CategoryPageParseResult(floorModels=");
        sb.append(this.a);
        sb.append(", tabFloor=");
        sb.append(this.b);
        sb.append(", layoutBlocks=");
        sb.append(this.c);
        sb.append(", bizType=");
        sb.append(this.d);
        sb.append(", pageId=");
        sb.append(this.e);
        sb.append(", isCache=false, isNew=false, error=");
        sb.append(this.f);
        sb.append(", prevResult=");
        sb.append(this.g);
        sb.append(", originData=");
        sb.append(this.h);
        sb.append(", cells=");
        sb.append(this.i);
        sb.append(", pageData=");
        sb.append(this.j);
        sb.append(", popParams=");
        sb.append(this.k);
        sb.append(", popActivities=");
        sb.append(this.l);
        sb.append(", mindBar=");
        return android.taobao.windvane.webview.c.b(sb, this.m, ')');
    }

    public g(int i, JSONObject jSONObject) {
        LinkedHashMap<String, List<wx.a>> linkedHashMap = new LinkedHashMap<>();
        EmptyList emptyList = EmptyList.INSTANCE;
        jSONObject = (i & 512) != 0 ? null : jSONObject;
        ArrayList arrayList = new ArrayList();
        i.f(emptyList, "layoutBlocks");
        this.a = linkedHashMap;
        this.b = null;
        this.c = emptyList;
        this.d = InitSecurityBridge.BLANK_STRING;
        this.e = InitSecurityBridge.BLANK_STRING;
        this.f = null;
        this.g = null;
        this.h = jSONObject;
        this.i = arrayList;
        this.j = null;
        this.k = null;
        this.l = null;
        this.m = null;
    }
}
