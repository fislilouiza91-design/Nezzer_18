package g60;

import com.ahe.android.hybridengine.AHERuntimeContext;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.taffy.bus.EventStatus;
import com.aliexpress.android.moduleaidetail.ui.AIProductDetailFragment$initUltronEventRegistrar$9;
import com.aliexpress.android.placeorder.types.DialogData;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class m extends me0.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final AIProductDetailFragment$initUltronEventRegistrar$9 c;

    public m(@NotNull AIProductDetailFragment$initUltronEventRegistrar$9 aIProductDetailFragment$initUltronEventRegistrar$9) {
        this.c = aIProductDetailFragment$initUltronEventRegistrar$9;
    }

    @NotNull
    public final EventStatus c(@Nullable me0.c cVar) {
        JSONObject jSONObject;
        Object objE;
        String string;
        String string2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "370458941")) {
            return (EventStatus) iSurgeon.surgeon$dispatch("370458941", new Object[]{this, cVar});
        }
        JSONObject jSONObjectA = a();
        if (jSONObjectA == null || (jSONObject = jSONObjectA.getJSONObject("params")) == null) {
            return EventStatus.FAIL;
        }
        if (cVar != null) {
            try {
                objE = cVar.e("runtimeContext");
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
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
        Result.constructor-impl(kotlin.l.a);
        invoke(jSONObject.getString(DialogData.ActionBtn.ACTION_URL), jSONObject.getString("title"), jSONObject.getDouble("maxHeight"));
        return EventStatus.SUCCESS;
    }
}
