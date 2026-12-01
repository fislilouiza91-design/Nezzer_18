package com.aliexpress.adc.bridge.api;

import android.annotation.SuppressLint;
import android.net.Uri;
import as.g;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.bridge.AdcApi;
import com.aliexpress.adc.bridge.error.ADCErrorType;
import com.aliexpress.adc.bridge.handlers.AbstractBridgeHandler;
import com.aliexpress.adc.bridge.handlers.b;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import er.a;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u000f2\u00020\u0001:\u0001\u0010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000e\u0010\r¨\u0006\u0011"}, d2 = {"Lcom/aliexpress/adc/bridge/api/PageMonitorApi;", "Lcom/aliexpress/adc/bridge/handlers/AbstractBridgeHandler;", "<init>", "()V", "Lcom/alibaba/fastjson/JSONObject;", "options", "Lorg/json/JSONObject;", "getPageExtraInfo", "(Lcom/alibaba/fastjson/JSONObject;)Lorg/json/JSONObject;", "Lcom/aliexpress/adc/bridge/handlers/b$a;", "callback", "Lkotlin/l;", "commitSuccess", "(Lcom/alibaba/fastjson/JSONObject;Lcom/aliexpress/adc/bridge/handlers/b$a;)V", "commitFailure", "Companion", "a", "adc-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPageMonitorApi.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PageMonitorApi.kt\ncom/aliexpress/adc/bridge/api/PageMonitorApi\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,77:1\n215#2,2:78\n1#3:80\n*S KotlinDebug\n*F\n+ 1 PageMonitorApi.kt\ncom/aliexpress/adc/bridge/api/PageMonitorApi\n*L\n55#1:78,2\n*E\n"})
public final class PageMonitorApi extends AbstractBridgeHandler {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    public static final String NAME = "pageMonitor";

    @NotNull
    private static final String PAGE_NAME = "ADC";

    @SuppressLint({"UseKtx"})
    private final JSONObject getPageExtraInfo(com.alibaba.fastjson.JSONObject options) throws JSONException {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "296825662")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("296825662", new Object[]{this, options});
        }
        JSONObject jSONObject = new JSONObject();
        com.alibaba.fastjson.JSONObject jSONObject2 = options.getJSONObject("extraInfo");
        if (jSONObject2 != null && !jSONObject2.isEmpty()) {
            for (Map.Entry entry : jSONObject2.entrySet()) {
                jSONObject.put((String) entry.getKey(), entry.getValue());
            }
        }
        String string = options.getString(DialogData.ActionBtn.ACTION_URL);
        if (string == null || string.length() == 0) {
            g webView = getWebView();
            string = webView != null ? webView.getUrl() : null;
        }
        if (string != null && string.length() != 0) {
            jSONObject.put(DialogData.ActionBtn.ACTION_URL, string);
            try {
                obj = Result.constructor-impl(Uri.parse(string));
            } catch (Throwable th) {
                obj = Result.constructor-impl(kotlin.g.a(th));
            }
            Uri uri = (Uri) (Result.isFailure-impl(obj) ? null : obj);
            if (uri != null) {
                String strM = a.m(uri);
                if (strM.length() == 0 && (strM = uri.getPath()) == null) {
                    strM = InitSecurityBridge.BLANK_STRING;
                }
                jSONObject.put("pageId", strM);
                jSONObject.put("activityId", a.g(uri));
            }
        }
        return jSONObject;
    }

    @AdcApi(mainThread = false, name = "commitFailure")
    public final void commitFailure(@NotNull com.alibaba.fastjson.JSONObject options, @NotNull b.a callback) throws JSONException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1003932745")) {
            iSurgeon.surgeon$dispatch("1003932745", new Object[]{this, options, callback});
            return;
        }
        i.f(options, "options");
        i.f(callback, "callback");
        String string = options.getString("action");
        if (string == null || string.length() == 0) {
            callback.a(ADCErrorType.REFERENCE_ERROR, "action is null");
            return;
        }
        f fVar = f.a;
        String string2 = options.getString("errCode");
        i.e(string2, "options.getString(\"errCode\")");
        String string3 = options.getString("errMsg");
        String string4 = options.getString("traceId");
        JSONObject pageExtraInfo = getPageExtraInfo(options);
        fVar.getClass();
        f.a(PAGE_NAME, string, string2, string3, string4, pageExtraInfo);
        callback.onSuccess(null);
    }

    @AdcApi(mainThread = false, name = "commitSuccess")
    public final void commitSuccess(@NotNull com.alibaba.fastjson.JSONObject options, @NotNull b.a callback) throws JSONException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "777381314")) {
            iSurgeon.surgeon$dispatch("777381314", new Object[]{this, options, callback});
            return;
        }
        i.f(options, "options");
        i.f(callback, "callback");
        String string = options.getString("action");
        if (string == null || string.length() == 0) {
            callback.a(ADCErrorType.REFERENCE_ERROR, "action is null");
            return;
        }
        Long l = options.getLong("cost");
        long jLongValue = l == null ? 1L : l.longValue();
        f fVar = f.a;
        String string2 = options.getString("message");
        String string3 = options.getString("traceId");
        JSONObject pageExtraInfo = getPageExtraInfo(options);
        fVar.getClass();
        f.c(PAGE_NAME, string, string2, string3, pageExtraInfo, jLongValue);
        callback.onSuccess(null);
    }
}
