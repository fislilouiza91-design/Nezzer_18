package com.aliexpress.alg.uniapi.device;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Vibrator;
import android.text.TextUtils;
import com.ahe.jscore.sdk.context.AHEJSContext;
import com.aidc.immortal.a;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.turtle.Tshell;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class Device {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final MobileNetworkType a;

    @NotNull
    public static final Device b = new Device();

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/aliexpress/alg/uniapi/device/Device$MobileNetworkType;", InitSecurityBridge.BLANK_STRING, "(Ljava/lang/String;I)V", "MOBILE_NETWORK_TYPE_2G", "MOBILE_NETWORK_TYPE_3G", "MOBILE_NETWORK_TYPE_4G", "MOBILE_NETWORK_TYPE_5G", "MOBILE_NETWORK_TYPE_OTHER", "alg-uniapi_release"}, k = 1, mv = {1, 4, 2})
    public enum MobileNetworkType {
        MOBILE_NETWORK_TYPE_2G,
        MOBILE_NETWORK_TYPE_3G,
        MOBILE_NETWORK_TYPE_4G,
        MOBILE_NETWORK_TYPE_5G,
        MOBILE_NETWORK_TYPE_OTHER
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [android.content.Context, com.aliexpress.app.AEApp, java.lang.Object] */
    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        a = MobileNetworkType.MOBILE_NETWORK_TYPE_5G;
        ?? r1 = a.a;
        i.e((Object) r1, "context");
        String packageName = r1.getPackageName();
        i.e(packageName, "context.packageName");
        linkedHashMap.put("appName", packageName);
        String strK = com.aliexpress.service.utils.a.k((Context) r1);
        i.e(strK, "AndroidUtil.getVerName(context)");
        linkedHashMap.put("version", strK);
        linkedHashMap.put("versionNum", String.valueOf(com.aliexpress.service.utils.a.j((Context) r1)));
        String strC = ne.a.c((Context) r1);
        i.e(strC, "WdmDeviceIdUtils.getWdmDeviceId(context)");
        linkedHashMap.put("deviceId", strC);
        String str = Build.MODEL;
        i.e(str, "AndroidUtil.getDeviceModel()");
        linkedHashMap.put("deviceModel", str);
        Tshell tshell = Tshell.getInstance();
        i.e(tshell, "Tshell.getInstance()");
        linkedHashMap.put("deviceLevel", String.valueOf(tshell.getDeviceLevel()));
        String strA = wa0.a.a();
        i.e(strA, "Globals.Channel.getMainChannel()");
        linkedHashMap.put("channel", strA);
        linkedHashMap.put("platform", "android");
        linkedHashMap.put("osVersion", String.valueOf(Build.VERSION.SDK_INT));
        linkedHashMap.put("os", "android");
        String str2 = r1.getResources().getDisplayMetrics().density + InitSecurityBridge.BLANK_STRING;
        i.e(str2, "AndroidUtil.getDpi(context)");
        linkedHashMap.put("scale", str2);
        linkedHashMap.put("deviceWidth", String.valueOf(com.aliexpress.service.utils.a.i((Context) r1)));
        linkedHashMap.put("deviceHeight", String.valueOf(com.aliexpress.service.utils.a.h((Context) r1)));
        String strK2 = com.aliexpress.service.utils.a.k((Context) r1);
        i.e(strK2, "AndroidUtil.getVerName(context)");
        linkedHashMap.put("appVersion", strK2);
        linkedHashMap.put("status_bar_height", String.valueOf(bt.a.a(r1)));
    }

    @NotNull
    public final JSONObject a(@NotNull AHEJSContext aHEJSContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1357828028")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("-1357828028", new Object[]{this, aHEJSContext});
        }
        i.f(aHEJSContext, "context");
        JSONObject jSONObject = new JSONObject();
        try {
            Intent intentRegisterReceiver = aHEJSContext.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            Integer numValueOf = intentRegisterReceiver != null ? Integer.valueOf(intentRegisterReceiver.getIntExtra("level", -1)) : null;
            i.c(numValueOf);
            jSONObject.put("battery", Integer.valueOf((numValueOf.intValue() * 100) / intentRegisterReceiver.getIntExtra("scale", -1)));
            Result.constructor-impl(l.a);
            return jSONObject;
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
            return jSONObject;
        }
    }

    @NotNull
    public final String b(@NotNull Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-679014695")) {
            return (String) iSurgeon.surgeon$dispatch("-679014695", new Object[]{this, context});
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "358445421")) {
            return (String) iSurgeon2.surgeon$dispatch("358445421", new Object[]{this});
        }
        int i = ss.a.a[a.ordinal()];
        if (i == 1) {
            return "2G";
        }
        if (i == 2) {
            return "3G";
        }
        if (i == 3) {
            return "4G";
        }
        if (i == 4) {
            return "5G";
        }
        if (i == 5) {
            return "OTHER";
        }
        throw new NoWhenBranchMatchedException();
    }

    public final void c(@NotNull Context context, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1307463693")) {
            iSurgeon.surgeon$dispatch("1307463693", new Object[]{this, context, str});
            return;
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Object systemService = context.getSystemService("clipboard");
        if (systemService == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.content.ClipboardManager");
        }
        ClipData clipDataNewPlainText = ClipData.newPlainText("Text", str);
        i.e(clipDataNewPlainText, "ClipData.newPlainText(\"Text\", content)");
        ((ClipboardManager) systemService).setPrimaryClip(clipDataNewPlainText);
    }

    public final void d(@NotNull Context context, long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2061149150")) {
            iSurgeon.surgeon$dispatch("2061149150", new Object[]{this, context, Long.valueOf(j)});
            return;
        }
        if (j < 0) {
            j = 350;
        }
        Object systemService = context.getSystemService("vibrator");
        if (systemService == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.os.Vibrator");
        }
        ((Vibrator) systemService).vibrate(j);
    }
}
