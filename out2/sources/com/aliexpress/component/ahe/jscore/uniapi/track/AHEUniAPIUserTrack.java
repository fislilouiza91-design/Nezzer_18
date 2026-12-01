package com.aliexpress.component.ahe.jscore.uniapi.track;

import com.ahe.jscore.jni.JSExport;
import com.ahe.jscore.sdk.api.AHECallBackContext;
import com.ahe.jscore.sdk.api.AHEModule;
import com.ahe.jscore.sdk.api.ModuleType;
import com.ahe.jscore.sdk.context.AHEJSContext;
import com.ahe.jscore.sdk.module.BaseProperty;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.bridge.api.UserTrackApi;
import com.aliexpress.android.aesearch.category.module.ahe.CategoryAheDispatchEventHandler;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ys.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J&\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0007J&\u0010\u000b\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0007J&\u0010\f\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0007J \u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\bH\u0002J&\u0010\u0011\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0007¨\u0006\u0012"}, d2 = {"Lcom/aliexpress/component/ahe/jscore/uniapi/track/AHEUniAPIUserTrack;", "Lcom/ahe/jscore/sdk/module/BaseProperty;", "()V", "click", InitSecurityBridge.BLANK_STRING, "jsContext", "Lcom/ahe/jscore/sdk/context/AHEJSContext;", "params", "Lcom/alibaba/fastjson/JSONObject;", "callback", "Lcom/ahe/jscore/sdk/api/AHECallBackContext;", "custom", "exposure", "parserMap", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, "args", "updateNextPageUtParam", "component_ahe_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
@AHEModule(moduleType = ModuleType.AHE_CALL, name = UserTrackApi.NAME, priority = 99)
public final class AHEUniAPIUserTrack extends BaseProperty {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    private final Map<String, String> parserMap(JSONObject args) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "385116883")) {
            return (Map) iSurgeon.surgeon$dispatch("385116883", new Object[]{this, args});
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (args != null) {
            for (Map.Entry entry : args.entrySet()) {
                Object key = entry.getKey();
                i.e(key, "it.key");
                Object value = entry.getValue();
                String str = value instanceof String ? (String) value : null;
                if (str == null) {
                    str = InitSecurityBridge.BLANK_STRING;
                }
                linkedHashMap.put(key, str);
            }
        }
        return linkedHashMap;
    }

    @JSExport
    @Nullable
    public final Object click(@NotNull AHEJSContext jsContext, @Nullable JSONObject params, @Nullable AHECallBackContext callback) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "690093450")) {
            return iSurgeon.surgeon$dispatch("690093450", new Object[]{this, jsContext, params, callback});
        }
        i.f(jsContext, "jsContext");
        String string = params == null ? null : params.getString("pageName");
        if (string == null) {
            return null;
        }
        ke.i.E(string, params.getString(CategoryAheDispatchEventHandler.KEY_EVENT_NAME), params.getString("spm"), parserMap(params.getJSONObject("params")));
        return null;
    }

    @JSExport
    @Nullable
    public final Object custom(@NotNull AHEJSContext jsContext, @Nullable JSONObject params, @Nullable AHECallBackContext callback) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1201784077")) {
            return iSurgeon.surgeon$dispatch("1201784077", new Object[]{this, jsContext, params, callback});
        }
        i.f(jsContext, "jsContext");
        String string = params == null ? null : params.getString("pageName");
        if (string == null) {
            return null;
        }
        ke.i.w(string, params.getString(CategoryAheDispatchEventHandler.KEY_EVENT_NAME), parserMap(params.getJSONObject("params")));
        return null;
    }

    @JSExport
    @Nullable
    public final Object exposure(@NotNull AHEJSContext jsContext, @Nullable JSONObject params, @Nullable AHECallBackContext callback) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "65004215")) {
            return iSurgeon.surgeon$dispatch("65004215", new Object[]{this, jsContext, params, callback});
        }
        i.f(jsContext, "jsContext");
        String string = params == null ? null : params.getString("pageName");
        if (string == null) {
            return null;
        }
        ke.i.e(string, params.getString(CategoryAheDispatchEventHandler.KEY_EVENT_NAME), params.getString("spm"), parserMap(params.getJSONObject("params")));
        return null;
    }

    @JSExport
    @Nullable
    public final Object updateNextPageUtParam(@NotNull AHEJSContext jsContext, @Nullable JSONObject params, @Nullable AHECallBackContext callback) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "698898127")) {
            return iSurgeon.surgeon$dispatch("698898127", new Object[]{this, jsContext, params, callback});
        }
        i.f(jsContext, "jsContext");
        if (params == null) {
            return null;
        }
        a.a(params.toString());
        return null;
    }
}
