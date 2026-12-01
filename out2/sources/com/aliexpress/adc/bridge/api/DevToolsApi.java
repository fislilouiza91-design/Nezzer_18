package com.aliexpress.adc.bridge.api;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.bridge.AdcApi;
import com.aliexpress.adc.bridge.error.ADCErrorType;
import com.aliexpress.adc.bridge.handlers.AbstractBridgeHandler;
import com.aliexpress.adc.bridge.handlers.b;
import com.aliexpress.adc.config.AdcConfigManager;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import ir.c;
import java.util.concurrent.Future;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import lq.a;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00112\u00020\u0001:\u0001\u0012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000e\u0010\rJ\u001f\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000f\u0010\rJ\u001f\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u0010\u0010\r¨\u0006\u0013"}, d2 = {"Lcom/aliexpress/adc/bridge/api/DevToolsApi;", "Lcom/aliexpress/adc/bridge/handlers/AbstractBridgeHandler;", "<init>", "()V", InitSecurityBridge.BLANK_STRING, "enableDevTools", "()Z", "Lcom/alibaba/fastjson/JSONObject;", "options", "Lcom/aliexpress/adc/bridge/handlers/b$a;", "callback", "Lkotlin/l;", "open", "(Lcom/alibaba/fastjson/JSONObject;Lcom/aliexpress/adc/bridge/handlers/b$a;)V", "close", "getConfig", "setConfig", "Companion", "a", "adc-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class DevToolsApi extends AbstractBridgeHandler {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    public static final String NAME = "devTools";

    private final boolean enableDevTools() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2026871801") ? ((Boolean) iSurgeon.surgeon$dispatch("-2026871801", new Object[]{this})).booleanValue() : AdcConfigManager.a.e("enable_dev_tools", true);
    }

    @AdcApi(name = "close")
    public final void close(@NotNull JSONObject options, @NotNull b.a callback) {
        boolean zBooleanValue = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1414482145")) {
            iSurgeon.surgeon$dispatch("1414482145", new Object[]{this, options, callback});
            return;
        }
        i.f(options, "options");
        i.f(callback, "callback");
        if (!enableDevTools()) {
            callback.a(ADCErrorType.CONFIG_ERROR, "Configure is not enabled.");
            return;
        }
        Future<Boolean> futureB = c.a().q().b();
        JSONObject jSONObject = new JSONObject();
        try {
            Boolean bool = futureB.get();
            i.e(bool, "closeFuture.get()");
            zBooleanValue = bool.booleanValue();
        } catch (Exception e) {
            callback.a(ADCErrorType.CLIENT_ERROR, "Close Failed due to Exception " + e.getMessage());
        }
        if (!zBooleanValue) {
            callback.a(ADCErrorType.FILE_ERROR, "Fail to close due to unexpected file operation.");
        } else {
            jSONObject.put("message", "close success");
            callback.onSuccess(jSONObject);
        }
    }

    @AdcApi(name = "getConfig")
    public final void getConfig(@NotNull JSONObject options, @NotNull b.a callback) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-893522527")) {
            iSurgeon.surgeon$dispatch("-893522527", new Object[]{this, options, callback});
            return;
        }
        i.f(options, "options");
        i.f(callback, "callback");
        if (enableDevTools()) {
            callback.onSuccess(c.a().q().d());
        } else {
            callback.a(ADCErrorType.CONFIG_ERROR, "Configure is not enabled.");
        }
    }

    @AdcApi(name = "open")
    public final void open(@NotNull JSONObject options, @NotNull b.a callback) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-171848667")) {
            iSurgeon.surgeon$dispatch("-171848667", new Object[]{this, options, callback});
            return;
        }
        i.f(options, "options");
        i.f(callback, "callback");
        if (!enableDevTools()) {
            callback.a(ADCErrorType.CONFIG_ERROR, "Configure is not enabled.");
            return;
        }
        a aVarQ = c.a().q();
        aVarQ.i(options);
        if (aVarQ.c() != null) {
            callback.onSuccess(null);
        } else {
            callback.a(ADCErrorType.REFERENCE_ERROR, "Unable to get backend.js.");
        }
    }

    @AdcApi(name = "setConfig")
    public final void setConfig(@NotNull JSONObject options, @NotNull b.a callback) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "879412653")) {
            iSurgeon.surgeon$dispatch("879412653", new Object[]{this, options, callback});
            return;
        }
        i.f(options, "options");
        i.f(callback, "callback");
        boolean zEnableDevTools = enableDevTools();
        a aVarQ = c.a().q();
        if (!zEnableDevTools) {
            callback.a(ADCErrorType.CONFIG_ERROR, "Configure is not enabled.");
        } else if (aVarQ.j(options)) {
            callback.onSuccess(null);
        } else {
            callback.a(ADCErrorType.CLIENT_ERROR, "Failed because of empty params or invalid request url");
        }
    }
}
