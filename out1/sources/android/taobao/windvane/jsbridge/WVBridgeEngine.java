package android.taobao.windvane.jsbridge;

import android.os.Looper;
import android.taobao.windvane.extra.uc.m;
import android.taobao.windvane.webview.h;
import android.text.TextUtils;
import android.webkit.JavascriptInterface;
import c1.n;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import java.io.Serializable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class WVBridgeEngine implements Serializable {
    private static final String FAILURE_CALLBACK_PREFIX = "javascript:window.__windvane__&&window.__windvane__.onFailure&&window.__windvane__.onFailure";
    private static final String SUCCESS_CALLBACK_PREFIX = "javascript:window.__windvane__&&window.__windvane__.onSuccess&&window.__windvane__.onSuccess";
    public static final String WINDVANE_CORE_JS = "(function(f){try{if(f.__windvane__.nativeCall){var h=f.__windvane__||(f.__windvane__={});var c=\"wvapi:\"+(Math.floor(Math.random()*(1<<16))),a=0,b={},g=function(j){if(j&&typeof j==\"string\"){try{return JSON.parse(j)}catch(i){return{ret:\"HY_RESULT_PARSE_ERROR\"}}}else{return j||{}}};h.call=function(i,m,l,e,k){if(typeof l!=\"function\"){l=null}if(typeof e!=\"function\"){e=null}var j=c+(a++);b[j]={s:l,f:e,};if(k>0){b[j].t=setTimeout(function(){h.onFailure(j,{ret:\"HY_TIMEOUT\"})},k)}if(!m){m={}}if(typeof m!=\"string\"){m=JSON.stringify(m)}f.__windvane__.nativeCall(i,m,j,location.href)};h.find=function(i,j){var e=b[i]||{};if(e.t){clearTimeout(e.t);delete e.t}if(!j){delete b[i]}return e};h.onSuccess=function(j,e,k){var i=h.find(j,k).s;if(i){i(g(e))}};h.onFailure=function(j,e){var i=h.find(j,false).f;if(i){i(g(e))}}}}catch(d){}})(window);";
    private static final ExecutorService sExecutors = Executors.newFixedThreadPool(5);
    private h mWebview;

    public class a implements IExtJsApiSuccessCallBack {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f459a;

        /* JADX INFO: renamed from: android.taobao.windvane.jsbridge.WVBridgeEngine$a$a, reason: collision with other inner class name */
        public class RunnableC0005a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ String f461a;

            public RunnableC0005a(String str) {
                this.f461a = str;
            }

            @Override // java.lang.Runnable
            public final void run() {
                WVBridgeEngine.this.mWebview.evaluateJavascript(this.f461a);
            }
        }

        public class b implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ String f463a;

            public b(String str) {
                this.f463a = str;
            }

            @Override // java.lang.Runnable
            public final void run() {
                WVBridgeEngine.this.mWebview.evaluateJavascript(this.f463a);
            }
        }

        public a(String str) {
            this.f459a = str;
        }

        @Override // android.taobao.windvane.jsbridge.IJsApiSucceedCallBack
        public final void succeed(String str) {
            if (TextUtils.isEmpty(str)) {
                str = "{}";
            }
            WVBridgeEngine wVBridgeEngine = WVBridgeEngine.this;
            wVBridgeEngine.runOnUiThread(new b(wVBridgeEngine.getCallbackJs(true, this.f459a, wVBridgeEngine.formatJsonString(str))));
        }

        @Override // android.taobao.windvane.jsbridge.IExtJsApiSuccessCallBack
        public final void successAndKeepAlive(String str) {
            if (TextUtils.isEmpty(str)) {
                str = "{}";
            }
            WVBridgeEngine wVBridgeEngine = WVBridgeEngine.this;
            wVBridgeEngine.runOnUiThread(new RunnableC0005a(android.taobao.windvane.jsbridge.a.a(new StringBuilder("javascript:window.__windvane__&&window.__windvane__.onSuccess&&window.__windvane__.onSuccess('"), this.f459a, "','", wVBridgeEngine.formatJsonString(str), "', true);")));
        }
    }

    public class b implements IJsApiFailedCallBack {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f465a;

        public class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ String f467a;

            public a(String str) {
                this.f467a = str;
            }

            @Override // java.lang.Runnable
            public final void run() {
                WVBridgeEngine.this.mWebview.evaluateJavascript(this.f467a);
            }
        }

        public b(String str) {
            this.f465a = str;
        }

        @Override // android.taobao.windvane.jsbridge.IJsApiFailedCallBack
        public final void fail(String str) {
            if (TextUtils.isEmpty(str)) {
                str = "{}";
            }
            WVBridgeEngine wVBridgeEngine = WVBridgeEngine.this;
            wVBridgeEngine.runOnUiThread(new a(wVBridgeEngine.getCallbackJs(false, this.f465a, wVBridgeEngine.formatJsonString(str))));
        }
    }

    public class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ WVCallMethodContext f469a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f470b;

        public c(WVCallMethodContext wVCallMethodContext, String str) {
            this.f469a = wVCallMethodContext;
            this.f470b = str;
        }

        @Override // java.lang.Runnable
        public final void run() {
            WVJsBridge.getInstance().callMethod(this.f469a, this.f470b);
        }
    }

    public WVBridgeEngine(h hVar) {
        this.mWebview = hVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String formatJsonString(String str) {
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

    /* JADX INFO: Access modifiers changed from: private */
    public String getCallbackJs(boolean z10, String str, String str2) {
        return z10 ? m.a("javascript:window.__windvane__&&window.__windvane__.onSuccess&&window.__windvane__.onSuccess('", str, "','", str2, "');") : m.a("javascript:window.__windvane__&&window.__windvane__.onFailure&&window.__windvane__.onFailure('", str, "','", str2, "');");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void runOnUiThread(Runnable runnable) {
        try {
            if (Looper.getMainLooper() == Looper.myLooper()) {
                runnable.run();
                return;
            }
            h hVar = this.mWebview;
            if (hVar != null) {
                hVar.getView().post(runnable);
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    @JavascriptInterface
    @com.uc.webview.export.JavascriptInterface
    public void nativeCall(String str, String str2, String str3, String str4) {
        WVCallMethodContext wVCallMethodContext = new WVCallMethodContext();
        String[] strArrSplit = str.split("\\.");
        if (strArrSplit == null || strArrSplit.length != 2) {
            WVResult wVResult = new WVResult();
            wVResult.setResult(WVResult.NO_METHOD);
            new WVCallBackContext(this.mWebview, str3, CodeInputView.EMPTY_TEXT, CodeInputView.EMPTY_TEXT, null, null).error(wVResult);
            return;
        }
        wVCallMethodContext.objectName = strArrSplit[0];
        wVCallMethodContext.methodName = strArrSplit[1];
        wVCallMethodContext.webview = this.mWebview;
        wVCallMethodContext.token = str3;
        wVCallMethodContext.params = str2;
        if (TextUtils.isEmpty(str2)) {
            wVCallMethodContext.params = "{}";
        }
        n.f();
        wVCallMethodContext.succeedCallBack = new a(str3);
        wVCallMethodContext.failedCallBack = new b(str3);
        sExecutors.submit(new c(wVCallMethodContext, str4));
    }

    @JavascriptInterface
    @com.uc.webview.export.JavascriptInterface
    public String version() {
        n.g();
        return "8.5.0";
    }

    @JavascriptInterface
    @com.uc.webview.export.JavascriptInterface
    public String windVaneCoreJs() {
        return WINDVANE_CORE_JS;
    }
}
