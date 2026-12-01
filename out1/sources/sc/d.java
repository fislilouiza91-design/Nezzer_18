package sc;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.l;
import java.util.Map;
import java.util.Properties;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static void a(Properties properties, com.alibaba.aliexpress.gundam.ocean.netscene.e eVar) {
        Map<String, String> mapB;
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "840170362")) {
            iSurgeon.surgeon$dispatch("840170362", new Object[]{properties, eVar});
            return;
        }
        if (properties == null || eVar == null) {
            return;
        }
        try {
            com.alibaba.aliexpress.gundam.ocean.netscene.c cVar = eVar.rr.f7836a;
            if (cVar != null && (mapB = cVar.b()) != null && !mapB.isEmpty()) {
                if (!properties.containsKey("appId") && mapB.get("appId") != null && (str = mapB.get("appId")) != null && !str.isEmpty()) {
                    properties.put("appId", str);
                }
                String str2 = mapB.get("params");
                if (str2 == null || properties.containsKey("sceneId")) {
                    return;
                }
                JSONObject object = JSON.parseObject(str2);
                String string = object.getString("scenario");
                if (string != null && !string.isEmpty()) {
                    properties.put("sceneId", string);
                    return;
                }
                String string2 = object.getString("osf");
                if (string2 == null || string2.isEmpty()) {
                    return;
                }
                properties.put("sceneId", string2);
            }
        } catch (Throwable th2) {
            l.d("Network.GdmParamsUtil", th2, new Object[0]);
        }
    }
}
