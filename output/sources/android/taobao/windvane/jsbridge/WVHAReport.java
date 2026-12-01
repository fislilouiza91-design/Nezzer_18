package android.taobao.windvane.jsbridge;

import android.text.TextUtils;
import com.taobao.tao.log.statistics.TLogEventConst;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class WVHAReport extends WVApiPlugin {
    private Map<String, Object> obtainMap(String str) {
        HashMap map = new HashMap();
        try {
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                map.put(next, jSONObject.get(next));
            }
        } catch (Throwable unused) {
        }
        return map;
    }

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public boolean execute(String str, String str2, WVCallBackContext wVCallBackContext) {
        if (TextUtils.equals(str, TLogEventConst.PARAM_UPLOAD_STAGE)) {
            try {
                JSONObject jSONObject = new JSONObject(str2);
                try {
                    o0.a.a(jSONObject.optString("stageName"), obtainMap(jSONObject.optString("stageValues")));
                } catch (Throwable unused) {
                }
                wVCallBackContext.success();
                return true;
            } catch (JSONException e12) {
                WVResult wVResult = new WVResult();
                wVResult.addData("msg", e12.getMessage());
                wVCallBackContext.error(wVResult);
                return true;
            }
        }
        if (!TextUtils.equals(str, "error")) {
            return false;
        }
        try {
            JSONObject jSONObject2 = new JSONObject(str2);
            String strOptString = jSONObject2.optString("errorCode");
            String strOptString2 = jSONObject2.optString("stageName");
            TextUtils.isEmpty(strOptString);
            try {
                o0.a.a(strOptString2, obtainMap(jSONObject2.optString("stageValues")));
            } catch (Throwable unused2) {
            }
            wVCallBackContext.success();
            return true;
        } catch (JSONException e13) {
            WVResult wVResult2 = new WVResult();
            wVResult2.addData("msg", e13.getMessage());
            wVCallBackContext.error(wVResult2);
            return true;
        }
    }
}
