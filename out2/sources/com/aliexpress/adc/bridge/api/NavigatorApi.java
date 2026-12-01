package com.aliexpress.adc.bridge.api;

import android.app.Activity;
import android.content.Context;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.bridge.AdcApi;
import com.aliexpress.adc.bridge.error.ADCErrorType;
import com.aliexpress.adc.bridge.handlers.AbstractBridgeHandler;
import com.aliexpress.adc.bridge.handlers.b;
import com.aliexpress.adc.ui.model.bean.AdcAppInfoBean;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\f\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/aliexpress/adc/bridge/api/NavigatorApi;", "Lcom/aliexpress/adc/bridge/handlers/AbstractBridgeHandler;", "<init>", "()V", InitSecurityBridge.BLANK_STRING, "runMainThread", "()Z", "Lcom/alibaba/fastjson/JSONObject;", "options", "Lcom/aliexpress/adc/bridge/handlers/b$a;", "callback", "Lkotlin/l;", "back", "(Lcom/alibaba/fastjson/JSONObject;Lcom/aliexpress/adc/bridge/handlers/b$a;)V", "Companion", "a", "adc-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class NavigatorApi extends AbstractBridgeHandler {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    public static final String NAME = "navigator";

    @AdcApi(mainThread = true, name = "back")
    public final void back(@NotNull JSONObject options, @NotNull b.a callback) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-150444535")) {
            iSurgeon.surgeon$dispatch("-150444535", new Object[]{this, options, callback});
            return;
        }
        i.f(options, "options");
        i.f(callback, "callback");
        try {
            AdcAppInfoBean adcAppInfoBeanE = getAppController().e();
            if (adcAppInfoBeanE == null || !adcAppInfoBeanE.isFragment()) {
                Context context = getAppController().getContext();
                if (context instanceof Activity) {
                    ((Activity) context).onBackPressed();
                    callback.onSuccess(null);
                } else {
                    callback.a(ADCErrorType.CLIENT_ERROR, "Navigator back failed.");
                }
                Result.constructor-impl(l.a);
            }
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }

    @Override // com.aliexpress.adc.bridge.handlers.AbstractBridgeHandler
    public boolean runMainThread() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-506686981")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-506686981", new Object[]{this})).booleanValue();
        }
        return true;
    }
}
