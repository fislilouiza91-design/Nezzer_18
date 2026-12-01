package android.taobao.windvane.jsbridge;

import android.os.AsyncTask;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.taobao.windvane.extra.uc.i;
import android.taobao.windvane.webview.h;
import android.text.TextUtils;
import android.webkit.ValueCallback;
import c1.n;
import com.alibaba.fastjson.JSON;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import y.m;
import y.o;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class WVJsBridge implements Handler.Callback {
    public static final int CALL_ALIAS = 7;
    public static final int CALL_DESTROY = 8;
    public static final int CALL_EXECUTE = 0;
    public static final int CALL_METHOD = 1;
    public static final int CLOSED = 4;
    public static final int ERROR_EXECUTE = 6;
    public static final int NO_CLASS = 5;
    public static final int NO_METHOD = 2;
    public static final int NO_PERMISSION = 3;
    private static final String TAG = "WVJsBridge";
    public static boolean enableGetParamByJs = true;
    private static Handler mHandler;
    private static WVJsBridge mJsBridge;
    private boolean mSkipPreprocess;
    private boolean enabled = true;
    private boolean isInit = false;
    public ArrayList<WVCallMethodContext> mTailBridges = null;

    public class a implements ValueCallback<String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ WVCallMethodContext f473a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f474b;

        public a(WVCallMethodContext wVCallMethodContext, String str) {
            this.f473a = wVCallMethodContext;
            this.f474b = str;
        }

        @Override // android.webkit.ValueCallback
        public final void onReceiveValue(String str) {
            String string = str;
            if (string.startsWith("\"")) {
                string = JSON.parse(string).toString();
            }
            if (!TextUtils.isEmpty(string)) {
                this.f473a.params = string;
            }
            new android.taobao.windvane.jsbridge.b(this).execute(new Void[0]);
        }
    }

    public class b extends AsyncTask<Void, Integer, Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ WVCallMethodContext f476a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f477b;

        public b(WVCallMethodContext wVCallMethodContext, String str) {
            this.f476a = wVCallMethodContext;
            this.f477b = str;
        }

        @Override // android.os.AsyncTask
        public final Void doInBackground(Void[] voidArr) {
            WVJsBridge.this.callMethod(this.f476a, this.f477b);
            return null;
        }
    }

    private WVJsBridge() {
        mHandler = new Handler(Looper.getMainLooper(), this);
    }

    public static void aftercallMethod(WVCallMethodContext wVCallMethodContext, String str) {
        Map<String, String> originalPlugin = WVPluginManager.getOriginalPlugin(wVCallMethodContext.objectName, wVCallMethodContext.methodName);
        if (originalPlugin != null) {
            if (n.e()) {
                originalPlugin.get(WVPluginManager.KEY_NAME);
                originalPlugin.get(WVPluginManager.KEY_METHOD);
                n.f();
            }
            wVCallMethodContext.objectName = originalPlugin.get(WVPluginManager.KEY_NAME);
            wVCallMethodContext.methodName = originalPlugin.get(WVPluginManager.KEY_METHOD);
            startCall(7, wVCallMethodContext);
        }
        Object jsObject = wVCallMethodContext.webview.getJsObject(wVCallMethodContext.objectName);
        if (jsObject == null) {
            n.h();
            startCall(5, wVCallMethodContext);
            return;
        }
        if (jsObject instanceof WVApiPlugin) {
            wVCallMethodContext.classinstance = jsObject;
            startCall(0, wVCallMethodContext);
            return;
        }
        if (jsObject instanceof String) {
            n.g();
            startCall(8, wVCallMethodContext);
            return;
        }
        try {
            if (wVCallMethodContext.methodName != null) {
                Method method = jsObject.getClass().getMethod(wVCallMethodContext.methodName, Object.class, String.class);
                if (!method.isAnnotationPresent(WindVaneInterface.class)) {
                    n.h();
                    return;
                }
                wVCallMethodContext.classinstance = jsObject;
                wVCallMethodContext.method = method;
                startCall(1, wVCallMethodContext);
            }
        } catch (NoSuchMethodException unused) {
            n.g();
        }
    }

    public static synchronized WVJsBridge getInstance() {
        try {
            if (mJsBridge == null) {
                mJsBridge = new WVJsBridge();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return mJsBridge;
    }

    private WVCallMethodContext getRequest(String str) {
        if (str != null && str.startsWith("hybrid://")) {
            try {
                WVCallMethodContext wVCallMethodContext = new WVCallMethodContext();
                int iIndexOf = str.indexOf(58, 9);
                wVCallMethodContext.objectName = str.substring(9, iIndexOf);
                int iIndexOf2 = str.indexOf(47, iIndexOf);
                wVCallMethodContext.token = str.substring(iIndexOf + 1, iIndexOf2);
                int iIndexOf3 = str.indexOf(63, iIndexOf2);
                if (iIndexOf3 > 0) {
                    wVCallMethodContext.methodName = str.substring(iIndexOf2 + 1, iIndexOf3);
                    wVCallMethodContext.params = str.substring(iIndexOf3 + 1);
                } else {
                    wVCallMethodContext.methodName = str.substring(iIndexOf2 + 1);
                }
                if (wVCallMethodContext.objectName.length() > 0 && wVCallMethodContext.token.length() > 0 && wVCallMethodContext.methodName.length() > 0) {
                    return wVCallMethodContext;
                }
            } catch (StringIndexOutOfBoundsException unused) {
            }
        }
        return null;
    }

    public static void startCall(int i10, WVCallMethodContext wVCallMethodContext) {
        Message messageObtain = Message.obtain();
        messageObtain.what = i10;
        messageObtain.obj = wVCallMethodContext;
        mHandler.sendMessage(messageObtain);
    }

    public void callMethod(h hVar, String str) {
        callMethod(hVar, str, null, null);
    }

    public void destroy() {
        this.isInit = false;
    }

    public void exCallMethod(WVPluginEntryManager wVPluginEntryManager, WVCallMethodContext wVCallMethodContext, IJsApiFailedCallBack iJsApiFailedCallBack, IJsApiSucceedCallBack iJsApiSucceedCallBack) {
        if (wVCallMethodContext != null) {
            wVCallMethodContext.failedCallBack = iJsApiFailedCallBack;
            wVCallMethodContext.succeedCallBack = iJsApiSucceedCallBack;
            if (TextUtils.isEmpty(wVCallMethodContext.params)) {
                wVCallMethodContext.params = "{}";
            }
            n.f();
            String str = wVCallMethodContext.objectName;
            if (str != null) {
                Object entry = wVPluginEntryManager.getEntry(str);
                wVCallMethodContext.classinstance = entry;
                if (entry instanceof WVApiPlugin) {
                    startCall(0, wVCallMethodContext);
                } else {
                    startCall(2, wVCallMethodContext);
                }
            }
        }
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        List list;
        WVCallMethodContext wVCallMethodContext = (WVCallMethodContext) message.obj;
        if (wVCallMethodContext == null) {
            n.g();
            return false;
        }
        WVCallBackContext wVCallBackContext = new WVCallBackContext(wVCallMethodContext.webview, wVCallMethodContext.token, wVCallMethodContext.objectName, wVCallMethodContext.methodName, wVCallMethodContext.succeedCallBack, wVCallMethodContext.failedCallBack);
        Object obj = wVCallMethodContext.classinstance;
        if (obj != null) {
            wVCallBackContext.setInstancename(obj.getClass().getName());
        }
        if (m.f17023a) {
            ConcurrentHashMap concurrentHashMap = m.f17024b;
            if (concurrentHashMap.containsKey(wVCallMethodContext.objectName) && (list = (List) concurrentHashMap.get(wVCallMethodContext.objectName)) != null && list.contains(wVCallMethodContext.methodName)) {
                a1.b.b().a(new o(wVCallMethodContext));
            }
        }
        int i10 = message.what;
        String str = "{}";
        String url = CodeInputView.EMPTY_TEXT;
        switch (i10) {
            case 0:
                Object obj2 = wVCallMethodContext.classinstance;
                n.f();
                if (!((WVApiPlugin) obj2).executeSafe(wVCallMethodContext.methodName, TextUtils.isEmpty(wVCallMethodContext.params) ? "{}" : wVCallMethodContext.params, wVCallBackContext)) {
                    if (n.e()) {
                        n.h();
                    }
                    startCall(6, wVCallMethodContext);
                    return true;
                }
                try {
                    ConcurrentHashMap<String, Integer> concurrentHashMap2 = h.U;
                    String str2 = wVCallMethodContext.objectName + "." + wVCallMethodContext.methodName;
                    concurrentHashMap2.put(str2, concurrentHashMap2.containsKey(str2) ? Integer.valueOf(concurrentHashMap2.get(str2).intValue() + 1) : 1);
                    break;
                } catch (Exception unused) {
                }
                return true;
            case 1:
                Object obj3 = wVCallMethodContext.classinstance;
                try {
                    Method method = wVCallMethodContext.method;
                    if (!TextUtils.isEmpty(wVCallMethodContext.params)) {
                        str = wVCallMethodContext.params;
                    }
                    method.invoke(obj3, wVCallBackContext, str);
                    return true;
                } catch (Exception e10) {
                    Objects.toString(wVCallMethodContext.method);
                    e10.getMessage();
                    n.g();
                }
                break;
            case 2:
                WVResult wVResult = new WVResult();
                wVResult.setResult(WVResult.NO_METHOD);
                StringBuilder sb2 = new StringBuilder("No Method Error: method=[");
                sb2.append(wVCallMethodContext.objectName);
                sb2.append(".");
                sb2.append(wVCallMethodContext.methodName);
                sb2.append("],url=[");
                if (wVCallBackContext.getWebview() != null) {
                    url = wVCallBackContext.getWebview().getUrl();
                }
                sb2.append(url);
                sb2.append("]");
                wVResult.addData("msg", sb2.toString());
                wVCallBackContext.error(wVResult);
                return true;
            case 3:
                WVResult wVResult2 = new WVResult();
                wVResult2.setResult(WVResult.NO_PERMISSION);
                StringBuilder sb3 = new StringBuilder("method=[");
                sb3.append(wVCallMethodContext.objectName);
                sb3.append(".");
                sb3.append(wVCallMethodContext.methodName);
                sb3.append("],url=[");
                if (wVCallBackContext.getWebview() != null) {
                    url = wVCallBackContext.getWebview().getUrl();
                }
                sb3.append(url);
                sb3.append("]");
                wVResult2.addData("msg", sb3.toString());
                wVCallBackContext.error(wVResult2);
                return true;
            case 4:
                WVResult wVResult3 = new WVResult();
                wVResult3.setResult(WVResult.CLOSED);
                StringBuilder sb4 = new StringBuilder("method=[");
                sb4.append(wVCallMethodContext.objectName);
                sb4.append(".");
                sb4.append(wVCallMethodContext.methodName);
                sb4.append("],url=[");
                if (wVCallBackContext.getWebview() != null) {
                    url = wVCallBackContext.getWebview().getUrl();
                }
                sb4.append(url);
                sb4.append("]");
                wVResult3.addData("msg", sb4.toString());
                wVCallBackContext.error(wVResult3);
                return true;
            case 5:
                WVResult wVResult4 = new WVResult();
                wVResult4.setResult(WVResult.NO_METHOD);
                StringBuilder sb5 = new StringBuilder("No Class Error: method=[");
                sb5.append(wVCallMethodContext.objectName);
                sb5.append(".");
                sb5.append(wVCallMethodContext.methodName);
                sb5.append("],url=[");
                if (wVCallBackContext.getWebview() != null) {
                    url = wVCallBackContext.getWebview().getUrl();
                }
                sb5.append(url);
                sb5.append("]");
                wVResult4.addData("msg", sb5.toString());
                wVCallBackContext.error(wVResult4);
                return true;
            case 6:
                WVResult wVResult5 = new WVResult();
                wVResult5.setResult(WVResult.NO_METHOD);
                StringBuilder sb6 = new StringBuilder("Execute error:method=[");
                sb6.append(wVCallMethodContext.objectName);
                sb6.append(".");
                sb6.append(wVCallMethodContext.methodName);
                sb6.append("],url=[");
                if (wVCallBackContext.getWebview() != null) {
                    url = wVCallBackContext.getWebview().getUrl();
                }
                sb6.append(url);
                sb6.append("]");
                wVResult5.addData("msg", sb6.toString());
                wVCallBackContext.error(wVResult5);
                return true;
            case 7:
                WVResult wVResult6 = new WVResult();
                wVResult6.setResult("CALL_ALIAS");
                if (wVCallBackContext.getWebview() != null) {
                    url = wVCallBackContext.getWebview().getUrl();
                }
                wVResult6.addData("msg", url);
                wVResult6.setSuccess();
                wVCallBackContext.commitJsBridgeReturn(wVResult6);
                return true;
            case 8:
                WVResult wVResult7 = new WVResult();
                wVResult7.setResult(WVResult.FAIL);
                StringBuilder sb7 = new StringBuilder("Null Context Error:");
                if (wVCallBackContext.getWebview() != null) {
                    url = wVCallBackContext.getWebview().getUrl();
                }
                sb7.append(url);
                wVResult7.addData("msg", sb7.toString());
                wVCallBackContext.error(wVResult7);
                return true;
            default:
                return false;
        }
    }

    public synchronized void init() {
        this.isInit = true;
    }

    public void setEnabled(boolean z10) {
        this.enabled = z10;
    }

    public void skipPreprocess() {
        this.mSkipPreprocess = true;
    }

    public synchronized void tryToRunTailBridges() {
        try {
            ArrayList<WVCallMethodContext> arrayList = this.mTailBridges;
            if (arrayList != null) {
                for (WVCallMethodContext wVCallMethodContext : arrayList) {
                    aftercallMethod(wVCallMethodContext, CodeInputView.EMPTY_TEXT);
                    String str = wVCallMethodContext.objectName;
                    n.f();
                }
                this.mTailBridges.clear();
                this.mTailBridges = null;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    private void callMethod(h hVar, String str, IJsApiSucceedCallBack iJsApiSucceedCallBack, IJsApiFailedCallBack iJsApiFailedCallBack) {
        if (n.e()) {
            n.a();
        }
        if (!this.isInit) {
            n.h();
            return;
        }
        WVCallMethodContext request = getRequest(str);
        if (request == null) {
            n.h();
            return;
        }
        request.webview = hVar;
        if (iJsApiSucceedCallBack != null) {
            request.succeedCallBack = iJsApiSucceedCallBack;
        }
        if (iJsApiFailedCallBack != null) {
            request.failedCallBack = iJsApiFailedCallBack;
        }
        String url = hVar.getUrl();
        if (enableGetParamByJs) {
            try {
                JSON.parse(request.params);
            } catch (Throwable th2) {
                if (q0.o.getJsBridgeMonitor() != null) {
                    q0.o.getJsBridgeMonitor().commitParamParseError(url, th2.getMessage(), request.params, request.objectName + "." + request.methodName);
                }
                hVar.evaluateJavascript(i.b("javascript:window.WindVane&&window.WindVane.getParam(", request.token, ");"), new a(request, url));
                return;
            }
        }
        new b(request, url).execute(new Void[0]);
    }

    public void callMethod(WVCallMethodContext wVCallMethodContext, String str) {
        if (n.e()) {
            String str2 = wVCallMethodContext.objectName;
            n.a();
        }
        if (this.enabled && wVCallMethodContext.webview != null) {
            if (!this.mSkipPreprocess) {
                if (WVJsbridgeService.getPagePreprocessors() != null && !WVJsbridgeService.getPagePreprocessors().isEmpty()) {
                    for (WVJSAPIPageAuth wVJSAPIPageAuth : WVJsbridgeService.getPagePreprocessors()) {
                        if (wVJSAPIPageAuth.needAuth(wVCallMethodContext.webview)) {
                            if (wVJSAPIPageAuth.apiAuthCheck(str, wVCallMethodContext.objectName, wVCallMethodContext.methodName, wVCallMethodContext.params)) {
                                aftercallMethod(wVCallMethodContext, str);
                                return;
                            } else {
                                startCall(3, wVCallMethodContext);
                                return;
                            }
                        }
                    }
                }
                if (WVJsbridgeService.getJSBridgePreprocessors() != null && !WVJsbridgeService.getJSBridgePreprocessors().isEmpty()) {
                    Iterator<WVJSAPIAuthCheck> it = WVJsbridgeService.getJSBridgePreprocessors().iterator();
                    while (it.hasNext()) {
                        if (!it.next().apiAuthCheck(str, wVCallMethodContext.objectName, wVCallMethodContext.methodName, wVCallMethodContext.params)) {
                            n.h();
                            startCall(3, wVCallMethodContext);
                            return;
                        }
                    }
                }
                if (WVJsbridgeService.getJSBridgeayncPreprocessors() != null && !WVJsbridgeService.getJSBridgeayncPreprocessors().isEmpty()) {
                    Iterator<WVAsyncAuthCheck> it2 = WVJsbridgeService.getJSBridgeayncPreprocessors().iterator();
                    while (it2.hasNext()) {
                        if (it2.next().AsyncapiAuthCheck(str, wVCallMethodContext, new WVAsyncAuthCheckCallBackforJsBridge())) {
                            n.h();
                            return;
                        }
                    }
                }
            }
            aftercallMethod(wVCallMethodContext, str);
            return;
        }
        n.h();
        startCall(4, wVCallMethodContext);
    }
}
