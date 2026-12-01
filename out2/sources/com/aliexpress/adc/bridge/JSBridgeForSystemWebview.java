package com.aliexpress.adc.bridge;

import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.webkit.JavascriptInterface;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import aq0.a0;
import as.g;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.bridge.error.ADCError;
import com.aliexpress.adc.bridge.error.ADCErrorType;
import com.aliexpress.adc.sdk.monitor.ErrorCode;
import java.io.Serializable;
import jq.c;
import vp.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class JSBridgeForSystemWebview implements Handler.Callback, Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final String NATIVE_TO_JS_CALLBACK_PREFIX = "javascript:typeof __pha_native_to_js__!=='undefined'&&__pha_native_to_js__";
    private static final String TAG = "JSBridge";

    @NonNull
    private final c mAppController;
    private final as.c mPageView;
    private final g mTarget;

    public class a implements com.aliexpress.adc.bridge.handlers.b.a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ String a;
        public final /* synthetic */ String b;

        public a(String str, String str2) {
            this.a = str;
            this.b = str2;
        }

        @Override // com.aliexpress.adc.bridge.handlers.b.a
        public final void a(ADCErrorType aDCErrorType, @NonNull String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-854294169")) {
                iSurgeon.surgeon$dispatch("-854294169", new Object[]{this, aDCErrorType, str});
                return;
            }
            ADCError aDCError = new ADCError(aDCErrorType, str, ErrorCode.ERROR_JS_RUNTIME_BRIDGE.getCode());
            JSBridgeForSystemWebview jSBridgeForSystemWebview = JSBridgeForSystemWebview.this;
            jSBridgeForSystemWebview.recordMonitor(aDCError);
            jSBridgeForSystemWebview.evaluateJavaScriptOnTarget(android.taobao.windvane.jsbridge.a.a(new StringBuilder("javascript:typeof __pha_native_to_js__!=='undefined'&&__pha_native_to_js__('"), this.b, "', '", JSBridgeForSystemWebview.formatJsonString(aDCError.toString()), "');"));
        }

        @Override // com.aliexpress.adc.bridge.handlers.b.a
        public final void onSuccess(@Nullable JSONObject jSONObject) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1340390")) {
                iSurgeon.surgeon$dispatch("1340390", new Object[]{this, jSONObject});
            } else {
                if (d.a(this.a)) {
                    return;
                }
                JSBridgeForSystemWebview.this.evaluateJavaScriptOnTarget(android.taobao.windvane.jsbridge.a.a(new StringBuilder("javascript:typeof __pha_native_to_js__!=='undefined'&&__pha_native_to_js__('"), this.b, "', null, '", JSBridgeForSystemWebview.formatJsonString(jSONObject == null ? "{}" : jSONObject.toJSONString()), "');"));
            }
        }
    }

    public class b implements com.aliexpress.adc.bridge.handlers.b.a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ vp.g a;

        public b(vp.g gVar) {
            this.a = gVar;
        }

        @Override // com.aliexpress.adc.bridge.handlers.b.a
        public final void a(ADCErrorType aDCErrorType, @NonNull String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "254521030")) {
                iSurgeon.surgeon$dispatch("254521030", new Object[]{this, aDCErrorType, str});
                return;
            }
            com.aliexpress.adc.bridge.handlers.b.a aVar = this.a.e;
            if (aVar != null) {
                aVar.a(aDCErrorType, str);
            }
        }

        @Override // com.aliexpress.adc.bridge.handlers.b.a
        public final void onSuccess(@Nullable JSONObject jSONObject) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "970921413")) {
                iSurgeon.surgeon$dispatch("970921413", new Object[]{this, jSONObject});
                return;
            }
            com.aliexpress.adc.bridge.handlers.b.a aVar = this.a.e;
            if (aVar != null) {
                aVar.onSuccess(jSONObject);
            }
        }
    }

    public JSBridgeForSystemWebview(@NonNull c cVar, @NonNull as.c cVar2) {
        this.mAppController = cVar;
        this.mPageView = cVar2;
        this.mTarget = cVar2.getWebview();
    }

    private void callMethod(@NonNull vp.g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-278891806")) {
            iSurgeon.surgeon$dispatch("-278891806", new Object[]{this, gVar});
            return;
        }
        if (gVar.a == null) {
            com.aliexpress.adc.utils.d.i(TAG, "target is disposed.");
            return;
        }
        if (this.mAppController.isDisposed()) {
            com.aliexpress.adc.utils.d.i(TAG, "AppController is disposed.");
            return;
        }
        if (TextUtils.isEmpty(gVar.b) || TextUtils.isEmpty(gVar.c)) {
            com.aliexpress.adc.bridge.handlers.b.a aVar = gVar.e;
            if (aVar != null) {
                aVar.a(ADCErrorType.REFERENCE_ERROR, "CallMethod module/method failed");
                return;
            }
            return;
        }
        com.aliexpress.adc.bridge.handlers.b bVarI = ir.c.a().i();
        if (bVarI == null) {
            return;
        }
        bVarI.a(new b(gVar), this.mAppController, gVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void evaluateJavaScriptOnTarget(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-214639267")) {
            iSurgeon.surgeon$dispatch("-214639267", new Object[]{this, str});
            return;
        }
        g gVar = this.mTarget;
        if (gVar != null) {
            gVar.evaluateJavaScript(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String formatJsonString(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "537097565")) {
            return (String) iSurgeon.surgeon$dispatch("537097565", new Object[]{str});
        }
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
    public void recordMonitor(ADCError aDCError) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1478921808")) {
            iSurgeon.surgeon$dispatch("1478921808", new Object[]{this, aDCError});
            return;
        }
        KeyEvent.Callback view = this.mPageView.getView();
        if (view instanceof g) {
            ((g) view).getWebviewMonitorInfo().b(aDCError);
        }
    }

    @JavascriptInterface
    @com.uc.webview.export.JavascriptInterface
    public void call(String str, String str2, String str3, String str4) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-239391597")) {
            iSurgeon.surgeon$dispatch("-239391597", new Object[]{this, str, str2, str3, str4});
            return;
        }
        if (TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            com.aliexpress.adc.utils.d.c(TAG, ": module or method is empty, refId = [" + str + "]");
            evaluateJavaScriptOnTarget(a0.b(new StringBuilder("javascript:typeof __pha_native_to_js__!=='undefined'&&__pha_native_to_js__('"), str, "', 'module or method is empty');"));
            return;
        }
        vp.g gVar = new vp.g();
        JSONObject paramsToOptions = parseParamsToOptions(str4);
        gVar.b = str2;
        gVar.c = str3;
        gVar.a = this.mTarget;
        gVar.d = paramsToOptions;
        gVar.e = new a(str2, str);
        callMethod(gVar);
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1699570201")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1699570201", new Object[]{this, message})).booleanValue();
        }
        vp.g gVar = (vp.g) message.obj;
        if (gVar == null) {
            com.aliexpress.adc.utils.d.m(TAG, "JSBridgeContext is null, do nothing.");
            return false;
        }
        callMethod(gVar);
        return true;
    }

    public JSONObject parseParamsToOptions(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1391829993")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("1391829993", new Object[]{this, str});
        }
        if (TextUtils.isEmpty(str)) {
            return new JSONObject();
        }
        try {
            return JSON.parseObject(str);
        } catch (Exception unused) {
            return new JSONObject();
        }
    }
}
