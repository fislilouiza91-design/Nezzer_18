package com.aliexpress.adc.bridge;

import android.text.TextUtils;
import android.webkit.JavascriptInterface;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import aq0.a0;
import as.g;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.bridge.api.PerformanceApi;
import com.aliexpress.adc.bridge.error.ADCError;
import com.aliexpress.adc.bridge.error.ADCErrorType;
import com.aliexpress.adc.sdk.monitor.ErrorCode;
import com.aliexpress.android.aesearch.category.module.categorynav.d;
import java.io.Serializable;
import java.util.List;
import jq.c;
import vp.f;
import vp.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class JSBridgePreRender implements Serializable, f {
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
            if (InstrumentAPI.support(iSurgeon, "1319351555")) {
                iSurgeon.surgeon$dispatch("1319351555", new Object[]{this, aDCErrorType, str});
            } else {
                JSBridgePreRender.this.evaluateJavaScriptOnTarget(android.taobao.windvane.jsbridge.a.a(new StringBuilder("javascript:typeof __pha_native_to_js__!=='undefined'&&__pha_native_to_js__('"), this.b, "', '", JSBridgePreRender.formatJsonString(new ADCError(aDCErrorType, str, ErrorCode.ERROR_JS_RUNTIME_BRIDGE.getCode()).toString()), "');"));
            }
        }

        @Override // com.aliexpress.adc.bridge.handlers.b.a
        public final void onSuccess(@Nullable JSONObject jSONObject) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1257903742")) {
                iSurgeon.surgeon$dispatch("-1257903742", new Object[]{this, jSONObject});
            } else {
                if (vp.d.a(this.a)) {
                    return;
                }
                JSBridgePreRender.this.evaluateJavaScriptOnTarget(android.taobao.windvane.jsbridge.a.a(new StringBuilder("javascript:typeof __pha_native_to_js__!=='undefined'&&__pha_native_to_js__('"), this.b, "', null, '", JSBridgePreRender.formatJsonString(jSONObject == null ? "{}" : jSONObject.toJSONString()), "');"));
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
            if (InstrumentAPI.support(iSurgeon, "-1866800542")) {
                iSurgeon.surgeon$dispatch("-1866800542", new Object[]{this, aDCErrorType, str});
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
            if (InstrumentAPI.support(iSurgeon, "-288322719")) {
                iSurgeon.surgeon$dispatch("-288322719", new Object[]{this, jSONObject});
                return;
            }
            com.aliexpress.adc.bridge.handlers.b.a aVar = this.a.e;
            if (aVar != null) {
                aVar.onSuccess(jSONObject);
            }
        }
    }

    public JSBridgePreRender(g gVar) {
        this.webView = gVar;
    }

    private void callMethod(@NonNull vp.g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1492939578")) {
            iSurgeon.surgeon$dispatch("-1492939578", new Object[]{this, gVar});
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
        if (InstrumentAPI.support(iSurgeon, "-1473883399")) {
            iSurgeon.surgeon$dispatch("-1473883399", new Object[]{this, str});
            return;
        }
        g gVar = this.mTarget;
        if (gVar != null) {
            gVar.evaluateJavaScript(str);
        }
    }

    private void executeCall(String str, @NonNull String str2, @NonNull String str3, String str4) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2045751962")) {
            iSurgeon.surgeon$dispatch("2045751962", new Object[]{this, str, str2, str3, str4});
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

    /* JADX INFO: Access modifiers changed from: private */
    public static String formatJsonString(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1621866561")) {
            return (String) iSurgeon.surgeon$dispatch("1621866561", new Object[]{str});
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

    private static JSONObject parseParamsToOptions(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-961212795")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("-961212795", new Object[]{str});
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

    private void processPreRenderStatus(String str, String str2, String str3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "4640455")) {
            iSurgeon.surgeon$dispatch("4640455", new Object[]{this, str, str2, str3});
            return;
        }
        try {
            if (PerformanceApi.NAME.equals(str) && PerformanceApi.METHOD_REPORT.equals(str2) && !TextUtils.isEmpty(str3) && str3.contains(PerformanceApi.KEY_CLIENT_CHUNK3_RENDER_END)) {
                g gVar = this.webView;
                if (gVar instanceof bs.b) {
                    bs.b bVar = (bs.b) gVar;
                    if (bVar.isPreRender()) {
                        com.aliexpress.adc.utils.d.p("preRender success");
                        bVar.setPreRenderSuccess(true);
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    @Override // vp.f
    public void bindAppController(c cVar, g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-577707392")) {
            iSurgeon.surgeon$dispatch("-577707392", new Object[]{this, cVar, gVar});
            return;
        }
        this.mAppController = cVar;
        this.mTarget = gVar;
        for (h hVar : this.mPendingList) {
            executeCall(hVar.d(), hVar.b(), hVar.a(), hVar.c());
        }
    }

    @JavascriptInterface
    @com.uc.webview.export.JavascriptInterface
    public void call(String str, String str2, String str3, String str4) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-351325649")) {
            iSurgeon.surgeon$dispatch("-351325649", new Object[]{this, str, str2, str3, str4});
            return;
        }
        if (TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            com.aliexpress.adc.utils.d.i(TAG, "module or method is empty, refId = [" + str + "]");
            evaluateJavaScriptOnTarget(a0.b(new StringBuilder("javascript:typeof __pha_native_to_js__!=='undefined'&&__pha_native_to_js__('"), str, "', 'module or method is empty');"));
            return;
        }
        processPreRenderStatus(str2, str3, str4);
        if (this.mAppController == null || this.mTarget == null) {
            this.mPendingList.add(new h(str, str2, str3, str4));
        } else {
            executeCall(str, str2, str3, str4);
        }
    }
}
