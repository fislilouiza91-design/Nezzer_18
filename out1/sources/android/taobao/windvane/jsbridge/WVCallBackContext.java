package android.taobao.windvane.jsbridge;

import android.os.Looper;
import android.taobao.windvane.extra.uc.i;
import android.taobao.windvane.webview.h;
import android.text.TextUtils;
import c1.e;
import c1.n;
import com.ahe.android.hybridengine.expression.ExepressionEvaluation.AHEDataParserDeviceLevel;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import org.json.JSONException;
import org.json.JSONObject;
import q0.o;
import z0.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class WVCallBackContext {
    private static final String TAG = "WVCallBackContext";
    private IJsApiFailedCallBack failedCallBack;
    private String instancename;
    private String methodname;
    private String objectname;
    private IJsApiSucceedCallBack succeedCallBack;
    private String token;
    private h webview;
    private boolean mNotiNavtive = false;
    private String mAction = null;

    public static class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ h f471a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f472b;

        public a(h hVar, String str) {
            this.f471a = hVar;
            this.f472b = str;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f471a.evaluateJavascript(this.f472b);
        }
    }

    public WVCallBackContext(h hVar) {
        this.webview = hVar;
    }

    private static void callback(h hVar, String str, String str2) {
        if (n.e() && e.c() && !TextUtils.isEmpty(str2)) {
            try {
                new JSONObject(str2);
            } catch (JSONException unused) {
                n.g();
            }
        }
        if (TextUtils.isEmpty(str2)) {
            str2 = "{}";
        }
        try {
            try {
                runOnUiThread(hVar, new a(hVar, String.format(str, formatJsonString(str2))));
            } catch (Exception e10) {
                e10.getMessage();
                n.h();
            }
        } catch (Exception e11) {
            e11.getMessage();
            n.g();
        }
    }

    private static String formatJsonString(String str) {
        if (str.contains("\u2028")) {
            try {
                str = str.replace("\u2028", "\\u2028");
            } catch (Exception unused) {
            }
        }
        if (str.contains("\u2029")) {
            try {
                str = str.replace("\u2029", "\\u2029");
            } catch (Exception unused2) {
            }
        }
        return str.replace("\\", "\\\\").replace("'", "\\'");
    }

    private static void runOnUiThread(h hVar, Runnable runnable) {
        if (hVar == null || hVar.getView() == null) {
            return;
        }
        if (Looper.myLooper() == Looper.getMainLooper()) {
            runnable.run();
            return;
        }
        try {
            hVar._post(runnable);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    public void commitJsBridgeReturn(WVResult wVResult) {
        try {
            String str = CodeInputView.EMPTY_TEXT + this.objectname + "." + this.methodname;
            String str2 = this.instancename;
            String str3 = wVResult.get("ret", "HY_FAILED_EMPTY");
            String str4 = wVResult.get("msg", CodeInputView.EMPTY_TEXT);
            h hVar = this.webview;
            o.getJsBridgeMonitor().onJsBridgeReturn(str, str2, str3, str4, hVar == null ? AHEDataParserDeviceLevel.PARAM_LEVEL_UNKNOWN : hVar.getUrl());
        } catch (Throwable unused) {
        }
    }

    public void error() {
        error("{}");
    }

    public void fireEvent(String str, String str2) {
        n.a();
        d.c().e(3013, null, null, this.mAction, str, str2);
        callback(this.webview, i.b("window.WindVane && window.WindVane.fireEvent('", str, "', '%s', null);"), str2);
    }

    public String getToken() {
        return this.token;
    }

    public h getWebview() {
        return this.webview;
    }

    public void setInstancename(String str) {
        this.instancename = str;
    }

    public void setNeedfireNativeEvent(String str, boolean z10) {
        this.mAction = str;
        this.mNotiNavtive = z10;
        n.g();
    }

    public void setToken(String str) {
        this.token = str;
    }

    public void setWebview(h hVar) {
        this.webview = hVar;
    }

    public void success() {
        success(WVResult.RET_SUCCESS);
    }

    public void successAndKeepAlive(String str) {
        n.a();
        IJsApiSucceedCallBack iJsApiSucceedCallBack = this.succeedCallBack;
        if (iJsApiSucceedCallBack == null || !(iJsApiSucceedCallBack instanceof IExtJsApiSuccessCallBack)) {
            callback(this.webview, i.b("javascript:window.WindVane&&window.WindVane.onSuccess('", this.token, "','%s', true);"), str);
        } else {
            ((IExtJsApiSuccessCallBack) iJsApiSucceedCallBack).successAndKeepAlive(str);
        }
    }

    public void error(WVResult wVResult) {
        if (wVResult != null) {
            error(wVResult.toJsonString());
            commitJsBridgeReturn(wVResult);
        }
    }

    public void success(WVResult wVResult) {
        if (wVResult != null) {
            wVResult.setSuccess();
            success(wVResult.toJsonString());
            commitJsBridgeReturn(wVResult);
        }
    }

    public WVCallBackContext(h hVar, String str, String str2, String str3) {
        this.webview = hVar;
        this.token = str;
        this.objectname = str2;
        this.methodname = str3;
    }

    public void error(String str) {
        n.a();
        IJsApiFailedCallBack iJsApiFailedCallBack = this.failedCallBack;
        if (iJsApiFailedCallBack != null) {
            iJsApiFailedCallBack.fail(str);
            return;
        }
        if (this.mNotiNavtive) {
            d.c().e(3012, null, this.webview.getUrl(), this.mAction, str);
            this.mNotiNavtive = false;
            this.mAction = null;
        }
        callback(this.webview, i.b("javascript:window.WindVane&&window.WindVane.onFailure(", this.token, ",'%s');"), str);
    }

    public void success(String str) {
        n.a();
        IJsApiSucceedCallBack iJsApiSucceedCallBack = this.succeedCallBack;
        if (iJsApiSucceedCallBack != null) {
            iJsApiSucceedCallBack.succeed(str);
            return;
        }
        if (this.mNotiNavtive) {
            d.c().e(3011, null, this.webview.getUrl(), this.mAction, str);
            this.mNotiNavtive = false;
            this.mAction = null;
        }
        callback(this.webview, i.b("javascript:window.WindVane&&window.WindVane.onSuccess(", this.token, ",'%s');"), str);
    }

    public WVCallBackContext(h hVar, String str, String str2, String str3, IJsApiSucceedCallBack iJsApiSucceedCallBack, IJsApiFailedCallBack iJsApiFailedCallBack) {
        this.webview = hVar;
        this.token = str;
        this.objectname = str2;
        this.methodname = str3;
        this.failedCallBack = iJsApiFailedCallBack;
        this.succeedCallBack = iJsApiSucceedCallBack;
    }

    public static void fireEvent(h hVar, String str, String str2) {
        n.a();
        d.c().e(3013, null, str, str2);
        callback(hVar, i.b("window.WindVane && window.WindVane.fireEvent('", str, "', '%s', null);"), str2);
    }

    public void fireEvent(String str) {
        fireEvent(str, "{}");
    }
}
