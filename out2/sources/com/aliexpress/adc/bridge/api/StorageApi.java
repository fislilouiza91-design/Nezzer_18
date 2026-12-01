package com.aliexpress.adc.bridge.api;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.bridge.AdcApi;
import com.aliexpress.adc.bridge.error.ADCErrorType;
import com.aliexpress.adc.bridge.handlers.AbstractBridgeHandler;
import com.aliexpress.adc.bridge.handlers.b;
import com.aliexpress.adc.ui.model.bean.AdcAppInfoBean;
import com.aliexpress.adc.utils.d;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import ir.c;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import qr.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00132\u00020\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u0010\u0010\u000fJ\u001f\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u0011\u0010\u000fJ\u001f\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u0012\u0010\u000f¨\u0006\u0015"}, d2 = {"Lcom/aliexpress/adc/bridge/api/StorageApi;", "Lcom/aliexpress/adc/bridge/handlers/AbstractBridgeHandler;", "<init>", "()V", InitSecurityBridge.BLANK_STRING, "methodName", "Lcom/alibaba/fastjson/JSONObject;", "params", "Lcom/aliexpress/adc/bridge/handlers/b$a;", "callback", InitSecurityBridge.BLANK_STRING, "onHandle", "(Ljava/lang/String;Lcom/alibaba/fastjson/JSONObject;Lcom/aliexpress/adc/bridge/handlers/b$a;)Z", "Lkotlin/l;", "setItem", "(Lcom/alibaba/fastjson/JSONObject;Lcom/aliexpress/adc/bridge/handlers/b$a;)V", "getItem", "removeItem", "clear", "Companion", "a", "adc-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStorageApi.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StorageApi.kt\ncom/aliexpress/adc/bridge/api/StorageApi\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,99:1\n1#2:100\n*E\n"})
public final class StorageApi extends AbstractBridgeHandler {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    public static final String NAME = "storage";

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:14:0x004a  */
    /* JADX WARN: Code duplicated, block: B:47:0x00ca  */
    private final boolean onHandle(String methodName, JSONObject params, b.a callback) {
        a aVarA;
        String strA;
        boolean zClear;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "518075487")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("518075487", new Object[]{this, methodName, params, callback})).booleanValue();
        }
        qr.b bVarO = c.a().o();
        if (bVarO == null) {
            aVarA = null;
        } else {
            AdcAppInfoBean adcAppInfoBeanE = getAppController().e();
            String manifestUrl = adcAppInfoBeanE != null ? adcAppInfoBeanE.getManifestUrl() : null;
            if (manifestUrl != null) {
                aVarA = bVarO.a(manifestUrl.toString());
            } else {
                aVarA = null;
            }
        }
        if (aVarA == null) {
            d.i(NAME, "Storage instance is null");
            callback.a(ADCErrorType.REFERENCE_ERROR, "Storage instance is null");
            return true;
        }
        String string = params.getString("key");
        String string2 = params.getString("value");
        switch (methodName) {
            case "getItem":
                JSONObject jSONObject = new JSONObject();
                if (string == null || (strA = aVarA.a(string)) == null) {
                    jSONObject.put("value", null);
                } else {
                    jSONObject.put("value", strA);
                }
                callback.onSuccess(jSONObject);
                if (zClear) {
                    callback.onSuccess(null);
                    return true;
                }
            case "clear":
                zClear = aVarA.clear();
                if (zClear) {
                    callback.onSuccess(null);
                    return true;
                }
            case "removeItem":
                i.c(string);
                zClear = aVarA.c(string);
                if (zClear) {
                    callback.onSuccess(null);
                    return true;
                }
            case "setItem":
                zClear = (string == null || string2 == null) ? false : aVarA.b(string, string2);
                if (zClear) {
                    callback.onSuccess(null);
                    return true;
                }
            default:
                if (methodName.equals("getItem")) {
                    JSONObject jSONObject2 = new JSONObject();
                    if (string == null || (strA = aVarA.a(string)) == null) {
                        jSONObject2.put("value", null);
                    } else {
                        jSONObject2.put("value", strA);
                    }
                    callback.onSuccess(jSONObject2);
                    if (zClear) {
                        callback.onSuccess(null);
                        return true;
                    }
                }
                return false;
        }
    }

    @AdcApi(mainThread = false, name = "clear")
    public final void clear(@NotNull JSONObject params, @NotNull b.a callback) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "277525747")) {
            iSurgeon.surgeon$dispatch("277525747", new Object[]{this, params, callback});
            return;
        }
        i.f(params, "params");
        i.f(callback, "callback");
        onHandle("clear", params, callback);
    }

    @AdcApi(mainThread = false, name = "getItem")
    public final void getItem(@NotNull JSONObject params, @NotNull b.a callback) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1388728017")) {
            iSurgeon.surgeon$dispatch("-1388728017", new Object[]{this, params, callback});
            return;
        }
        i.f(params, "params");
        i.f(callback, "callback");
        onHandle("getItem", params, callback);
    }

    @AdcApi(mainThread = false, name = "removeItem")
    public final void removeItem(@NotNull JSONObject params, @NotNull b.a callback) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-857153227")) {
            iSurgeon.surgeon$dispatch("-857153227", new Object[]{this, params, callback});
            return;
        }
        i.f(params, "params");
        i.f(callback, "callback");
        onHandle("removeItem", params, callback);
    }

    @AdcApi(mainThread = false, name = "setItem")
    public final void setItem(@NotNull JSONObject params, @NotNull b.a callback) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1611996219")) {
            iSurgeon.surgeon$dispatch("1611996219", new Object[]{this, params, callback});
            return;
        }
        i.f(params, "params");
        i.f(callback, "callback");
        onHandle("setItem", params, callback);
    }
}
