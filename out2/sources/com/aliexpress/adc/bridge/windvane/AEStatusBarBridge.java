package com.aliexpress.adc.bridge.windvane;

import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.jsbridge.WVResult;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.config.AdcConfigManager;
import com.aliexpress.adc.utils.s;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import er.a;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ+\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0014¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/aliexpress/adc/bridge/windvane/AEStatusBarBridge;", "Landroid/taobao/windvane/jsbridge/WVApiPlugin;", "<init>", "()V", InitSecurityBridge.BLANK_STRING, "params", "Lcom/alibaba/fastjson/JSONObject;", "parseParamsToOptions", "(Ljava/lang/String;)Lcom/alibaba/fastjson/JSONObject;", "action", DialogData.ActionBtn.ACTION_URL, InitSecurityBridge.BLANK_STRING, "isEmbedScene", "Lkotlin/l;", "reportAndAnalyze", "(Ljava/lang/String;Ljava/lang/String;Z)V", "Landroid/taobao/windvane/jsbridge/WVCallBackContext;", "callbackContext", "execute", "(Ljava/lang/String;Ljava/lang/String;Landroid/taobao/windvane/jsbridge/WVCallBackContext;)Z", "adc-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AEStatusBarBridge extends WVApiPlugin {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    private final JSONObject parseParamsToOptions(String params) {
        Throwable th;
        JSONObject object;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1930232762")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("1930232762", new Object[]{this, params});
        }
        JSONObject jSONObject = new JSONObject();
        if (params == null || params.length() == 0) {
            return jSONObject;
        }
        try {
            object = JSON.parseObject(params);
            i.e(object, "parseObject(params)");
            try {
                Result.constructor-impl(l.a);
                return object;
            } catch (Throwable th2) {
                th = th2;
                Result.constructor-impl(g.a(th));
                return object;
            }
        } catch (Throwable th3) {
            th = th3;
            object = jSONObject;
        }
    }

    private final void reportAndAnalyze(String action, String url, boolean isEmbedScene) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "811773999")) {
            iSurgeon.surgeon$dispatch("811773999", new Object[]{this, action, url, Boolean.valueOf(isEmbedScene)});
            return;
        }
        if (AdcConfigManager.a.e("enable_sample_js_error", true)) {
            try {
                HashMap map = new HashMap();
                map.put(DialogData.ActionBtn.ACTION_URL, url);
                map.put("action", action);
                map.put("isEmbedScene", String.valueOf(isEmbedScene));
                map.put("className", "AEStatusBarBridge");
                com.aliexpress.adc.monitor.i.a.d(map);
                Result.constructor-impl(l.a);
            } catch (Throwable th) {
                Result.constructor-impl(g.a(th));
            }
        }
    }

    public boolean execute(@NotNull String action, @Nullable String params, @Nullable WVCallBackContext callbackContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1327174672")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1327174672", new Object[]{this, action, params, callbackContext})).booleanValue();
        }
        i.f(action, "action");
        if (callbackContext == null || params == null) {
            if (callbackContext != null) {
                callbackContext.error(new WVResult("SetStyle failed, reason: params is null"));
            }
        } else if (action.equals("setStyle")) {
            try {
                String string = parseParamsToOptions(params).getString("scheme");
                String url = ((WVApiPlugin) this).mWebView.getUrl();
                if (url == null) {
                    url = InitSecurityBridge.BLANK_STRING;
                }
                boolean zA = a.a.A(url);
                if (zA) {
                    callbackContext.error(new WVResult("SetStyle failed, reason: container is not a activity"));
                } else {
                    String strA = s.a.a(((WVApiPlugin) this).mWebView.getContext(), string);
                    if (strA == null || strA.length() == 0) {
                        callbackContext.success();
                    } else {
                        callbackContext.error(new WVResult("SetStyle failed, reason: ".concat(strA)));
                    }
                }
                reportAndAnalyze(action, url, zA);
                Result.constructor-impl(l.a);
                return false;
            } catch (Throwable th) {
                Result.constructor-impl(g.a(th));
            }
        }
        return false;
    }
}
