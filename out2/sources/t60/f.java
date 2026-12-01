package t60;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaisku.util.z;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.List;
import kotlin.collections.y;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final w50.f a;

    public f() {
        this(null);
    }

    @Nullable
    public final JSONObject a(@NotNull e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-272996318")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("-272996318", new Object[]{this, eVar});
        }
        w50.f fVar = this.a;
        if (fVar == null) {
            return null;
        }
        JSONObject jSONObjectD = eVar.d();
        z zVar = z.a;
        if (!zVar.Y(jSONObjectD) && !zVar.Z(jSONObjectD)) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        String strF = eVar.f();
        String str = InitSecurityBridge.BLANK_STRING;
        if (strF == null) {
            strF = InitSecurityBridge.BLANK_STRING;
        }
        jSONObject2.put("itemId", strF);
        jSONObject2.put("quantity", String.valueOf(eVar.g()));
        jSONObject2.put("skuId", String.valueOf(eVar.i()));
        String strH = eVar.h();
        if (strH == null) {
            strH = InitSecurityBridge.BLANK_STRING;
        }
        jSONObject2.put("skuAttr", strH);
        String strC = eVar.c();
        if (strC != null) {
            str = strC;
        }
        jSONObject2.put("fulfillmentservice", str);
        String strE = eVar.e();
        if (strE != null && strE.length() != 0) {
            jSONObject2.put("attributes", eVar.e());
        }
        jSONObject.put("eventId", "query");
        jSONObject.put("itemInfo", jSONObject2);
        if (zVar.Z(jSONObjectD)) {
            jSONObject.put("siteType", "islandPdp");
        } else if (zVar.Y(jSONObjectD)) {
            jSONObject.put("siteType", "choicePdp");
        }
        jSONObject.put("shipToCountry", eVar.a());
        JSONObject jSONObjectC = fVar.c(jSONObject);
        if (jSONObjectC != null && eVar.b() != null) {
            List listM = w.M(eVar.b(), new String[]{"_"}, 0, 6);
            jSONObjectC.put("actionType", y.J(0, listM));
            jSONObjectC.put("actionId", y.J(1, listM));
        }
        return jSONObjectC;
    }

    public f(@Nullable w50.f fVar) {
        this.a = fVar;
    }
}
