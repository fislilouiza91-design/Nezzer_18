package android.taobao.windvane.jsbridge.api;

import android.net.Uri;
import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.jsbridge.WVResult;
import android.taobao.windvane.webview.h;
import android.text.TextUtils;
import c1.n;
import com.ahe.jscore.sdk.render.common.Constants;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.taobao.weaver.prefetch.GetPrefetchCallback;
import com.taobao.weaver.prefetch.PrefetchDataResponse;
import com.taobao.weaver.prefetch.WMLPrefetch;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class WVPrefetch extends WVApiPlugin {

    public class a implements GetPrefetchCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ WVCallBackContext f531a;

        public a(WVCallBackContext wVCallBackContext) {
            this.f531a = wVCallBackContext;
        }

        public final void onComplete(PrefetchDataResponse prefetchDataResponse) {
            WVCallBackContext wVCallBackContext = this.f531a;
            try {
                if (!TextUtils.isEmpty(prefetchDataResponse.jsonData)) {
                    wVCallBackContext.success(prefetchDataResponse.jsonData);
                    return;
                }
            } catch (Throwable unused) {
            }
            Map map = prefetchDataResponse.data;
            if (map instanceof JSONObject) {
                wVCallBackContext.success(((JSONObject) map).toJSONString());
            } else {
                wVCallBackContext.success(new JSONObject((Map<String, Object>) prefetchDataResponse.data).toJSONString());
            }
        }

        public final void onError(PrefetchDataResponse prefetchDataResponse) {
            WVResult wVResult = new WVResult();
            wVResult.addData("msg", prefetchDataResponse.performanceData.getStatus().getMsg());
            wVResult.addData("code", prefetchDataResponse.performanceData.getStatus().getCode());
            this.f531a.error(wVResult);
        }
    }

    private String getMatchingUrl(String str) {
        Uri uri = Uri.parse(str);
        return uri.getHost() + uri.getPath();
    }

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public boolean execute(String str, String str2, WVCallBackContext wVCallBackContext) {
        if ("getData".equals(str)) {
            getData(str2, wVCallBackContext);
            return true;
        }
        if (!"requestData".equals(str)) {
            return false;
        }
        requestData(str2, wVCallBackContext);
        return true;
    }

    public void getData(String str, WVCallBackContext wVCallBackContext) {
        try {
            JSONObject object = JSON.parseObject(str);
            h webview = wVCallBackContext.getWebview();
            if (webview == null) {
                WVResult wVResult = new WVResult();
                wVResult.addData("msg", "NO_WEBVIEW");
                wVCallBackContext.error(wVResult);
                return;
            }
            String string = object.getString("externalKey");
            String string2 = object.getString("url");
            if (TextUtils.isEmpty(string2)) {
                string2 = webview.getUrl();
            }
            String matchingUrl = getMatchingUrl(string2);
            if (!TextUtils.isEmpty(string)) {
                matchingUrl = matchingUrl + Constants.Prefix.COLOR_PREFIX + string;
            }
            n.a();
            WMLPrefetch.getInstance().getData(matchingUrl, new a(wVCallBackContext));
        } catch (Throwable th2) {
            th2.printStackTrace();
            WVResult wVResult2 = new WVResult();
            wVResult2.addData("msg", "exception");
            wVResult2.addData("code", "-1");
            wVCallBackContext.error(wVResult2);
        }
    }

    public void requestData(String str, WVCallBackContext wVCallBackContext) {
        try {
            JSONObject object = JSON.parseObject(str);
            String string = object.getString("url");
            if (TextUtils.isEmpty(string)) {
                wVCallBackContext.error(WVResult.RET_PARAM_ERR);
                return;
            }
            object.put("userAgent", (Object) this.mWebView.getUserAgentString());
            object.toJSONString();
            n.a();
            WMLPrefetch.getInstance().prefetchData(string, object);
        } catch (Throwable th2) {
            th2.printStackTrace();
            WVResult wVResult = new WVResult();
            wVResult.addData("msg", "exception");
            wVResult.addData("code", "-1");
            wVCallBackContext.error(wVResult);
        }
    }
}
