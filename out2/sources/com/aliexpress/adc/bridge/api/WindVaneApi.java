package com.aliexpress.adc.bridge.api;

import android.taobao.windvane.extra.uc.WVUCWebView;
import android.taobao.windvane.jsbridge.WVCallMethodContext;
import android.taobao.windvane.jsbridge.WVJsBridge;
import android.taobao.windvane.jsbridge.WVPluginEntryManager;
import android.taobao.windvane.webview.h;
import android.text.TextUtils;
import android.view.View;
import as.g;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.bridge.AdcApi;
import com.aliexpress.adc.bridge.error.ADCErrorType;
import com.aliexpress.adc.bridge.handlers.AbstractBridgeHandler;
import com.aliexpress.adc.bridge.handlers.b;
import com.aliexpress.adc.utils.d;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import com.aliexpress.module.cart.anc.biz.f;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u0000 \u000f2\u00020\u0001:\u0001\u0010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0014¢\u0006\u0004\b\u000b\u0010\u0003J\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0011"}, d2 = {"Lcom/aliexpress/adc/bridge/api/WindVaneApi;", "Lcom/aliexpress/adc/bridge/handlers/AbstractBridgeHandler;", "<init>", "()V", "Lcom/alibaba/fastjson/JSONObject;", "params", "Lcom/aliexpress/adc/bridge/handlers/b$a;", "callback", "Lkotlin/l;", "call", "(Lcom/alibaba/fastjson/JSONObject;Lcom/aliexpress/adc/bridge/handlers/b$a;)V", "onDestroy", InitSecurityBridge.BLANK_STRING, "runMainThread", "()Z", "Companion", "a", "adc-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class WindVaneApi extends AbstractBridgeHandler {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    public static final String NAME = "windvane";

    @NotNull
    private static final String TAG = "WindVaneApi";

    @AdcApi(name = "call")
    private final void call(JSONObject params, b.a callback) {
        JSONObject object;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-24276555")) {
            iSurgeon.surgeon$dispatch("-24276555", new Object[]{this, params, callback});
            return;
        }
        String string = params.getString("func");
        try {
            object = JSON.parseObject(params.getString("param"));
        } catch (Exception e) {
            d.j(TAG, e);
            object = null;
        }
        if (object == null) {
            callback.a(ADCErrorType.REFERENCE_ERROR, "Param Invalid");
            return;
        }
        String string2 = object.getString("callbackId");
        JSONObject jSONObject = object.getJSONObject(AHEWrapperView.DATA);
        if (TextUtils.isEmpty(string2) || jSONObject == null) {
            callback.a(ADCErrorType.REFERENCE_ERROR, "Param Invalid");
            d.i(TAG, "Param Invalid.");
            return;
        }
        i.e(string, "func");
        if (w.C(string, ".", 0, false, 6) <= 0) {
            callback.a(ADCErrorType.RANGE_ERROR, "Function is error");
            return;
        }
        g webView = getWebView();
        View view = webView != null ? webView.getView() : null;
        if (!(view instanceof WVUCWebView) || getAppController().getContext() == null) {
            return;
        }
        WVCallMethodContext wVCallMethodContext = new WVCallMethodContext();
        h hVar = (h) view;
        wVCallMethodContext.webview = hVar;
        String strSubstring = string.substring(0, w.C(string, ".", 0, false, 6));
        i.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        wVCallMethodContext.objectName = strSubstring;
        String strSubstring2 = string.substring(w.C(string, ".", 0, false, 6) + 1);
        i.e(strSubstring2, "this as java.lang.String).substring(startIndex)");
        wVCallMethodContext.methodName = strSubstring2;
        wVCallMethodContext.params = jSONObject.toJSONString();
        WVJsBridge.getInstance().exCallMethod(new WVPluginEntryManager(getAppController().getContext(), hVar), wVCallMethodContext, new f(callback, 2), new com.aliexpress.module.cart.anc.biz.g(callback, 3));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void call$lambda$0(b.a aVar, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "10723394")) {
            iSurgeon.surgeon$dispatch("10723394", new Object[]{aVar, str});
            return;
        }
        i.f(aVar, "$callback");
        d.i(TAG, "WVJSApi fail " + str);
        try {
            aVar.a(ADCErrorType.THIRD_PARTY_ERROR, str);
        } catch (Throwable th) {
            d.j(TAG, th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void call$lambda$1(b.a aVar, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "949255009")) {
            iSurgeon.surgeon$dispatch("949255009", new Object[]{aVar, str});
            return;
        }
        i.f(aVar, "$callback");
        d.i(TAG, "WVJSApi success " + str);
        try {
            aVar.onSuccess(JSON.parseObject(str));
        } catch (Throwable th) {
            d.j(TAG, th);
        }
    }

    @Override // com.aliexpress.adc.bridge.handlers.AbstractBridgeHandler
    public void onDestroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-600668929")) {
            iSurgeon.surgeon$dispatch("-600668929", new Object[]{this});
        } else {
            super.onDestroy();
        }
    }

    @Override // com.aliexpress.adc.bridge.handlers.AbstractBridgeHandler
    public boolean runMainThread() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-130016080")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-130016080", new Object[]{this})).booleanValue();
        }
        return true;
    }
}
