package g60;

import com.ahe.android.hybridengine.AHERuntimeContext;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.taffy.bus.EventStatus;
import com.aliexpress.android.moduleaidetail.ui.AIProductDetailFragment$initUltronEventRegistrar$3;
import com.taobao.orange.OrangeConfig;
import java.util.HashMap;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class j extends me0.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final AIProductDetailFragment$initUltronEventRegistrar$3 c;

    public j(@NotNull AIProductDetailFragment$initUltronEventRegistrar$3 aIProductDetailFragment$initUltronEventRegistrar$3) {
        this.c = aIProductDetailFragment$initUltronEventRegistrar$3;
    }

    @NotNull
    public final EventStatus c(@Nullable me0.c cVar) {
        HashMap mapF;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "969273341")) {
            return (EventStatus) iSurgeon.surgeon$dispatch("969273341", new Object[]{this, cVar});
        }
        try {
            JSONObject jSONObjectA = a();
            if (jSONObjectA == null) {
                Result.constructor-impl(kotlin.l.a);
                return EventStatus.FAIL;
            }
            JSONObject jSONObject = jSONObjectA.getJSONObject("params");
            Object objClone = jSONObject != null ? jSONObject.clone() : null;
            JSONObject jSONObject2 = objClone instanceof JSONObject ? (JSONObject) objClone : null;
            if (jSONObject2 == null) {
                jSONObject2 = new JSONObject();
            }
            Object obj = (cVar == null || (mapF = cVar.f()) == null) ? null : mapF.get("runtimeContext");
            AHERuntimeContext aHERuntimeContext = obj instanceof AHERuntimeContext ? (AHERuntimeContext) obj : null;
            Object objX = aHERuntimeContext != null ? aHERuntimeContext.X() : null;
            JSONObject jSONObject3 = objX instanceof JSONObject ? (JSONObject) objX : null;
            if (jSONObject3 != null) {
                String config = OrangeConfig.getInstance().getConfig("ae_detail_namespace", "impressionNativeClick", "true");
                if (config != null && Boolean.parseBoolean(config)) {
                    jSONObject2.put("filterId", jSONObject3.getString("id"));
                    jSONObject2.put("filterType", jSONObject3.getString("type"));
                }
                String string = jSONObject3.getString("content");
                if (string != null) {
                    jSONObject2.put("content", string);
                }
                String string2 = jSONObject3.getString("evaluationId");
                if (string2 != null) {
                    jSONObject2.put("evaluationIdStr", string2);
                }
            }
            invoke(jSONObject2);
            return EventStatus.SUCCESS;
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }
}
