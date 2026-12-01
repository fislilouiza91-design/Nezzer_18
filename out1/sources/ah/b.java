package ah;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static String a(String str) {
        JSONObject jSONObject;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-420369309")) {
            return (String) iSurgeon.surgeon$dispatch("-420369309", new Object[]{str});
        }
        try {
            JSONObject object = JSON.parseObject(str);
            if (object != null && object.size() == 1 && object.containsKey("title")) {
                return "onlyTitle";
            }
            if (object == null || !object.containsKey("exts") || (jSONObject = object.getJSONObject("exts")) == null) {
                return "invalid";
            }
            return (jSONObject.containsKey("msgBoxType") && "1".equals(jSONObject.getString("msgBoxType"))) ? "system" : "im";
        } catch (Throwable th2) {
            eu0.i.b("MiscUtil_getDataType", th2);
            com.aliexpress.service.utils.l.d("module-push.MiscUtil", th2, new Object[0]);
            return "invalid";
        }
    }
}
