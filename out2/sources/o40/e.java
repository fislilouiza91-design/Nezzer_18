package o40;

import androidx.fragment.app.g0;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static boolean c;
    public static int i;
    public static int j;

    @Nullable
    public static vq0.a.a k;

    @NotNull
    public static final e a = new e();
    public static final boolean b = x40.c.a.i("dxStorageFileOpt", true);

    @NotNull
    public static final LinkedHashMap d = new LinkedHashMap();

    @NotNull
    public static final HashSet<String> e = new HashSet<>();

    @NotNull
    public static final HashMap<String, JSONObject> f = new HashMap<>();

    @NotNull
    public static final HashMap<String, Object> g = new HashMap<>();

    @NotNull
    public static final HashMap<String, JSONObject> h = new HashMap<>();

    public static void a(AHETemplateItem aHETemplateItem, JSONObject jSONObject, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1970576861")) {
            iSurgeon.surgeon$dispatch("-1970576861", new Object[]{aHETemplateItem, jSONObject, str});
            return;
        }
        try {
            kotlin.l lVar = null;
            if ((g0.b(aHETemplateItem) ? aHETemplateItem : null) != null) {
                b.a.c(jSONObject, str, aHETemplateItem, new JSONArray());
                lVar = kotlin.l.a;
            }
            Result.constructor-impl(lVar);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public final float b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1570642131")) {
            return ((Float) iSurgeon.surgeon$dispatch("1570642131", new Object[]{this})).floatValue();
        }
        vq0.a.a aVar = k;
        if (aVar == null) {
            return -1.0f;
        }
        return aVar.a();
    }

    public final boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "964049694") ? ((Boolean) iSurgeon.surgeon$dispatch("964049694", new Object[]{this})).booleanValue() : b;
    }

    public final float d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-703508950")) {
            return ((Float) iSurgeon.surgeon$dispatch("-703508950", new Object[]{this})).floatValue();
        }
        int i2 = j;
        return i2 == 0 ? CommonSearchBar.STYLE_ALPHA_TRANSPARENT : i / i2;
    }

    @NotNull
    public final Map<String, JSONObject> e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2036513945") ? (Map) iSurgeon.surgeon$dispatch("-2036513945", new Object[]{this}) : d;
    }

    public final long f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1627236269")) {
            return ((Long) iSurgeon.surgeon$dispatch("1627236269", new Object[]{this})).longValue();
        }
        return 0L;
    }

    @NotNull
    public final HashSet<String> g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-119638063") ? (HashSet) iSurgeon.surgeon$dispatch("-119638063", new Object[]{this}) : e;
    }

    @NotNull
    public final HashMap<String, JSONObject> h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1460366021") ? (HashMap) iSurgeon.surgeon$dispatch("-1460366021", new Object[]{this}) : h;
    }

    @Nullable
    public final Map<String, JSONObject> i() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "321370049")) {
            return (Map) iSurgeon.surgeon$dispatch("321370049", new Object[]{this});
        }
        HashMap<String, JSONObject> map = f;
        if (map.isEmpty()) {
            try {
                JSONArray array = JSON.parseArray(x40.f.d.g("home_dx_simple_info", InitSecurityBridge.BLANK_STRING));
                kotlin.jvm.internal.i.e(array, "parseArray(templateInfoString)");
                for (Object obj : array) {
                    if (obj == null) {
                        throw new NullPointerException("null cannot be cast to non-null type com.alibaba.fastjson.JSONObject");
                    }
                    JSONObject jSONObject = (JSONObject) obj;
                    String string = jSONObject.getString("floorId");
                    kotlin.jvm.internal.i.e(string, "floorId");
                    map.put(string, jSONObject);
                }
                Result.constructor-impl(kotlin.l.a);
                return map;
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
            }
        }
        return map;
    }

    public final boolean j() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2112941609") ? ((Boolean) iSurgeon.surgeon$dispatch("-2112941609", new Object[]{this})).booleanValue() : c;
    }

    @Nullable
    public final JSONObject k(@Nullable String str, @NotNull String str2, @Nullable String str3) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1089367986") ? (JSONObject) iSurgeon.surgeon$dispatch("1089367986", new Object[]{this, str, str2, str3}) : b.a.a(str, str2, str3);
    }

    @Nullable
    public final Object l(@Nullable String str, @NotNull String str2, @Nullable String str3) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-844617690") ? iSurgeon.surgeon$dispatch("-844617690", new Object[]{this, str, str2, str3}) : b.a.b(str, str2, str3);
    }

    public final void m(@Nullable AHETemplateItem aHETemplateItem, @Nullable JSONObject jSONObject, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "937406241")) {
            iSurgeon.surgeon$dispatch("937406241", new Object[]{this, str, aHETemplateItem, jSONObject});
        } else {
            if (c || aHETemplateItem == null || jSONObject == null) {
                return;
            }
            g.put(str, aHETemplateItem);
            h.put(str, jSONObject);
        }
    }

    public final void n(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2073726465")) {
            iSurgeon.surgeon$dispatch("2073726465", new Object[]{this, str});
        } else {
            if (c) {
                return;
            }
            j++;
            if ("SP".equals(str)) {
                i++;
            }
        }
    }

    public final void o() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2133797965")) {
            iSurgeon.surgeon$dispatch("2133797965", new Object[]{this});
            return;
        }
        j jVar = j.a;
        if (jVar.x().isEmpty()) {
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray();
            for (Map.Entry<String, String> entry : jVar.x().entrySet()) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("templateName", entry.getKey());
                jSONObject.put("cost", entry.getValue());
                kotlin.l lVar = kotlin.l.a;
                jSONArray.add(jSONObject);
            }
            x40.f.d.o("home_dx_render_cost_info", jSONArray.toJSONString());
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public final void p(@Nullable final AHETemplateItem aHETemplateItem, @NotNull final JSONObject jSONObject, @NotNull final String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-115871096")) {
            iSurgeon.surgeon$dispatch("-115871096", new Object[]{this, str, jSONObject, aHETemplateItem});
        } else {
            if (aHETemplateItem == null) {
                return;
            }
            ((com.alibaba.arch.e) hh0.a.d.a()).a.execute(new Runnable() { // from class: o40.d
                @Override // java.lang.Runnable
                public final void run() {
                    e.a(aHETemplateItem, jSONObject, str);
                }
            });
        }
    }

    public final void q() {
        boolean z = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-383800517")) {
            iSurgeon.surgeon$dispatch("-383800517", new Object[]{this});
            return;
        }
        JSONArray jSONArray = new JSONArray();
        for (Map.Entry<String, Object> entry : g.entrySet()) {
            JSONObject jSONObject = new JSONObject();
            String key = entry.getKey();
            Object value = entry.getValue();
            AHETemplateItem aHETemplateItem = value instanceof AHETemplateItem ? (AHETemplateItem) value : null;
            if (aHETemplateItem != null) {
                b.a.c(jSONObject, key, aHETemplateItem, jSONArray);
                z = true;
            }
        }
        x40.f fVar = x40.f.d;
        fVar.j("isAHEFloorRender", z);
        fVar.o("home_dx_simple_info", jSONArray.toJSONString());
    }

    public final void r(@NotNull vq0.a.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1025512963")) {
            iSurgeon.surgeon$dispatch("-1025512963", new Object[]{this, aVar});
        } else {
            k = aVar;
        }
    }

    public final void s(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1784244221")) {
            iSurgeon.surgeon$dispatch("-1784244221", new Object[]{this, Boolean.valueOf(z)});
        } else {
            c = z;
        }
    }
}
