package android.taobao.windvane.jsbridge.api;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.taobao.windvane.config.EnvEnum;
import android.taobao.windvane.jsbridge.IJsApiFailedCallBack;
import android.taobao.windvane.jsbridge.IJsApiSucceedCallBack;
import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.jsbridge.WVCallMethodContext;
import android.taobao.windvane.jsbridge.WVJsBridge;
import android.taobao.windvane.jsbridge.WVResult;
import android.taobao.windvane.webview.WVWebView;
import android.text.TextUtils;
import c1.e;
import c1.n;
import com.ahe.jscore.sdk.env.EnvManager;
import com.alibaba.aliexpresshd.home.splash.pojo.SplashScreen;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class WVBase extends WVApiPlugin {

    public class a implements IJsApiSucceedCallBack {
        @Override // android.taobao.windvane.jsbridge.IJsApiSucceedCallBack
        public final void succeed(String str) {
        }
    }

    public class b implements IJsApiFailedCallBack {
        @Override // android.taobao.windvane.jsbridge.IJsApiFailedCallBack
        public final void fail(String str) {
        }
    }

    private void copyToClipboard(WVCallBackContext wVCallBackContext, String str) {
        WVResult wVResult = new WVResult(WVResult.PARAM_ERR);
        if (!TextUtils.isEmpty(str)) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has("text")) {
                    String string = jSONObject.getString("text");
                    ((ClipboardManager) this.mWebView.getContext().getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText(string, string));
                    WVResult wVResult2 = new WVResult(WVResult.SUCCESS);
                    try {
                        wVCallBackContext.success(wVResult2);
                        return;
                    } catch (JSONException e10) {
                        e = e10;
                        wVResult = wVResult2;
                        e.printStackTrace();
                        wVResult.addData("msg", WVResult.PARAM_ERR);
                        wVCallBackContext.error(wVResult);
                    }
                }
            } catch (JSONException e11) {
                e = e11;
            }
        }
        wVResult.addData("msg", WVResult.PARAM_ERR);
        wVCallBackContext.error(wVResult);
    }

    @Deprecated(since = "8.124.0, 双端对齐不再使用")
    public void addTailJSBridge(WVCallBackContext wVCallBackContext, String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            String string = jSONObject.getString("className");
            String string2 = jSONObject.getString("handlerName");
            String string3 = jSONObject.getString("params");
            WVCallMethodContext wVCallMethodContext = new WVCallMethodContext();
            wVCallMethodContext.objectName = string;
            wVCallMethodContext.methodName = string2;
            wVCallMethodContext.params = string3;
            wVCallMethodContext.webview = this.mWebView;
            wVCallMethodContext.succeedCallBack = new a();
            wVCallMethodContext.failedCallBack = new b();
            if (WVJsBridge.getInstance().mTailBridges == null) {
                WVJsBridge.getInstance().mTailBridges = new ArrayList<>();
            }
            WVJsBridge.getInstance().mTailBridges.add(wVCallMethodContext);
            n.f();
        } catch (Exception unused) {
        }
    }

    public void commitUTEvent(WVCallBackContext wVCallBackContext, String str) {
        String[] strArr;
        boolean z10 = false;
        try {
            JSONObject jSONObject = new JSONObject(str);
            int i10 = jSONObject.getInt("eventId");
            String string = jSONObject.getString("arg1");
            String string2 = jSONObject.getString("arg2");
            String string3 = jSONObject.getString("arg3");
            JSONObject jSONObject2 = jSONObject.getJSONObject("args");
            if (jSONObject2 != null) {
                strArr = new String[jSONObject2.length()];
                Iterator<String> itKeys = jSONObject2.keys();
                int i11 = 0;
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    strArr[i11] = next + "=" + jSONObject2.getString(next);
                    i11++;
                }
            } else {
                strArr = null;
            }
            if (64403 == i10) {
                z10 = true;
                q0.b.commitEvent(i10, string, string2, string3, strArr);
            }
        } catch (JSONException unused) {
        }
        WVResult wVResult = new WVResult();
        if (!z10) {
            n.g();
            wVResult.setResult(WVResult.PARAM_ERR);
            wVCallBackContext.error(wVResult);
        } else {
            wVCallBackContext.success(wVResult);
            if (n.e()) {
                n.a();
            }
        }
    }

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public boolean execute(String str, String str2, WVCallBackContext wVCallBackContext) {
        if ("isWindVaneSDK".equals(str)) {
            isWindVaneSDK(wVCallBackContext, str2);
            return true;
        }
        if ("plusUT".equals(str)) {
            plusUT(wVCallBackContext, str2);
            return true;
        }
        if ("commitUTEvent".equals(str)) {
            commitUTEvent(wVCallBackContext, str2);
            return true;
        }
        if ("isInstall".equals(str)) {
            isInstall(wVCallBackContext, str2);
            return true;
        }
        if ("isAppsInstalled".equals(str)) {
            isAppsInstalled(wVCallBackContext, str2);
            return true;
        }
        if ("copyToClipboard".equals(str)) {
            copyToClipboard(wVCallBackContext, str2);
            return true;
        }
        if (!"addTailJSBridge".equals(str)) {
            return false;
        }
        addTailJSBridge(wVCallBackContext, str2);
        return true;
    }

    public void isAppsInstalled(WVCallBackContext wVCallBackContext, String str) {
        PackageInfo packageInfo;
        try {
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> itKeys = jSONObject.keys();
            WVResult wVResult = new WVResult();
            PackageManager packageManager = this.mWebView.getContext().getPackageManager();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                try {
                    try {
                        packageInfo = packageManager.getPackageInfo(jSONObject.getJSONObject(next).optString("android"), 0);
                    } catch (Exception unused) {
                        packageInfo = null;
                    }
                    wVResult.addData(next, packageInfo == null ? SplashScreen.track.spmD : "1");
                } catch (JSONException e10) {
                    e10.printStackTrace();
                    wVResult.addData(next, SplashScreen.track.spmD);
                }
            }
            wVResult.setSuccess();
            wVCallBackContext.success(wVResult);
        } catch (JSONException e11) {
            e11.printStackTrace();
            wVCallBackContext.error();
        }
    }

    public void isInstall(WVCallBackContext wVCallBackContext, String str) {
        String string;
        try {
            string = new JSONObject(str).getString("android");
        } catch (JSONException unused) {
            n.g();
            string = null;
        }
        WVResult wVResult = new WVResult();
        Context context = this.mWebView.getContext();
        boolean z10 = false;
        if (context != null && !TextUtils.isEmpty(string)) {
            try {
                PackageManager packageManager = context.getPackageManager();
                if (packageManager != null && packageManager.getPackageInfo(string, 0) != null) {
                    z10 = true;
                }
            } catch (PackageManager.NameNotFoundException e10) {
                e10.printStackTrace();
            }
        }
        if (n.e()) {
            n.a();
        }
        if (z10) {
            wVCallBackContext.success(wVResult);
        } else {
            wVCallBackContext.error(wVResult);
        }
    }

    public void isWindVaneSDK(WVCallBackContext wVCallBackContext, String str) {
        String str2;
        WVResult wVResult = new WVResult();
        wVResult.addData("os", "android");
        wVResult.addData("version", "8.5.0");
        wVResult.addData("debug", Boolean.valueOf(e.a()));
        if (n.e()) {
            n.a();
        }
        if (EnvEnum.DAILY.equals(y.a.f16947l)) {
            str2 = "daily";
        } else {
            str2 = EnvEnum.PRE.equals(y.a.f16947l) ? "pre" : "release";
        }
        wVResult.addData(EnvManager.ENV, str2);
        wVResult.addData("container", this.mWebView instanceof WVWebView ? "WVWebView" : "WVUCWebView");
        wVCallBackContext.success(wVResult);
    }

    public void plusUT(WVCallBackContext wVCallBackContext, String str) {
        JSONObject jSONObject;
        boolean z10 = false;
        try {
            JSONObject jSONObject2 = new JSONObject(str);
            int i10 = jSONObject2.getInt("eid");
            String string = jSONObject2.getString("a1");
            String string2 = jSONObject2.getString("a2");
            String string3 = jSONObject2.getString("a3");
            String[] strArr = new String[0];
            if (jSONObject2.has("args") && (jSONObject = jSONObject2.getJSONObject("args")) != null) {
                strArr = new String[jSONObject.length()];
                Iterator<String> itKeys = jSONObject.keys();
                int i11 = 0;
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    strArr[i11] = next + "=" + jSONObject.getString(next);
                    i11++;
                }
            }
            if ((i10 >= 9100 && i10 < 9200) || i10 == 19999) {
                z10 = true;
                q0.b.commitEvent(i10, string, string2, string3, strArr);
            }
        } catch (JSONException unused) {
        }
        WVResult wVResult = new WVResult();
        if (!z10) {
            n.g();
            wVResult.setResult(WVResult.PARAM_ERR);
            wVCallBackContext.error(wVResult);
        } else {
            wVCallBackContext.success(wVResult);
            if (n.e()) {
                n.a();
            }
        }
    }
}
