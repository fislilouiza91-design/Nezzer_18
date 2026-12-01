package com.aliexpress.adc.bridge.api;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.bridge.AdcApi;
import com.aliexpress.adc.bridge.error.ADCErrorType;
import com.aliexpress.adc.bridge.handlers.AbstractBridgeHandler;
import com.aliexpress.adc.bridge.handlers.b;
import com.aliexpress.android.abtest.Variation;
import com.aliexpress.android.abtest.VariationSet;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import vf0.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u000b2\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\r"}, d2 = {"Lcom/aliexpress/adc/bridge/api/ABTestApi;", "Lcom/aliexpress/adc/bridge/handlers/AbstractBridgeHandler;", "<init>", "()V", "Lcom/alibaba/fastjson/JSONObject;", "options", "Lcom/aliexpress/adc/bridge/handlers/b$a;", "callback", "Lkotlin/l;", "getValue", "(Lcom/alibaba/fastjson/JSONObject;Lcom/aliexpress/adc/bridge/handlers/b$a;)V", "Companion", "a", "adc-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ABTestApi extends AbstractBridgeHandler {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    private static final String COMPONENT = "component";

    @NotNull
    private static final String KEY = "key";

    @NotNull
    private static final String MODULE = "module";

    @NotNull
    public static final String NAME = "abtest";

    @NotNull
    private static final String VALUE = "value";

    @AdcApi(mainThread = true, name = "getValue")
    public final void getValue(@NotNull JSONObject options, @NotNull b.a callback) {
        Variation variation;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-174744119")) {
            iSurgeon.surgeon$dispatch("-174744119", new Object[]{this, options, callback});
            return;
        }
        i.f(options, "options");
        i.f(callback, "callback");
        try {
            String string = options.getString(COMPONENT);
            String string2 = options.getString(MODULE);
            String string3 = options.getString(KEY);
            if (string == null || string.length() == 0 || string2 == null || string2.length() == 0 || string3 == null || string3.length() == 0) {
                callback.a(ADCErrorType.TYPE_ERROR, "params invalid. component = " + string + ", module = " + string2 + " , key = " + string3);
            } else {
                VariationSet variationSetB = c.d().b(string, string2);
                String str = InitSecurityBridge.BLANK_STRING;
                String valueAsString = (variationSetB == null || (variation = variationSetB.getVariation(string3)) == null) ? null : variation.getValueAsString(InitSecurityBridge.BLANK_STRING);
                if (valueAsString != null) {
                    str = valueAsString;
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(VALUE, str);
                callback.onSuccess(jSONObject);
            }
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }
}
