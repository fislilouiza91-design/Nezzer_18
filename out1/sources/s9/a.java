package s9;

import com.alibaba.aliexpress.android.search.core.p4p.ProductTag;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.aepageflash.PageFlashCenter;
import com.aliexpress.service.config.IAppConfig;
import y51.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static boolean a(JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1702068578")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1702068578", new Object[]{jSONObject})).booleanValue();
        }
        if (jSONObject != null) {
            try {
                JSONObject jSONObject2 = (JSONObject) jSONObject.get("model");
                if (jSONObject2 != null && jSONObject2.containsKey("trace")) {
                    JSONObject jSONObject3 = jSONObject2.getJSONObject("trace");
                    if (jSONObject3.containsKey("utLogMap")) {
                        return "1".equals(jSONObject3.getJSONObject("utLogMap").getString("is_detail_next"));
                    }
                }
            } catch (Exception unused) {
            }
        }
        return false;
    }

    public static void b(JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "775124981")) {
            iSurgeon.surgeon$dispatch("775124981", new Object[]{jSONObject, "S-UltronDetail"});
            return;
        }
        try {
            if (a(jSONObject)) {
                PageFlashCenter.a aVar = PageFlashCenter.j;
                if (aVar.a().e("S-UltronDetail")) {
                    c(jSONObject);
                    aVar.a().q(jSONObject, "S-UltronDetail");
                }
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public static void c(JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-434601844")) {
            iSurgeon.surgeon$dispatch("-434601844", new Object[]{jSONObject});
            return;
        }
        IAppConfig iAppConfigA = c.b().a();
        if (iAppConfigA == null || !iAppConfigA.isDebug()) {
            return;
        }
        try {
            JSONObject jSONObject2 = (JSONObject) jSONObject.get("model");
            if (jSONObject2 == null || !jSONObject2.containsKey(ProductTag.TAG_IMAGE)) {
                return;
            }
            JSONObject jSONObject3 = jSONObject2.getJSONObject(ProductTag.TAG_IMAGE);
            if (jSONObject3.containsKey("imgUrl")) {
                jSONObject3.getString("imgUrl");
            }
        } catch (Exception unused) {
        }
    }
}
