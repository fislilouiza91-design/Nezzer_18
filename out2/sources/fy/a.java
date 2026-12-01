package fy;

import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.List;
import java.util.Map;
import kotlin.collections.EmptyList;
import kotlin.collections.i0;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final JSONObject a;

    @NotNull
    public Map<String, ? extends AHETemplateItem> b;

    @NotNull
    public List<? extends AHETemplateItem> c;

    @Nullable
    public ux.a d;

    @NotNull
    public String e;

    @Nullable
    public JSONObject f;
    public boolean g;

    @Nullable
    public JSONObject h;

    @Nullable
    public Boolean i;

    public a() {
        throw null;
    }

    public a(JSONObject jSONObject, Map map, String str, int i) {
        map = (i & 2) != 0 ? i0.e() : map;
        EmptyList emptyList = EmptyList.INSTANCE;
        str = (i & 16) != 0 ? InitSecurityBridge.BLANK_STRING : str;
        i.f(jSONObject, "raw");
        i.f(map, "aheTemplateMap");
        i.f(emptyList, "aheForceTemplateList");
        i.f(str, "traceId");
        this.a = jSONObject;
        this.b = map;
        this.c = emptyList;
        this.d = null;
        this.e = str;
    }

    @NotNull
    public final Map<String, AHETemplateItem> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "787200708") ? (Map) iSurgeon.surgeon$dispatch("787200708", new Object[]{this}) : this.b;
    }

    @Nullable
    public final Object b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "135039691") ? iSurgeon.surgeon$dispatch("135039691", new Object[]{this}) : this.d;
    }

    public final boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "178179436")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("178179436", new Object[]{this})).booleanValue();
        }
        Boolean bool = this.i;
        if (bool != null) {
            return bool.booleanValue();
        }
        JSONObject jSONObjectE = e();
        boolean zA = true ^ i.a(jSONObjectE != null ? jSONObjectE.getString("finished") : null, "true");
        this.i = Boolean.valueOf(zA);
        return zA;
    }

    @Nullable
    public final JSONObject d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1088362647") ? (JSONObject) iSurgeon.surgeon$dispatch("1088362647", new Object[]{this}) : this.h;
    }

    @Nullable
    public final JSONObject e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1383690358")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("1383690358", new Object[]{this});
        }
        if (!this.g) {
            this.f = this.a.getJSONObject("pageInfo");
            this.g = true;
        }
        return this.f;
    }

    @NotNull
    public final JSONObject f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "385951695") ? (JSONObject) iSurgeon.surgeon$dispatch("385951695", new Object[]{this}) : this.a;
    }

    @NotNull
    public final String g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1773599209") ? (String) iSurgeon.surgeon$dispatch("1773599209", new Object[]{this}) : this.e;
    }

    public final void h(@NotNull List<? extends AHETemplateItem> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1324142675")) {
            iSurgeon.surgeon$dispatch("1324142675", new Object[]{this, list});
        } else {
            i.f(list, "<set-?>");
            this.c = list;
        }
    }

    public final void i(@NotNull Map<String, ? extends AHETemplateItem> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2021016034")) {
            iSurgeon.surgeon$dispatch("2021016034", new Object[]{this, map});
        } else {
            i.f(map, "<set-?>");
            this.b = map;
        }
    }

    public final void j(@Nullable ux.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1508137617")) {
            iSurgeon.surgeon$dispatch("-1508137617", new Object[]{this, aVar});
        } else {
            this.d = aVar;
        }
    }

    public final void k(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1614985421")) {
            iSurgeon.surgeon$dispatch("1614985421", new Object[]{this, jSONObject});
        } else {
            this.h = jSONObject;
        }
    }

    public final void l(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1825714349")) {
            iSurgeon.surgeon$dispatch("1825714349", new Object[]{this, str});
        } else {
            i.f(str, "<set-?>");
            this.e = str;
        }
    }
}
