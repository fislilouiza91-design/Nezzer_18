package t40;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aehome.widget.aheevent.AHEHarnessHomeExpandCouponEventHandler;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.service.utils.s;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c implements hg0.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final void a(@Nullable JSONObject jSONObject, @Nullable hg0.c cVar) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "572214077")) {
            iSurgeon.surgeon$dispatch("572214077", new Object[]{this, jSONObject, cVar});
            return;
        }
        if (jSONObject == null) {
            return;
        }
        JSONObject jSONObject2 = jSONObject.getJSONObject(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS);
        Object obj2 = InitSecurityBridge.BLANK_STRING;
        if (jSONObject2 != null && (obj = jSONObject2.get("tipMaxShowCount")) != null) {
            obj2 = obj;
        }
        int iIntValue = s.a(obj2.toString()) ? ((Integer) obj2).intValue() : 3;
        JSONObject jSONObject3 = jSONObject.getJSONObject(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS);
        if (jSONObject3 != null) {
            jSONObject3.put("isNeedShow", Boolean.valueOf(a.a.a(iIntValue)));
        }
        cVar.onSuccess(jSONObject);
    }
}
