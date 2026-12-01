package q00;

import com.alibaba.aliexpress.gundam.ocean.exception.GdmBaseException;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import d61.e;
import d61.f;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.i0;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static l a(c cVar, JSONObject jSONObject, String str, Map map, f.e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-205922714")) {
            return (l) iSurgeon.surgeon$dispatch("-205922714", new Object[]{cVar, jSONObject, str, map, eVar});
        }
        i.f(cVar, "this$0");
        i.f(map, "$extraParams");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-818657748")) {
            iSurgeon2.surgeon$dispatch("-818657748", new Object[]{cVar, jSONObject, str, map});
        } else {
            try {
                HashMap map2 = new HashMap();
                map2.putAll(map);
                map2.put("timestamp", String.valueOf(System.currentTimeMillis()));
                String jSONString = jSONObject != null ? jSONObject.toJSONString() : null;
                if (jSONString == null) {
                    jSONString = InitSecurityBridge.BLANK_STRING;
                }
                map2.put("passThroughInfo", jSONString);
                if (str == null) {
                    str = InitSecurityBridge.BLANK_STRING;
                }
                map2.put("traceId", str);
                Map mapI = i0.i(new Pair[]{new Pair("appId", "49860"), new Pair("params", JSON.toJSONString(map2))});
                b bVar = new b();
                for (Map.Entry entry : mapI.entrySet()) {
                    bVar.putRequest((String) entry.getKey(), (String) entry.getValue());
                }
                oc.b.a.a().b(bVar);
            } catch (GdmBaseException | Exception unused) {
            }
        }
        return l.a;
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-81563748") ? ((Boolean) iSurgeon.surgeon$dispatch("-81563748", new Object[]{this})).booleanValue() : ib0.a.c().a("showedForbiddenDialog", false);
    }

    public final void c(@Nullable final JSONObject jSONObject, @Nullable final String str, @NotNull final Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-49325695")) {
            iSurgeon.surgeon$dispatch("-49325695", new Object[]{this, jSONObject, str, map});
        } else {
            i.f(map, "extraParams");
            e.b().b(new f.a() { // from class: q00.a
                public final Object run(f.b bVar) {
                    return c.a(this.a, jSONObject, str, map, (f.e) bVar);
                }
            });
        }
    }

    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "906495659")) {
            iSurgeon.surgeon$dispatch("906495659", new Object[]{this});
        } else {
            ib0.a.c().u("showedForbiddenDialog", true);
        }
    }
}
