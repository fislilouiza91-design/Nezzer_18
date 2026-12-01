package com.aliexpress.component.ahe.jscore.uniapi.device;

import android.content.Context;
import android.os.Build;
import com.ahe.jscore.jni.JSExport;
import com.ahe.jscore.sdk.api.AHECallBackContext;
import com.ahe.jscore.sdk.api.AHEModule;
import com.ahe.jscore.sdk.api.ModuleType;
import com.ahe.jscore.sdk.context.AHEJSContext;
import com.ahe.jscore.sdk.module.BaseProperty;
import com.aidc.immortal.a;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.snsauth.user.bean.internal.SnsAuthErrorInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.alg.uniapi.device.Device;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.common.apibase.util.CurrencyUtil;
import com.aliexpress.common.apibase.util.LanguageUtil;
import com.aliexpress.framework.pojo.Env;
import com.aliexpress.turtle.Tshell;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tg0.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\n\b\u0007\u0018\u0000 \u00122\u00020\u0001:\u0001\u0013B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0007¢\u0006\u0004\b\u000b\u0010\fJ-\u0010\r\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0007¢\u0006\u0004\b\r\u0010\fJ-\u0010\u000e\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0007¢\u0006\u0004\b\u000e\u0010\fJ-\u0010\u000f\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0007¢\u0006\u0004\b\u000f\u0010\fJ-\u0010\u0010\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0007¢\u0006\u0004\b\u0010\u0010\fJ-\u0010\u0011\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0007¢\u0006\u0004\b\u0011\u0010\f¨\u0006\u0014"}, d2 = {"Lcom/aliexpress/component/ahe/jscore/uniapi/device/AHEUniAPIDevice;", "Lcom/ahe/jscore/sdk/module/BaseProperty;", "<init>", "()V", "Lcom/ahe/jscore/sdk/context/AHEJSContext;", "jsContext", "Lcom/alibaba/fastjson/JSONObject;", "params", "Lcom/ahe/jscore/sdk/api/AHECallBackContext;", "callback", InitSecurityBridge.BLANK_STRING, "getNetwork", "(Lcom/ahe/jscore/sdk/context/AHEJSContext;Lcom/alibaba/fastjson/JSONObject;Lcom/ahe/jscore/sdk/api/AHECallBackContext;)Ljava/lang/Object;", "getEnvironment", "getBatteryLevel", "isPushEnabled", "vibrate", "setClipboard", "Companion", "a", "component_ahe_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
@AHEModule(moduleType = ModuleType.AHE_CALL, name = "device", priority = 99)
public final class AHEUniAPIDevice extends BaseProperty {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    @NotNull
    private static Map<String, String> basicDeviceInfo;

    /* JADX INFO: renamed from: com.aliexpress.component.ahe.jscore.uniapi.device.AHEUniAPIDevice$a, reason: from kotlin metadata */
    public static final class Companion {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final Map<String, String> a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "586308737") ? (Map) iSurgeon.surgeon$dispatch("586308737", new Object[]{this}) : AHEUniAPIDevice.basicDeviceInfo;
        }
    }

    public static final class b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ AHECallBackContext a;

        public b(AHECallBackContext aHECallBackContext) {
            this.a = aHECallBackContext;
        }

        public final void a(Serializable serializable) {
            Boolean bool = (Boolean) serializable;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1484608911")) {
                iSurgeon.surgeon$dispatch("-1484608911", new Object[]{this, bool});
                return;
            }
            AHECallBackContext aHECallBackContext = this.a;
            if (aHECallBackContext == null) {
                return;
            }
            AHECallBackContext.onResult$default(aHECallBackContext, bool, Integer.valueOf(SnsAuthErrorInfo.GOOGLE_AUTH_FAILED_GOOGLE_PLAY_SERVICE_IS_NOT_AVAILABLE_USER_CAN_RECOVERY), (String) null, 4, (Object) null);
        }

        public final void b(Object obj) {
            Boolean bool = (Boolean) obj;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2125803648")) {
                iSurgeon.surgeon$dispatch("-2125803648", new Object[]{this, bool});
                return;
            }
            AHECallBackContext aHECallBackContext = this.a;
            if (aHECallBackContext == null) {
                return;
            }
            AHECallBackContext.onResult$default(aHECallBackContext, bool, (Integer) null, (String) null, 6, (Object) null);
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [android.content.Context, com.aliexpress.app.AEApp] */
    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        basicDeviceInfo = linkedHashMap;
        ?? r1 = a.a;
        String packageName = r1.getPackageName();
        i.e(packageName, "context.packageName");
        linkedHashMap.put("appName", packageName);
        Map<String, String> map = basicDeviceInfo;
        String strK = com.aliexpress.service.utils.a.k((Context) r1);
        i.e(strK, "getVerName(context)");
        map.put("version", strK);
        basicDeviceInfo.put("vercode", String.valueOf(com.aliexpress.service.utils.a.j((Context) r1)));
        Map<String, String> map2 = basicDeviceInfo;
        String strC = ne.a.c((Context) r1);
        i.e(strC, "getWdmDeviceId(context)");
        map2.put("deviceId", strC);
        Map<String, String> map3 = basicDeviceInfo;
        String str = Build.MODEL;
        i.e(str, "getDeviceModel()");
        map3.put("deviceModel", str);
        basicDeviceInfo.put("deviceLevel", String.valueOf(Tshell.getInstance().getDeviceLevel()));
        Map<String, String> map4 = basicDeviceInfo;
        String strA = wa0.a.a();
        i.e(strA, "getMainChannel()");
        map4.put("channel", strA);
        basicDeviceInfo.put("platform", "android");
        basicDeviceInfo.put("osVersion", String.valueOf(Build.VERSION.SDK_INT));
        float f = r1.getResources().getDisplayMetrics().density;
        if (f > CommonSearchBar.STYLE_ALPHA_TRANSPARENT) {
            basicDeviceInfo.put("scale", String.valueOf(f));
            basicDeviceInfo.put("deviceWidth", String.valueOf(com.aliexpress.service.utils.a.i((Context) r1) / f));
            basicDeviceInfo.put("deviceHeight", String.valueOf(com.aliexpress.service.utils.a.h((Context) r1) / f));
            basicDeviceInfo.put("statusBarHeight", String.valueOf(bt.a.a(r1) / f));
        }
        basicDeviceInfo.put("safeAreaInsetTop", "0");
        basicDeviceInfo.put("safeAreaInsetBottom", "0");
    }

    @JSExport
    @Nullable
    public final Object getBatteryLevel(@NotNull AHEJSContext jsContext, @Nullable JSONObject params, @Nullable AHECallBackContext callback) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1470851472")) {
            return iSurgeon.surgeon$dispatch("1470851472", new Object[]{this, jsContext, params, callback});
        }
        i.f(jsContext, "jsContext");
        JSONObject jSONObjectA = Device.b.a(jsContext);
        if (callback == null) {
            return jSONObjectA;
        }
        AHECallBackContext.onResult$default(callback, jSONObjectA, (Integer) null, (String) null, 6, (Object) null);
        return jSONObjectA;
    }

    @JSExport
    @Nullable
    public final Object getEnvironment(@NotNull AHEJSContext jsContext, @Nullable JSONObject params, @Nullable AHECallBackContext callback) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-688390026")) {
            return iSurgeon.surgeon$dispatch("-688390026", new Object[]{this, jsContext, params, callback});
        }
        i.f(jsContext, "jsContext");
        Context context = jsContext.getContext();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(basicDeviceInfo);
        String appLanguage = LanguageUtil.getAppLanguage();
        i.e(appLanguage, "getAppLanguage()");
        linkedHashMap.put("lang", appLanguage);
        String strG = e.q().g();
        i.e(strG, "getInstance().countryCode");
        linkedHashMap.put("country", strG);
        String appCurrencyCode = CurrencyUtil.getAppCurrencyCode();
        i.e(appCurrencyCode, "getAppCurrencyCode()");
        linkedHashMap.put("currency", appCurrencyCode);
        linkedHashMap.put("direction", com.aliexpress.service.utils.a.p(context) ? "rtl" : "ltr");
        String id = TimeZone.getDefault().getID();
        i.e(id, "getDefault().id");
        linkedHashMap.put("timeZone", id);
        linkedHashMap.put("isRTL", com.aliexpress.service.utils.a.p(context) ? "1" : "0");
        String strFindLocale = Env.findLocale();
        i.e(strFindLocale, "findLocale()");
        linkedHashMap.put("locale", strFindLocale);
        if (callback == null) {
            return linkedHashMap;
        }
        AHECallBackContext.onResult$default(callback, linkedHashMap, (Integer) null, (String) null, 6, (Object) null);
        return linkedHashMap;
    }

    @JSExport
    @Nullable
    public final Object getNetwork(@NotNull AHEJSContext jsContext, @Nullable JSONObject params, @Nullable AHECallBackContext callback) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "471770939")) {
            return iSurgeon.surgeon$dispatch("471770939", new Object[]{this, jsContext, params, callback});
        }
        i.f(jsContext, "jsContext");
        Device device = Device.b;
        Context context = jsContext.getContext();
        i.e(context, "jsContext.context");
        String strB = device.b(context);
        if (callback == null) {
            return strB;
        }
        AHECallBackContext.onResult$default(callback, strB, (Integer) null, (String) null, 6, (Object) null);
        return strB;
    }

    @JSExport
    @Nullable
    public final Object isPushEnabled(@NotNull AHEJSContext jsContext, @Nullable JSONObject params, @Nullable AHECallBackContext callback) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "149922176")) {
            return iSurgeon.surgeon$dispatch("149922176", new Object[]{this, jsContext, params, callback});
        }
        i.f(jsContext, "jsContext");
        xs.b.a.b(jsContext.getContext(), new b(callback));
        return null;
    }

    @JSExport
    @Nullable
    public final Object setClipboard(@NotNull AHEJSContext jsContext, @Nullable JSONObject params, @Nullable AHECallBackContext callback) {
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-941286753")) {
            return iSurgeon.surgeon$dispatch("-941286753", new Object[]{this, jsContext, params, callback});
        }
        i.f(jsContext, "jsContext");
        if (params == null || (string = params.getString("content")) == null) {
            return null;
        }
        Device device = Device.b;
        Context context = jsContext.getContext();
        i.e(context, "jsContext.context");
        device.c(context, string);
        l lVar = l.a;
        return null;
    }

    @JSExport
    @Nullable
    public final Object vibrate(@NotNull AHEJSContext jsContext, @Nullable JSONObject params, @Nullable AHECallBackContext callback) {
        Long l;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-43578546")) {
            return iSurgeon.surgeon$dispatch("-43578546", new Object[]{this, jsContext, params, callback});
        }
        i.f(jsContext, "jsContext");
        long jLongValue = (params == null || (l = params.getLong("duration")) == null) ? 350L : l.longValue();
        long j = jLongValue <= 10000 ? jLongValue : 350L;
        Device device = Device.b;
        Context context = jsContext.getContext();
        i.e(context, "jsContext.context");
        device.d(context, j);
        return null;
    }
}
