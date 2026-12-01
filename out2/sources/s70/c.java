package s70;

import com.ahe.android.hybridengine.AHERuntimeContext;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.taffy.bus.EventStatus;
import com.aliexpress.android.moduleaisku.ui.AISkuPanelFragment$registerEventBus$2;
import com.taobao.orange.OrangeConfig;
import java.util.HashMap;
import kotlin.Result;
import kotlin.g;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c extends me0.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final AISkuPanelFragment$registerEventBus$2 c;

    public c(@NotNull AISkuPanelFragment$registerEventBus$2 aISkuPanelFragment$registerEventBus$2) {
        this.c = aISkuPanelFragment$registerEventBus$2;
    }

    @NotNull
    public final EventStatus c(@Nullable me0.c cVar) {
        HashMap mapF;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1025538711")) {
            return (EventStatus) iSurgeon.surgeon$dispatch("1025538711", new Object[]{this, cVar});
        }
        try {
            JSONObject jSONObjectA = a();
            if (jSONObjectA == null) {
                Result.constructor-impl(l.a);
                return EventStatus.FAIL;
            }
            JSONObject jSONObject = jSONObjectA.getJSONObject("params");
            Object objClone = jSONObject != null ? jSONObject.clone() : null;
            JSONObject jSONObject2 = objClone instanceof JSONObject ? (JSONObject) objClone : null;
            if (jSONObject2 == null) {
                jSONObject2 = new JSONObject();
            }
            String config = OrangeConfig.getInstance().getConfig("ae_detail_ab", "impressionNativeClick", "true");
            if (config != null && Boolean.parseBoolean(config)) {
                Object obj = (cVar == null || (mapF = cVar.f()) == null) ? null : mapF.get("runtimeContext");
                AHERuntimeContext aHERuntimeContext = obj instanceof AHERuntimeContext ? (AHERuntimeContext) obj : null;
                Object objX = aHERuntimeContext != null ? aHERuntimeContext.X() : null;
                JSONObject jSONObject3 = objX instanceof JSONObject ? (JSONObject) objX : null;
                if (jSONObject3 != null) {
                    jSONObject2.put("filterId", jSONObject3.getString("id"));
                    jSONObject2.put("filterType", jSONObject3.getString("type"));
                }
            }
            this.c.invoke(jSONObject2);
            return EventStatus.SUCCESS;
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }
}
