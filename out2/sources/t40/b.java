package t40;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aehome.widget.aheevent.AHEHarnessHomeExpandCouponEventHandler;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b implements hg0.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final void a(@Nullable JSONObject jSONObject, @Nullable hg0.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "55786598")) {
            iSurgeon.surgeon$dispatch("55786598", new Object[]{this, jSONObject, cVar});
            return;
        }
        if (jSONObject == null) {
            return;
        }
        a.a.b();
        JSONObject jSONObject2 = jSONObject.getJSONObject(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS);
        if (jSONObject2 != null) {
            jSONObject2.put("isNeedShow", Boolean.FALSE);
        }
        cVar.onSuccess(jSONObject);
    }
}
