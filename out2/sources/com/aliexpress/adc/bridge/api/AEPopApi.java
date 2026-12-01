package com.aliexpress.adc.bridge.api;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.bridge.AdcApi;
import com.aliexpress.adc.bridge.error.ADCErrorType;
import com.aliexpress.adc.bridge.handlers.AbstractBridgeHandler;
import com.aliexpress.adc.bridge.handlers.b;
import com.aliexpress.adc.utils.d;
import com.aliexpress.adc.utils.j;
import com.aliexpress.adc.utils.w;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.service.nav.Nav;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.i0;
import kotlin.g;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \f2\u00020\u0001:\u0001\rB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u000b\u0010\n¨\u0006\u000e"}, d2 = {"Lcom/aliexpress/adc/bridge/api/AEPopApi;", "Lcom/aliexpress/adc/bridge/handlers/AbstractBridgeHandler;", "<init>", "()V", "Lcom/alibaba/fastjson/JSONObject;", "params", "Lcom/aliexpress/adc/bridge/handlers/b$a;", "callback", "Lkotlin/l;", "show", "(Lcom/alibaba/fastjson/JSONObject;Lcom/aliexpress/adc/bridge/handlers/b$a;)V", "hide", "Companion", "a", "adc-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AEPopApi extends AbstractBridgeHandler {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    /* JADX INFO: renamed from: com.aliexpress.adc.bridge.api.AEPopApi$a, reason: from kotlin metadata */
    public static final class Companion {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @JvmStatic
        public final void a(@Nullable Context context, @NotNull b.a aVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "424699991")) {
                iSurgeon.surgeon$dispatch("424699991", new Object[]{this, context, aVar});
                return;
            }
            i.f(aVar, "callback");
            Activity activity = context instanceof Activity ? (Activity) context : null;
            if (activity != null) {
                activity.finish();
            }
            aVar.onSuccess(null);
        }

        @JvmStatic
        public final void b(@Nullable Context context, @NotNull JSONObject jSONObject, @NotNull b.a aVar) {
            Object obj;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-229836990")) {
                iSurgeon.surgeon$dispatch("-229836990", new Object[]{this, context, jSONObject, aVar});
                return;
            }
            i.f(jSONObject, "params");
            i.f(aVar, "callback");
            int intValue = jSONObject.getIntValue("height");
            if (intValue < 0) {
                aVar.a(ADCErrorType.TYPE_ERROR, "height must be greater than 0");
                return;
            }
            int iQ = com.aliexpress.adc.utils.i.q(intValue);
            int iC = j.a.c(context instanceof Activity ? (Activity) context : null);
            int i = iQ + iC;
            d.c("popHeight", "bottomBarHeight: " + iC + ", height:" + i);
            if (context == null) {
                aVar.a(ADCErrorType.TYPE_ERROR, "context is null");
                return;
            }
            String string = jSONObject.getString(DialogData.ActionBtn.ACTION_URL);
            if (string == null) {
                string = InitSecurityBridge.BLANK_STRING;
            }
            if (TextUtils.isEmpty(string)) {
                aVar.a(ADCErrorType.TYPE_ERROR, "url must not be empty");
                return;
            }
            try {
                Uri uri = Uri.parse(string);
                w wVar = w.a;
                i.e(uri, "uri");
                Nav.d(context).z(wVar.a(uri, i0.k(new Pair[]{new Pair("adc_popup_height", String.valueOf(i)), new Pair("adc_popup", "true")})).toString());
                aVar.onSuccess(null);
                obj = Result.constructor-impl(l.a);
            } catch (Throwable th) {
                obj = Result.constructor-impl(g.a(th));
            }
            if (Result.exceptionOrNull-impl(obj) != null) {
                aVar.a(ADCErrorType.TYPE_ERROR, "url is invalid");
            }
        }
    }

    @JvmStatic
    public static final void hidePop(@Nullable Context context, @NotNull b.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1735222111")) {
            iSurgeon.surgeon$dispatch("1735222111", new Object[]{context, aVar});
        } else {
            INSTANCE.a(context, aVar);
        }
    }

    @JvmStatic
    public static final void showPop(@Nullable Context context, @NotNull JSONObject jSONObject, @NotNull b.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-436634310")) {
            iSurgeon.surgeon$dispatch("-436634310", new Object[]{context, jSONObject, aVar});
        } else {
            INSTANCE.b(context, jSONObject, aVar);
        }
    }

    @AdcApi(mainThread = true, name = "hide")
    public final void hide(@NotNull JSONObject params, @NotNull b.a callback) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "510420686")) {
            iSurgeon.surgeon$dispatch("510420686", new Object[]{this, params, callback});
            return;
        }
        i.f(params, "params");
        i.f(callback, "callback");
        INSTANCE.a(getAppController().getContext(), callback);
    }

    @AdcApi(mainThread = true, name = "show")
    public final void show(@NotNull JSONObject params, @NotNull b.a callback) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1251767689")) {
            iSurgeon.surgeon$dispatch("1251767689", new Object[]{this, params, callback});
            return;
        }
        i.f(params, "params");
        i.f(callback, "callback");
        INSTANCE.b(getAppController().getContext(), params, callback);
    }
}
