package android.taobao.windvane.jsbridge.api;

import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import com.alibaba.analytics.core.model.Log;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;
import q0.o;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class WVReporter extends WVApiPlugin {
    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public boolean execute(String str, String str2, WVCallBackContext wVCallBackContext) {
        if ("reportError".equals(str)) {
            reportError(wVCallBackContext, str2);
            return true;
        }
        if (!"reportDomLoad".equals(str)) {
            return false;
        }
        reportDomLoad(wVCallBackContext, str2);
        return true;
    }

    public synchronized void reportDomLoad(WVCallBackContext wVCallBackContext, String str) {
        try {
            try {
                JSONObject jSONObject = new JSONObject(str);
                String url = wVCallBackContext.getWebview().getUrl();
                long jOptLong = jSONObject.optLong(Log.FIELD_NAME_TIME, 0L);
                long jOptLong2 = jSONObject.optLong("firstByte", 0L);
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    if (next.startsWith("self_")) {
                        long jOptLong3 = jSONObject.optLong(next);
                        if (o.getPerformanceMonitor() != null) {
                            o.getPerformanceMonitor().didPageOccurSelfDefinedEvent(url, next.substring(5), jOptLong3);
                        }
                    }
                }
                if (o.getPerformanceMonitor() != null) {
                    o.getPerformanceMonitor().didPageDomLoadAtTime(url, jOptLong);
                    o.getPerformanceMonitor().didPageReceiveFirstByteAtTime(url, jOptLong2);
                }
                wVCallBackContext.success();
            } catch (JSONException e10) {
                e10.printStackTrace();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public synchronized void reportError(WVCallBackContext wVCallBackContext, String str) {
        try {
            try {
                JSONObject jSONObject = new JSONObject(str);
                String url = wVCallBackContext.getWebview().getUrl();
                if (o.getErrorMonitor() != null) {
                    o.getErrorMonitor().didOccurJSError(url, jSONObject.optString("msg"), jSONObject.optString("file"), jSONObject.optString("line"));
                }
                wVCallBackContext.success();
            } catch (JSONException e10) {
                e10.printStackTrace();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
