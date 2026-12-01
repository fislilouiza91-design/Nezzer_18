package com.aliexpress.adc.bridge;

import android.os.Message;
import android.text.TextUtils;
import android.view.KeyEvent;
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
import com.uc.webview.export.AsyncJavascriptInterface;
import com.uc.webview.export.JavascriptInterface;
import com.uc.webview.export.extension.JSInterface;
import java.io.Serializable;
import jq.c;
import vp.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class JSBridgeV2 extends JSInterface implements Serializable {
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
            if (InstrumentAPI.support(iSurgeon, "243875276")) {
                iSurgeon.surgeon$dispatch("243875276", new Object[]{this, aDCErrorType, str});
                return;
            }
            ADCError aDCError = new ADCError(aDCErrorType, str, ErrorCode.ERROR_JS_RUNTIME_BRIDGE.getCode());
            JSBridgeV2 jSBridgeV2 = JSBridgeV2.this;
            jSBridgeV2.recordMonitor(aDCError);
            jSBridgeV2.evaluateJavaScriptOnTarget(android.taobao.windvane.jsbridge.a.a(new StringBuilder("javascript:typeof __pha_native_to_js__!=='undefined'&&__pha_native_to_js__('"), this.b, "', '", JSBridgeV2.formatJsonString(aDCError.toString()), "');"));
        }

        @Override // com.aliexpress.adc.bridge.handlers.b.a
        public final void onSuccess(@Nullable JSONObject jSONObject) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1393342005")) {
                iSurgeon.surgeon$dispatch("-1393342005", new Object[]{this, jSONObject});
            } else {
                if (d.a(this.a)) {
                    return;
                }
                JSBridgeV2.this.evaluateJavaScriptOnTarget(android.taobao.windvane.jsbridge.a.a(new StringBuilder("javascript:typeof __pha_native_to_js__!=='undefined'&&__pha_native_to_js__('"), this.b, "', null, '", JSBridgeV2.formatJsonString(jSONObject == null ? "{}" : jSONObject.toJSONString()), "');"));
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
            if (InstrumentAPI.support(iSurgeon, "1352690475")) {
                iSurgeon.surgeon$dispatch("1352690475", new Object[]{this, aDCErrorType, str});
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
            if (InstrumentAPI.support(iSurgeon, "-423760982")) {
                iSurgeon.surgeon$dispatch("-423760982", new Object[]{this, jSONObject});
                return;
            }
            com.aliexpress.adc.bridge.handlers.b.a aVar = this.a.e;
            if (aVar != null) {
                aVar.onSuccess(jSONObject);
            }
        }
    }

    public JSBridgeV2(@NonNull c cVar, @NonNull as.c cVar2) {
        this.mAppController = cVar;
        this.mPageView = cVar2;
        this.mTarget = cVar2.getWebview();
    }

    private void callMethod(@NonNull vp.g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2098425501")) {
            iSurgeon.surgeon$dispatch("2098425501", new Object[]{this, gVar});
            return;
        }
        if (gVar.a == null) {
            com.aliexpress.adc.utils.d.i(TAG, "target is disposed.");
            return;
        }
        if (this.mAppController.isDisposed()) {
            com.aliexpress.adc.utils.d.i(TAG, "AppController is disposed" + gVar.c);
        } else {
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
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void evaluateJavaScriptOnTarget(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1609321662")) {
            iSurgeon.surgeon$dispatch("-1609321662", new Object[]{this, str});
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
        if (InstrumentAPI.support(iSurgeon, "606610392")) {
            return (String) iSurgeon.surgeon$dispatch("606610392", new Object[]{str});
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

    public static JSONObject parseParamsToOptions(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1053308302")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("1053308302", new Object[]{str});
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

    /* JADX INFO: Access modifiers changed from: private */
    public void recordMonitor(ADCError aDCError) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1158252363")) {
            iSurgeon.surgeon$dispatch("1158252363", new Object[]{this, aDCError});
            return;
        }
        KeyEvent.Callback view = this.mPageView.getView();
        if (view instanceof g) {
            ((g) view).getWebviewMonitorInfo().b(aDCError);
        }
    }

    public void call(@NonNull vp.g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-744434916")) {
            iSurgeon.surgeon$dispatch("-744434916", new Object[]{this, gVar});
        } else {
            Message.obtain().obj = gVar;
        }
    }

    @AsyncJavascriptInterface
    @JavascriptInterface
    public void call(String str, String str2, String str3, String str4) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1207882120")) {
            iSurgeon.surgeon$dispatch("-1207882120", new Object[]{this, str, str2, str3, str4});
            return;
        }
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            vp.g gVar = new vp.g();
            JSONObject paramsToOptions = parseParamsToOptions(str4);
            gVar.b = str2;
            gVar.c = str3;
            gVar.a = this.mTarget;
            gVar.d = paramsToOptions;
            gVar.e = new a(str2, str);
            callMethod(gVar);
            return;
        }
        com.aliexpress.adc.utils.d.c(TAG, ": module or method is empty, refId = [" + str + "]");
        evaluateJavaScriptOnTarget(a0.b(new StringBuilder("javascript:typeof __pha_native_to_js__!=='undefined'&&__pha_native_to_js__('"), str, "', 'module or method is empty');"));
    }
}
