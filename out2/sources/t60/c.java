package t60;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaisku.util.z;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final w50.f a;

    public c() {
        this(null);
    }

    public final void a(@NotNull b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-954889854")) {
            iSurgeon.surgeon$dispatch("-954889854", new Object[]{this, bVar});
            return;
        }
        w50.f fVar = this.a;
        if (fVar == null) {
            return;
        }
        int iF = bVar.f() >= 0 ? bVar.f() : 0;
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        String strH = bVar.h();
        String str = InitSecurityBridge.BLANK_STRING;
        if (strH == null) {
            strH = InitSecurityBridge.BLANK_STRING;
        }
        jSONObject2.put("itemId", strH);
        jSONObject2.put("quantity", String.valueOf(iF));
        jSONObject2.put("skuId", String.valueOf(bVar.j()));
        String strI = bVar.i();
        if (strI == null) {
            strI = InitSecurityBridge.BLANK_STRING;
        }
        jSONObject2.put("skuAttr", strI);
        String strC = bVar.c();
        if (strC != null) {
            str = strC;
        }
        jSONObject2.put("fulfillmentservice", str);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String strE = bVar.e();
        if (strE != null && strE.length() != 0) {
            linkedHashMap.put("carAdditionalInfo", bVar.e());
        }
        JSONObject jSONObjectG = bVar.g();
        if (jSONObjectG != null) {
            for (Map.Entry entry : jSONObjectG.entrySet()) {
                Object value = entry.getValue();
                if (value != null) {
                    Object key = entry.getKey();
                    i.e(key, "entry.key");
                    linkedHashMap.put(key, value.toString());
                }
            }
        }
        jSONObject2.put("attributes", JSON.toJSONString(linkedHashMap));
        jSONObject.put("eventId", "async_" + bVar.a());
        jSONObject.put("itemInfo", jSONObject2);
        z zVar = z.a;
        if (zVar.Z(bVar.d())) {
            jSONObject.put("siteType", "islandPdp");
        } else if (zVar.Y(bVar.d())) {
            jSONObject.put("siteType", "choicePdp");
        }
        jSONObject.put("shipToCountry", bVar.b());
        fVar.b(jSONObject);
    }

    public c(@Nullable w50.f fVar) {
        this.a = fVar;
    }
}
