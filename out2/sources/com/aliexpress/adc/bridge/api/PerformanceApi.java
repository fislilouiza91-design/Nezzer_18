package com.aliexpress.adc.bridge.api;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.bridge.AdcApi;
import com.aliexpress.adc.bridge.handlers.AbstractBridgeHandler;
import com.aliexpress.adc.bridge.handlers.b;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00102\u00020\u0001:\u0001\u0011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0012"}, d2 = {"Lcom/aliexpress/adc/bridge/api/PerformanceApi;", "Lcom/aliexpress/adc/bridge/handlers/AbstractBridgeHandler;", "<init>", "()V", InitSecurityBridge.BLANK_STRING, "compareTimeDelta", InitSecurityBridge.BLANK_STRING, "needAdjustTime", "(J)Z", "Lcom/alibaba/fastjson/JSONObject;", "options", "Lcom/aliexpress/adc/bridge/handlers/b$a;", "callback", "Lkotlin/l;", "reportPerformance", "(Lcom/alibaba/fastjson/JSONObject;Lcom/aliexpress/adc/bridge/handlers/b$a;)V", "Companion", "a", "adc-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PerformanceApi extends AbstractBridgeHandler {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    public static final String KEY_CLIENT_CHUNK3_RENDER_END = "clientChunk3RenderEnd";

    @NotNull
    public static final String METHOD_REPORT = "report";

    @NotNull
    public static final String NAME = "performance";

    private final boolean needAdjustTime(long compareTimeDelta) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "732683132")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("732683132", new Object[]{this, Long.valueOf(compareTimeDelta)})).booleanValue();
        }
        return Math.abs(compareTimeDelta) > 100;
    }

    @AdcApi(mainThread = false, name = METHOD_REPORT)
    public final void reportPerformance(@NotNull JSONObject options, @NotNull b.a callback) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1086282999")) {
            iSurgeon.surgeon$dispatch("1086282999", new Object[]{this, options, callback});
            return;
        }
        i.f(options, "options");
        i.f(callback, "callback");
        try {
            JSONObject jSONObjectK = getAppController().d().k();
            if (jSONObjectK.containsKey("fspTime")) {
                return;
            }
            jSONObjectK.putAll(options);
            long longValue = options.getLongValue("fspTimestamp");
            long longValue2 = options.getLongValue("navigationStartTimestamp");
            long longValue3 = options.getLongValue("currentTimestamp");
            long jCurrentTimeMillis = System.currentTimeMillis() - longValue3;
            if (needAdjustTime(jCurrentTimeMillis)) {
                longValue += jCurrentTimeMillis;
                longValue2 += jCurrentTimeMillis;
            }
            jSONObjectK.put("firstPageNavigationStart", Long.valueOf(longValue2));
            jSONObjectK.put("fsp", Long.valueOf(longValue));
            JSONObject jSONObject = new JSONObject();
            jSONObject.putAll(options);
            jSONObject.put("cfDeltaTime", Long.valueOf(System.currentTimeMillis() - longValue3));
            jSONObject.putAll(jSONObjectK);
            String string = jSONObject.getString("preRenderAttached");
            if (string != null) {
                jSONObject.put("fspTimestamp", string);
            }
            callback.onSuccess(null);
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }
}
