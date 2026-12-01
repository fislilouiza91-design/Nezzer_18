package com.taobao.analysis.fulltrace;

import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.jsbridge.WVPluginManager;
import android.text.TextUtils;
import android.util.Pair;
import anet.channel.util.ALog;
import com.taobao.analysis.util.ThreadPoolExecutorFactory;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class NWFullTracePlugin extends WVApiPlugin {
    private static final String TAG = "analysis.NWFullTracePlugin";
    private static final String WV_COMMIT_MODULE_TRACE = "commitModuleTrace";
    private static final String WV_PLUGIN_NAME = "NWFullTracePlugin";

    public interface FullTraceJSParam {
        public static final String MODULE = "module";
        public static final String STAGES = "stages";
        public static final String TAG = "tag";
        public static final String TRACE_ID = "traceId";

        @Retention(RetentionPolicy.SOURCE)
        public @interface Definition {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void commitModuleTrace(String str, WVCallBackContext wVCallBackContext) {
        if (TextUtils.isEmpty(str)) {
            wVCallBackContext.error("params null.");
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            String string = jSONObject.getString(FullTraceJSParam.TRACE_ID);
            String string2 = jSONObject.getString("module");
            String strOptString = jSONObject.optString("tag");
            JSONObject jSONObject2 = jSONObject.getJSONObject(FullTraceJSParam.STAGES);
            HashMap map = new HashMap();
            Iterator<String> itKeys = jSONObject2.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                JSONArray jSONArray = jSONObject2.getJSONArray(next);
                map.put(next, new Pair(Long.valueOf(jSONArray.getLong(0)), Long.valueOf(jSONArray.getLong(1))));
            }
            FullTraceAnalysis.getInstance().commitModuleTrace(string, string2, strOptString, map);
            wVCallBackContext.success();
        } catch (JSONException e) {
            ALog.d(TAG, "[commitModuleTrace]json error", (String) null, e, new Object[0]);
            wVCallBackContext.error("JSON parse error.");
        } catch (Exception e2) {
            ALog.d(TAG, "[commitModuleTrace]error", (String) null, e2, new Object[0]);
            wVCallBackContext.error("commitModuleTrace error.");
        }
    }

    public static void register() {
        try {
            WVPluginManager.registerPlugin(WV_PLUGIN_NAME, NWFullTracePlugin.class);
        } catch (Throwable unused) {
            ALog.e(TAG, "[register]error", (String) null, new Object[0]);
        }
    }

    public boolean execute(String str, final String str2, final WVCallBackContext wVCallBackContext) {
        if (!WV_COMMIT_MODULE_TRACE.equals(str)) {
            return false;
        }
        ThreadPoolExecutorFactory.submitWVPluginTask(new Runnable() { // from class: com.taobao.analysis.fulltrace.NWFullTracePlugin.1
            @Override // java.lang.Runnable
            public void run() {
                NWFullTracePlugin.this.commitModuleTrace(str2, wVCallBackContext);
            }
        });
        return false;
    }
}
