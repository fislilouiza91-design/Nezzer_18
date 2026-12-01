package g60;

import android.text.TextUtils;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.taffy.bus.EventStatus;
import com.aliexpress.android.aesearch.category.module.ahe.CategoryAheDispatchEventHandler;
import com.aliexpress.android.moduleaidetail.ui.AIProductDetailFragment$initUltronEventRegistrar$7;
import java.util.HashMap;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class o extends me0.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final AIProductDetailFragment$initUltronEventRegistrar$7 c;

    public o(@NotNull AIProductDetailFragment$initUltronEventRegistrar$7 aIProductDetailFragment$initUltronEventRegistrar$7) {
        this.c = aIProductDetailFragment$initUltronEventRegistrar$7;
    }

    @NotNull
    public final EventStatus c(@Nullable me0.c cVar) {
        String string;
        AIProductDetailFragment$initUltronEventRegistrar$7 aIProductDetailFragment$initUltronEventRegistrar$7 = this.c;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1756351186")) {
            return (EventStatus) iSurgeon.surgeon$dispatch("1756351186", new Object[]{this, cVar});
        }
        try {
            JSONObject jSONObjectA = a();
            String str = null;
            JSONObject jSONObject = jSONObjectA != null ? jSONObjectA.getJSONObject("params") : null;
            Boolean bool = jSONObjectA != null ? jSONObjectA.getBoolean("kvMap") : null;
            boolean zBooleanValue = bool == null ? false : bool.booleanValue();
            if (jSONObjectA != null && (string = jSONObjectA.getString(CategoryAheDispatchEventHandler.KEY_EVENT_NAME)) != null) {
                str = string;
            } else if (cVar != null) {
                str = (String) cVar.e(CategoryAheDispatchEventHandler.KEY_EVENT_NAME);
            }
            if (str != null && str.length() != 0) {
                HashMap<String, String> mapD = d(jSONObject);
                aIProductDetailFragment$initUltronEventRegistrar$7.invoke(str, mapD, Boolean.valueOf(zBooleanValue));
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-683475675")) {
                    iSurgeon2.surgeon$dispatch("-683475675", new Object[]{this, str, mapD, Boolean.valueOf(zBooleanValue)});
                } else if (str.equals("EDG_Specifications")) {
                    aIProductDetailFragment$initUltronEventRegistrar$7.invoke("BDG_Specifications_Click", mapD, Boolean.valueOf(zBooleanValue));
                }
                return EventStatus.SUCCESS;
            }
            return EventStatus.IGNORE;
        } catch (Exception unused) {
            return EventStatus.FAIL;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final HashMap<String, String> d(JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-755419952")) {
            return (HashMap) iSurgeon.surgeon$dispatch("-755419952", new Object[]{this, jSONObject});
        }
        HashMap<String, String> map = new HashMap<>();
        if (jSONObject != null) {
            for (String str : jSONObject.keySet()) {
                if (!TextUtils.isEmpty(str)) {
                    Object obj = jSONObject.get(str);
                    if (obj instanceof String) {
                        kotlin.jvm.internal.i.e(str, "paramKey");
                        map.put(str, obj);
                    } else if (obj != null) {
                        kotlin.jvm.internal.i.e(str, "paramKey");
                        map.put(str, obj.toString());
                    }
                }
            }
        }
        return map;
    }
}
