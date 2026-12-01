package com.aliexpress.adc.bridge.windvane;

import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.webview.h;
import as.k;
import as.m;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.open.nocaptcha.INoCaptchaComponent;
import com.aliexpress.adc.bridge.error.ADCError;
import com.aliexpress.adc.bridge.error.ADCErrorType;
import com.aliexpress.adc.bridge.windvane.AEWVAdcPerformance;
import com.aliexpress.adc.config.AdcConfigManager;
import com.aliexpress.adc.sdk.monitor.ErrorCode;
import com.aliexpress.adc.utils.TaskUtil;
import com.aliexpress.adc.utils.d;
import com.aliexpress.adc.utils.i;
import com.aliexpress.adc.utils.j;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import cs.b;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000e\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ-\u0010\u0013\u001a\u00020\b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J#\u0010\u0015\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0015\u0010\u000fJ\u001b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\r\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J+\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u000b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001f"}, d2 = {"Lcom/aliexpress/adc/bridge/windvane/AEWVAdcPerformance;", "Landroid/taobao/windvane/jsbridge/WVApiPlugin;", "<init>", "()V", "Landroid/taobao/windvane/jsbridge/WVCallBackContext;", "callbackContext", InitSecurityBridge.BLANK_STRING, "success", "Lkotlin/l;", "executeCallback", "(Landroid/taobao/windvane/jsbridge/WVCallBackContext;Z)V", InitSecurityBridge.BLANK_STRING, "param", "wvContext", "recordError", "(Ljava/lang/String;Landroid/taobao/windvane/jsbridge/WVCallBackContext;)V", DialogData.ActionBtn.ACTION_URL, INoCaptchaComponent.errorCode, "errorMsg", "reportRenderFailed", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "updatePerformance", "Las/m;", "getMonitorInfo", "(Landroid/taobao/windvane/jsbridge/WVCallBackContext;)Las/m;", "action", "params", "execute", "(Ljava/lang/String;Ljava/lang/String;Landroid/taobao/windvane/jsbridge/WVCallBackContext;)Z", "Companion", "a", "adc-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAEWVAdcPerformance.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AEWVAdcPerformance.kt\ncom/aliexpress/adc/bridge/windvane/AEWVAdcPerformance\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,145:1\n215#2,2:146\n*S KotlinDebug\n*F\n+ 1 AEWVAdcPerformance.kt\ncom/aliexpress/adc/bridge/windvane/AEWVAdcPerformance\n*L\n128#1:146,2\n*E\n"})
public final class AEWVAdcPerformance extends WVApiPlugin {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    private static final String KEY_REPORT_ERROR = "reportError";

    @NotNull
    private static final String KEY_UPDATE = "update";

    private final void executeCallback(WVCallBackContext callbackContext, boolean success) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1479564636")) {
            iSurgeon.surgeon$dispatch("1479564636", new Object[]{this, callbackContext, Boolean.valueOf(success)});
        } else if (AdcConfigManager.a.e("enable_js_callback", true)) {
            if (success) {
                callbackContext.success();
            } else {
                callbackContext.error();
            }
        }
    }

    private final m getMonitorInfo(WVCallBackContext wvContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1693496839")) {
            return (m) iSurgeon.surgeon$dispatch("1693496839", new Object[]{this, wvContext});
        }
        h webview = wvContext != null ? wvContext.getWebview() : null;
        b bVar = webview instanceof b ? (b) webview : null;
        if (bVar != null) {
            return bVar.getWebviewMonitorInfo();
        }
        return null;
    }

    private final void recordError(String param, WVCallBackContext wvContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1151243323")) {
            iSurgeon.surgeon$dispatch("-1151243323", new Object[]{this, param, wvContext});
            return;
        }
        try {
            m monitorInfo = getMonitorInfo(wvContext);
            if (monitorInfo == null) {
                return;
            }
            JSONObject jSONObjectS = i.s(param);
            h webview = wvContext.getWebview();
            String url = webview != null ? webview.getUrl() : null;
            String string = jSONObjectS.getString("code");
            String string2 = jSONObjectS.getString("message");
            String str = string + string2;
            int code = ErrorCode.ERROR_JS_RUNTIME_ERROR.getCode();
            try {
                kotlin.jvm.internal.i.e(string, INoCaptchaComponent.errorCode);
                code += Integer.parseInt(string);
                Result.constructor-impl(l.a);
            } catch (Throwable th) {
                Result.constructor-impl(g.a(th));
            }
            monitorInfo.b(new ADCError(ADCErrorType.JS_EXECUTE_ERROR, str, code));
            reportRenderFailed(url, string, string2);
            Result.constructor-impl(l.a);
        } catch (Throwable th2) {
            Result.constructor-impl(g.a(th2));
        }
    }

    private final void reportRenderFailed(String url, String errorCode, String errorMsg) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2095951436")) {
            iSurgeon.surgeon$dispatch("2095951436", new Object[]{this, url, errorCode, errorMsg});
            return;
        }
        try {
            HashMap map = new HashMap();
            if (url != null) {
                map.put(DialogData.ActionBtn.ACTION_URL, url);
            }
            if (errorCode != null) {
                map.put("code", errorCode);
            }
            if (errorMsg != null) {
                map.put("message", errorMsg);
            }
            ke.i.v("ADCPreRenderFailed", "container_pha", map);
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }

    private final void updatePerformance(final String param, final WVCallBackContext wvContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-659871147")) {
            iSurgeon.surgeon$dispatch("-659871147", new Object[]{this, param, wvContext});
        } else {
            TaskUtil.h(new Runnable() { // from class: bq.a
                @Override // java.lang.Runnable
                public final void run() {
                    AEWVAdcPerformance.updatePerformance$lambda$4(wvContext, param, this);
                }
            }, "updatePerformance");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updatePerformance$lambda$4(WVCallBackContext wVCallBackContext, String str, AEWVAdcPerformance aEWVAdcPerformance) {
        m monitorInfo;
        JSONObject jSONObjectG;
        k renderListener;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "293258409")) {
            iSurgeon.surgeon$dispatch("293258409", new Object[]{wVCallBackContext, str, aEWVAdcPerformance});
            return;
        }
        kotlin.jvm.internal.i.f(aEWVAdcPerformance, "this$0");
        if (wVCallBackContext == null || str == null || (monitorInfo = aEWVAdcPerformance.getMonitorInfo(wVCallBackContext)) == null || (jSONObjectG = monitorInfo.g()) == null) {
            return;
        }
        JSONObject jSONObjectS = i.s(str);
        kotlin.jvm.internal.i.e(jSONObjectS, "params");
        for (Map.Entry entry : jSONObjectS.entrySet()) {
            if (!jSONObjectG.containsKey(entry.getKey())) {
                jSONObjectG.put(entry.getKey(), entry.getValue());
            }
            if (kotlin.jvm.internal.i.a(entry.getKey(), "fsRenderEnd")) {
                as.g webview = wVCallBackContext.getWebview();
                as.g gVar = webview instanceof as.g ? webview : null;
                if (gVar != null && (renderListener = gVar.getRenderListener()) != null) {
                    renderListener.a();
                }
            }
        }
    }

    public boolean execute(@NotNull String action, @Nullable String params, @Nullable WVCallBackContext callbackContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1935418517")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1935418517", new Object[]{this, action, params, callbackContext})).booleanValue();
        }
        kotlin.jvm.internal.i.f(action, "action");
        if (callbackContext != null && params != null) {
            if (j.a.f()) {
                d.B("[perf-bridge] " + action + " - #" + params);
            }
            if (action.equals("update")) {
                updatePerformance(params, callbackContext);
                executeCallback(callbackContext, true);
                return true;
            }
            if (action.equals(KEY_REPORT_ERROR)) {
                recordError(params, callbackContext);
                executeCallback(callbackContext, true);
                return true;
            }
            executeCallback(callbackContext, false);
        }
        return false;
    }
}
