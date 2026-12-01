package s70;

import com.ahe.android.hybridengine.AHERuntimeContext;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.taffy.bus.EventStatus;
import com.aliexpress.android.moduleaisku.ui.AISkuPanelFragment$registerEventBus$1;
import com.aliexpress.android.placeorder.types.DialogData;
import kotlin.Result;
import kotlin.g;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d extends me0.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final AISkuPanelFragment$registerEventBus$1 c;

    public d(@NotNull AISkuPanelFragment$registerEventBus$1 aISkuPanelFragment$registerEventBus$1) {
        this.c = aISkuPanelFragment$registerEventBus$1;
    }

    @NotNull
    public final EventStatus c(@Nullable me0.c cVar) {
        JSONObject jSONObject;
        Object objE;
        String string;
        String string2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1495266659")) {
            return (EventStatus) iSurgeon.surgeon$dispatch("1495266659", new Object[]{this, cVar});
        }
        JSONObject jSONObjectA = a();
        if (jSONObjectA == null || (jSONObject = jSONObjectA.getJSONObject("params")) == null) {
            return EventStatus.FAIL;
        }
        if (cVar != null) {
            try {
                objE = cVar.e("runtimeContext");
            } catch (Throwable th) {
                Result.constructor-impl(g.a(th));
            }
        } else {
            objE = null;
        }
        if (objE instanceof AHERuntimeContext) {
            Object objX = ((AHERuntimeContext) objE).X();
            JSONObject jSONObject2 = objX instanceof JSONObject ? (JSONObject) objX : null;
            String string3 = jSONObject2 != null ? jSONObject2.getString("popId") : null;
            if (string3 != null && string3.length() != 0 && (string2 = jSONObject.getString("popId")) != null && string2.length() != 0 && !string3.equals(jSONObject.getString("popId"))) {
                return EventStatus.FAIL;
            }
            JSONObject jSONObject3 = jSONObjectA.getJSONObject("dinamicParam");
            String string4 = jSONObject3 != null ? jSONObject3.getString("localPopId") : null;
            if (string4 != null && string4.length() != 0 && (string = jSONObject.getString("popId")) != null && string.length() != 0 && !string4.equals(jSONObject.getString("popId"))) {
                return EventStatus.FAIL;
            }
        }
        Result.constructor-impl(l.a);
        this.c.invoke(jSONObject.getString(DialogData.ActionBtn.ACTION_URL), jSONObject.getString("title"), jSONObject.getDouble("maxHeight"));
        return EventStatus.SUCCESS;
    }
}
