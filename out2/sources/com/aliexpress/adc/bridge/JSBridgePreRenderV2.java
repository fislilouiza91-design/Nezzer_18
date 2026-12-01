package com.aliexpress.adc.bridge;

import android.taobao.windvane.extra.uc.i;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import aq0.a0;
import as.g;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.bridge.api.PerformanceApi;
import com.aliexpress.adc.bridge.api.SnapshotApi;
import com.aliexpress.adc.bridge.error.ADCError;
import com.aliexpress.adc.bridge.error.ADCErrorType;
import com.aliexpress.adc.config.AdcConfigManager;
import com.aliexpress.adc.sdk.monitor.ErrorCode;
import com.aliexpress.adc.ssr.chunk.CacheItemType;
import com.aliexpress.android.aesearch.category.module.categorynav.d;
import com.uc.webview.export.AsyncJavascriptInterface;
import com.uc.webview.export.JavascriptInterface;
import com.uc.webview.export.extension.JSInterface;
import java.io.Serializable;
import java.util.List;
import jq.c;
import vp.f;
import vp.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class JSBridgePreRenderV2 extends JSInterface implements Serializable, f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final String NATIVE_TO_JS_CALLBACK_PREFIX = "javascript:typeof __pha_native_to_js__!=='undefined'&&__pha_native_to_js__";
    private static final String TAG = "[adc]";
    private c mAppController;
    private final List<h> mPendingList = d.b();
    private g mTarget;
    private final g webView;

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
            if (InstrumentAPI.support(iSurgeon, "1415375783")) {
                iSurgeon.surgeon$dispatch("1415375783", new Object[]{this, aDCErrorType, str});
            } else {
                JSBridgePreRenderV2.this.evaluateJavaScriptOnTarget(android.taobao.windvane.jsbridge.a.a(new StringBuilder("javascript:typeof __pha_native_to_js__!=='undefined'&&__pha_native_to_js__('"), this.b, "', '", JSBridgePreRenderV2.formatJsonString(new ADCError(aDCErrorType, str, ErrorCode.ERROR_JS_RUNTIME_BRIDGE.getCode()).toString()), "');"));
            }
        }

        @Override // com.aliexpress.adc.bridge.handlers.b.a
        public final void onSuccess(@Nullable JSONObject jSONObject) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "844545574")) {
                iSurgeon.surgeon$dispatch("844545574", new Object[]{this, jSONObject});
            } else {
                if (vp.d.a(this.a)) {
                    return;
                }
                JSBridgePreRenderV2.this.evaluateJavaScriptOnTarget(android.taobao.windvane.jsbridge.a.a(new StringBuilder("javascript:typeof __pha_native_to_js__!=='undefined'&&__pha_native_to_js__('"), this.b, "', null, '", JSBridgePreRenderV2.formatJsonString(jSONObject == null ? "{}" : jSONObject.toJSONString()), "');"));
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
            if (InstrumentAPI.support(iSurgeon, "-1770776314")) {
                iSurgeon.surgeon$dispatch("-1770776314", new Object[]{this, aDCErrorType, str});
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
            if (InstrumentAPI.support(iSurgeon, "1814126597")) {
                iSurgeon.surgeon$dispatch("1814126597", new Object[]{this, jSONObject});
                return;
            }
            com.aliexpress.adc.bridge.handlers.b.a aVar = this.a.e;
            if (aVar != null) {
                aVar.onSuccess(jSONObject);
            }
        }
    }

    public JSBridgePreRenderV2(g gVar) {
        this.webView = gVar;
    }

    private void callMethod(@NonNull vp.g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1953345698")) {
            iSurgeon.surgeon$dispatch("1953345698", new Object[]{this, gVar});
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
        if (InstrumentAPI.support(iSurgeon, "628565917")) {
            iSurgeon.surgeon$dispatch("628565917", new Object[]{this, str});
            return;
        }
        g gVar = this.mTarget;
        if (gVar != null) {
            gVar.evaluateJavaScript(str);
        }
    }

    private void executeCall(String str, @NonNull String str2, @NonNull String str3, String str4) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1028042102")) {
            iSurgeon.surgeon$dispatch("1028042102", new Object[]{this, str, str2, str3, str4});
            return;
        }
        vp.g gVar = new vp.g();
        JSONObject paramsToOptions = parseParamsToOptions(str4);
        com.aliexpress.adc.bridge.handlers.b.a callback = getCallback(str, str2);
        gVar.b = str2;
        gVar.c = str3;
        gVar.a = this.mTarget;
        gVar.d = paramsToOptions;
        gVar.e = callback;
        callMethod(gVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String formatJsonString(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1321542429")) {
            return (String) iSurgeon.surgeon$dispatch("1321542429", new Object[]{str});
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

    private com.aliexpress.adc.bridge.handlers.b.a getCallback(String str, @NonNull String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "889065267") ? (com.aliexpress.adc.bridge.handlers.b.a) iSurgeon.surgeon$dispatch("889065267", new Object[]{this, str, str2}) : new a(str2, str);
    }

    private static JSONObject parseParamsToOptions(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "433298985")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("433298985", new Object[]{str});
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

    private void processPreRenderStatus(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1359527905")) {
            iSurgeon.surgeon$dispatch("1359527905", new Object[]{this, str, str2});
            return;
        }
        try {
            if (PerformanceApi.NAME.equals(str) && PerformanceApi.METHOD_REPORT.equals(str2)) {
                g gVar = this.webView;
                if (gVar instanceof bs.b) {
                    bs.b bVar = (bs.b) gVar;
                    if (bVar.isPreRender()) {
                        com.aliexpress.adc.utils.d.p("JSBridgePreRenderV2 processPreRenderStatus success");
                        bVar.setPreRenderSuccess(true);
                    }
                }
            }
        } catch (Throwable th) {
            com.aliexpress.adc.utils.d.k(th);
        }
    }

    private boolean processSnapShotForPreRender(String str, String str2, String str3, String str4) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-710748534")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-710748534", new Object[]{this, str, str2, str3, str4})).booleanValue();
        }
        try {
            if (SnapshotApi.NAME.equals(str2) && SnapshotApi.METHOD_SAVE_DATA.equals(str3)) {
                g gVar = this.webView;
                if ((gVar instanceof bs.b) && ((bs.b) gVar).isPreRender()) {
                    SnapshotApi.saveSnapShot(parseParamsToOptions(str4), getCallback(str, str2), CacheItemType.TYPE_PRERENDER_SNP);
                    return true;
                }
            }
        } catch (Throwable th) {
            com.aliexpress.adc.utils.d.k(th);
        }
        return false;
    }

    @Override // vp.f
    public void bindAppController(c cVar, g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "246419548")) {
            iSurgeon.surgeon$dispatch("246419548", new Object[]{this, cVar, gVar});
            return;
        }
        this.mAppController = cVar;
        this.mTarget = gVar;
        if (enablePendingCallback()) {
            for (h hVar : this.mPendingList) {
                executeCall(hVar.d(), hVar.b(), hVar.a(), hVar.c());
            }
        }
    }

    @AsyncJavascriptInterface
    @JavascriptInterface
    public void call(String str, String str2, String str3, String str4) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1849980627")) {
            iSurgeon.surgeon$dispatch("1849980627", new Object[]{this, str, str2, str3, str4});
            return;
        }
        if (TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            com.aliexpress.adc.utils.d.i(TAG, "module or method is empty, refId = [" + str + "]");
            evaluateJavaScriptOnTarget(a0.b(new StringBuilder("javascript:typeof __pha_native_to_js__!=='undefined'&&__pha_native_to_js__('"), str, "', 'module or method is empty');"));
            return;
        }
        processPreRenderStatus(str2, str3);
        if (this.mAppController != null && this.mTarget != null) {
            executeCall(str, str2, str3, str4);
            return;
        }
        if (processSnapShotForPreRender(str, str2, str3, str4)) {
            com.aliexpress.adc.utils.d.e("JSBridgePreRenderV2 processSnapShotForPreRender success");
        } else if (enablePendingCallback()) {
            this.mPendingList.add(new h(str, str2, str3, str4));
        } else {
            this.webView.evaluateJavaScript(i.b("javascript:typeof __pha_native_to_js__!=='undefined'&&__pha_native_to_js__('", str, "', '{}');"), null);
        }
    }

    public boolean enablePendingCallback() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-862699764") ? ((Boolean) iSurgeon.surgeon$dispatch("-862699764", new Object[]{this})).booleanValue() : AdcConfigManager.a.e("enable_pending_execute_js_bridge", true);
    }
}
