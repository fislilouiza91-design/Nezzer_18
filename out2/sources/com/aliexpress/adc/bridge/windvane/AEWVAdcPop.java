package com.aliexpress.adc.bridge.windvane;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.jsbridge.WVResult;
import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.utils.i;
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
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\fJ+\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\n\u001a\u0004\u0018\u00010\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/aliexpress/adc/bridge/windvane/AEWVAdcPop;", "Landroid/taobao/windvane/jsbridge/WVApiPlugin;", "<init>", "()V", "Landroid/taobao/windvane/jsbridge/WVCallBackContext;", "callback", "Lkotlin/l;", "hide", "(Landroid/taobao/windvane/jsbridge/WVCallBackContext;)V", "Lcom/alibaba/fastjson/JSONObject;", "params", "show", "(Lcom/alibaba/fastjson/JSONObject;Landroid/taobao/windvane/jsbridge/WVCallBackContext;)V", InitSecurityBridge.BLANK_STRING, "action", "callbackContext", InitSecurityBridge.BLANK_STRING, "execute", "(Ljava/lang/String;Ljava/lang/String;Landroid/taobao/windvane/jsbridge/WVCallBackContext;)Z", "adc-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AEWVAdcPop extends WVApiPlugin {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    private final void hide(WVCallBackContext callback) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-872625457")) {
            iSurgeon.surgeon$dispatch("-872625457", new Object[]{this, callback});
            return;
        }
        Context context = getContext();
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity != null) {
            activity.finish();
        }
        callback.success();
    }

    private final void show(JSONObject params, WVCallBackContext callback) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "264684950")) {
            iSurgeon.surgeon$dispatch("264684950", new Object[]{this, params, callback});
            return;
        }
        int intValue = params.getIntValue("height");
        if (intValue < 0) {
            callback.error(new WVResult("height must be greater than 0"));
            return;
        }
        int iQ = i.q(intValue);
        j.a aVar = j.a;
        Context context = getContext();
        int iC = aVar.c(context instanceof Activity ? (Activity) context : null) + iQ;
        String string = params.getString(DialogData.ActionBtn.ACTION_URL);
        if (string == null) {
            string = InitSecurityBridge.BLANK_STRING;
        }
        if (TextUtils.isEmpty(string)) {
            callback.error(new WVResult("url must not be empty"));
            return;
        }
        try {
            Uri uri = Uri.parse(string);
            w wVar = w.a;
            kotlin.jvm.internal.i.e(uri, "uri");
            Nav.d(getContext()).z(wVar.a(uri, i0.k(new Pair[]{new Pair("adc_popup_height", String.valueOf(iC)), new Pair("adc_popup", "true")})).toString());
            callback.success();
            obj = Result.constructor-impl(l.a);
        } catch (Throwable th) {
            obj = Result.constructor-impl(g.a(th));
        }
        if (Result.exceptionOrNull-impl(obj) != null) {
            callback.error(new WVResult("url is invalid"));
        }
    }

    public boolean execute(@NotNull String action, @Nullable String params, @Nullable WVCallBackContext callbackContext) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-890064586")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-890064586", new Object[]{this, action, params, callbackContext})).booleanValue();
        }
        kotlin.jvm.internal.i.f(action, "action");
        if (callbackContext == null || params == null) {
            return false;
        }
        if (action.equals("show")) {
            try {
                JSONObject object = JSON.parseObject(params);
                kotlin.jvm.internal.i.e(object, "param");
                show(object, callbackContext);
                obj = Result.constructor-impl(l.a);
            } catch (Throwable th) {
                obj = Result.constructor-impl(g.a(th));
            }
            if (Result.exceptionOrNull-impl(obj) != null) {
                callbackContext.error(new WVResult("url is invalid"));
                return false;
            }
        } else if (action.equals("hide")) {
            hide(callbackContext);
        }
        return true;
    }
}
