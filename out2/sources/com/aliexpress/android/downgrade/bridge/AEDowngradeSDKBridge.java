package com.aliexpress.android.downgrade.bridge;

import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.jsbridge.WVResult;
import androidx.annotation.Keep;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.downgrade.AEDowngrade;
import com.aliexpress.android.downgrade.strategy.DowngradeStrategy;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import m20.c;
import m20.d;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Keep
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0007\u0018\u0000 \u00102\u00020\u0001:\u0001\u0011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ'\u0010\f\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u00048\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0012"}, d2 = {"Lcom/aliexpress/android/downgrade/bridge/AEDowngradeSDKBridge;", "Landroid/taobao/windvane/jsbridge/WVApiPlugin;", "<init>", "()V", InitSecurityBridge.BLANK_STRING, "params", "Landroid/taobao/windvane/jsbridge/WVCallBackContext;", "callback", InitSecurityBridge.BLANK_STRING, AEDowngradeSDKBridge.GET_DOWNGRADE_INFO, "(Ljava/lang/String;Landroid/taobao/windvane/jsbridge/WVCallBackContext;)Z", "action", "execute", "(Ljava/lang/String;Ljava/lang/String;Landroid/taobao/windvane/jsbridge/WVCallBackContext;)Z", "TAG", "Ljava/lang/String;", "Companion", "a", "ae-android-downgrade_release"}, k = 1, mv = {1, 4, 0})
public final class AEDowngradeSDKBridge extends WVApiPlugin {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final String BIZ_ID = "BizID";
    private static final String GET_DOWNGRADE_INFO = "getDowngradeInfo";
    private static final String IS_TEST = "IsTest";

    @NotNull
    public static final String JS_BRIDGE_SDK_NAME = "AEDowngradeSDKBridge";
    private final String TAG = JS_BRIDGE_SDK_NAME;

    private final boolean getDowngradeInfo(String params, WVCallBackContext callback) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1415818222")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1415818222", new Object[]{this, params, callback})).booleanValue();
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        WVResult wVResult = new WVResult();
        try {
            JSONObject jSONObject = new JSONObject(params);
            String string = jSONObject.getString(BIZ_ID);
            i.b(string, "jsonObject.getString(BIZ_ID)");
            AEDowngrade.Companion companion = AEDowngrade.INSTANCE;
            companion.c(jSONObject.optBoolean(IS_TEST));
            DowngradeStrategy downgradeStrategy = companion.a().getDowngradeStrategy(string);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("tactics_function", downgradeStrategy != null ? downgradeStrategy.getTacticsFunction() : null);
            jSONObject2.put("tactics_performance", downgradeStrategy != null ? downgradeStrategy.getTacticsPerformance() : null);
            com.alibaba.fastjson.JSONObject param = downgradeStrategy != null ? downgradeStrategy.getParam() : null;
            if (param != null && param.size() > 0) {
                jSONObject2.put("param", new JSONObject((Map) param));
            }
            wVResult.addData("result", jSONObject2);
            boolean zB = companion.b();
            d dVar = d.b;
            if (zB) {
                dVar.a(this.TAG, "into set traceMap");
                Map<String, String> traceMap = downgradeStrategy != null ? downgradeStrategy.getTraceMap() : null;
                if (traceMap != null) {
                    wVResult.addData("extraInfo", new JSONObject(traceMap));
                }
            }
            dVar.a(this.TAG, "AEDowngradeSDKBridge: " + wVResult.toJsonString());
            c.b.b(System.currentTimeMillis() - jCurrentTimeMillis);
            callback.success(wVResult);
            return true;
        } catch (Throwable th) {
            wVResult.addData("errMsg", th.getMessage());
            callback.error(wVResult);
            return false;
        }
    }

    public boolean execute(@NotNull String action, @NotNull String params, @NotNull WVCallBackContext callback) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "162778198")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("162778198", new Object[]{this, action, params, callback})).booleanValue();
        }
        i.g(action, "action");
        i.g(params, "params");
        i.g(callback, "callback");
        if (GET_DOWNGRADE_INFO.equals(action)) {
            return getDowngradeInfo(params, callback);
        }
        return false;
    }
}
