package hw;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aehome.modules.searchBar.types.RefreshReason;
import com.aliexpress.android.aehome.widget.aheevent.AHEHarnessHomeExpandCouponEventHandler;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public volatile iw.c a;

    @Nullable
    public volatile JSONObject b;

    public final void a(@NotNull RefreshReason refreshReason, @NotNull iw.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "894542049")) {
            iSurgeon.surgeon$dispatch("894542049", new Object[]{this, refreshReason, cVar});
        } else {
            i.f(refreshReason, "source");
            this.a = cVar;
        }
    }

    @NotNull
    public final Map<String, Object> b(@NotNull RefreshReason refreshReason) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "628109141")) {
            return (Map) iSurgeon.surgeon$dispatch("628109141", new Object[]{this, refreshReason});
        }
        i.f(refreshReason, "reason");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        iw.c cVar = this.a;
        if (cVar != null) {
            linkedHashMap.putAll(cVar.b());
            if (!cVar.j()) {
                JSONObject jSONObjectG = cVar.g();
                if (jSONObjectG != null) {
                    linkedHashMap.put("searchShadingEntry", jSONObjectG);
                }
                JSONObject jSONObjectD = cVar.d();
                if (jSONObjectD != null) {
                    linkedHashMap.put("searchCarouselEntry", jSONObjectD);
                }
                JSONObject jSONObjectF = cVar.f();
                if (jSONObjectF != null) {
                    c(jSONObjectF, linkedHashMap);
                }
            }
            JSONObject jSONObjectE = cVar.e();
            if (jSONObjectE != null) {
                c(jSONObjectE, linkedHashMap);
            }
            linkedHashMap.put("dataTag", cVar.h());
            linkedHashMap.put("isFromCache", Boolean.valueOf(cVar.j()));
        }
        JSONObject jSONObject = this.b;
        if (jSONObject == null) {
            jSONObject = iw.b.a;
        }
        linkedHashMap.put("events", jSONObject);
        return linkedHashMap;
    }

    public final void c(JSONObject jSONObject, LinkedHashMap linkedHashMap) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "85518470")) {
            iSurgeon.surgeon$dispatch("85518470", new Object[]{this, linkedHashMap, jSONObject});
            return;
        }
        for (Map.Entry entry : jSONObject.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            i.e(str, "k");
            linkedHashMap.put(str, value);
        }
    }

    public final void d(@NotNull Map<String, ? extends Object> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1676434749")) {
            iSurgeon.surgeon$dispatch("-1676434749", new Object[]{this, map});
            return;
        }
        iw.c cVar = this.a;
        if (cVar == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject(cVar.b());
        jSONObject.putAll(map);
        this.a = iw.c.a(cVar, jSONObject, 509);
    }

    public final void e(@NotNull Map<String, ? extends Object> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-746391099")) {
            iSurgeon.surgeon$dispatch("-746391099", new Object[]{this, map});
            return;
        }
        iw.c cVar = this.a;
        if (cVar == null) {
            return;
        }
        Object obj = cVar.b().get(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS);
        if (obj instanceof JSONObject) {
            for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
                ((Map) obj).put(entry.getKey(), entry.getValue());
            }
            return;
        }
        if (p.h(obj)) {
            i.d(obj, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any?>");
            p.c(obj).putAll(map);
            return;
        }
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry<String, ? extends Object> entry2 : map.entrySet()) {
            jSONObject.put(entry2.getKey(), entry2.getValue());
        }
        JSONObject jSONObject2 = new JSONObject(cVar.b());
        jSONObject2.put(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS, jSONObject);
        this.a = iw.c.a(cVar, jSONObject2, 509);
    }

    public final void f(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1546386744")) {
            iSurgeon.surgeon$dispatch("1546386744", new Object[]{this, jSONObject});
        } else {
            this.b = jSONObject;
        }
    }

    @Nullable
    public final iw.c g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1810547796") ? (iw.c) iSurgeon.surgeon$dispatch("-1810547796", new Object[]{this}) : this.a;
    }

    @Nullable
    public final iw.c h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1196285018") ? (iw.c) iSurgeon.surgeon$dispatch("1196285018", new Object[]{this}) : this.a;
    }
}
