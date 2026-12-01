package com.taobao.zcache.api;

import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.jsbridge.WVResult;
import android.text.TextUtils;
import androidx.annotation.RestrictTo;
import com.taobao.message.orm_common.constant.OfficialTabModelKey;
import com.taobao.zcache.core.IZCacheCore;
import com.taobao.zcache.core.Tasks;
import com.taobao.zcache.core.ZCacheCoreManager;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class ZCacheAPI extends WVApiPlugin {
    private static IZCacheCore getCore(WVCallBackContext wVCallBackContext) {
        IZCacheCore iZCacheCoreCore = ZCacheCoreManager.core();
        if (iZCacheCoreCore != null) {
            return iZCacheCoreCore;
        }
        WVResult wVResult = new WVResult();
        wVResult.addData("message", ZCacheCoreManager.lastError().getMessage());
        wVCallBackContext.error(wVResult);
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:5:0x0006, code lost:
    
        r0 = r0.getUrl();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.lang.String getOrigin() {
        /*
            r4 = this;
            android.taobao.windvane.webview.h r0 = r4.mWebView
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            java.lang.String r0 = r0.getUrl()
            if (r0 != 0) goto Ld
            return r1
        Ld:
            java.net.URL r1 = new java.net.URL     // Catch: java.lang.Exception -> L29
            r1.<init>(r0)     // Catch: java.lang.Exception -> L29
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L29
            r2.<init>()     // Catch: java.lang.Exception -> L29
            java.lang.String r3 = r1.getHost()     // Catch: java.lang.Exception -> L29
            r2.append(r3)     // Catch: java.lang.Exception -> L29
            java.lang.String r1 = r1.getPath()     // Catch: java.lang.Exception -> L29
            r2.append(r1)     // Catch: java.lang.Exception -> L29
            java.lang.String r0 = r2.toString()     // Catch: java.lang.Exception -> L29
        L29:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.taobao.zcache.api.ZCacheAPI.getOrigin():java.lang.String");
    }

    public boolean execute(String str, String str2, final WVCallBackContext wVCallBackContext) {
        if (TextUtils.equals(str, "prefetch")) {
            final IZCacheCore core = getCore(wVCallBackContext);
            if (core == null) {
                return true;
            }
            final ArrayList arrayList = new ArrayList();
            try {
                Iterator<String> itKeys = new JSONObject(str2).keys();
                while (itKeys.hasNext()) {
                    arrayList.add(itKeys.next());
                }
            } catch (JSONException unused) {
            }
            final String origin = getOrigin();
            Tasks.executeGlobal(new Runnable() { // from class: com.taobao.zcache.api.ZCacheAPI.1
                @Override // java.lang.Runnable
                public void run() {
                    core.prefetch(arrayList, origin);
                    wVCallBackContext.success(new WVResult());
                }
            });
            return true;
        }
        if (!TextUtils.equals(str, "setPackMinVersion")) {
            return false;
        }
        final IZCacheCore core2 = getCore(wVCallBackContext);
        if (core2 == null) {
            return true;
        }
        try {
            JSONObject jSONObject = new JSONObject(str2);
            final String strOptString = jSONObject.optString(OfficialTabModelKey.NAME);
            final long jOptLong = jSONObject.optLong("seq");
            Tasks.executeGlobal(new Runnable() { // from class: com.taobao.zcache.api.ZCacheAPI.2
                @Override // java.lang.Runnable
                public void run() {
                    core2.setPackMinSeq(strOptString, jOptLong, "Bridge");
                    wVCallBackContext.success(new WVResult());
                }
            });
            return true;
        } catch (JSONException unused2) {
            WVResult wVResult = new WVResult();
            wVResult.addData("message", "invalid params");
            wVCallBackContext.error(wVResult);
            return true;
        }
    }
}
