package gp;

import android.taobao.windvane.jsbridge.c;
import android.util.DisplayMetrics;
import com.alibaba.aliexpress.gundam.init.GdmNetConfig;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.config.AdcConfigManager;
import com.aliexpress.adc.utils.m;
import com.aliexpress.android.aehome.modules.topBar.ui.LogoEntryView;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.framework.pojo.City;
import com.aliexpress.framework.pojo.Locale;
import com.aliexpress.framework.pojo.Province;
import java.util.HashMap;
import java.util.Map;
import java.util.TimeZone;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.l;
import kotlin.text.Regex;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import tg0.e;
import tg0.i;
import tg0.k;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final C0121a a = new C0121a();
    public static boolean b;

    /* JADX INFO: renamed from: gp.a$a, reason: collision with other inner class name */
    @SourceDebugExtension({"SMAP\nAEGlobalEnv.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AEGlobalEnv.kt\ncom/aliexpress/adc/adapter/handler/env/AEGlobalEnv$Companion\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,104:1\n37#2,2:105\n*S KotlinDebug\n*F\n+ 1 AEGlobalEnv.kt\ncom/aliexpress/adc/adapter/handler/env/AEGlobalEnv$Companion\n*L\n50#1:105,2\n*E\n"})
    public static final class C0121a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @JvmStatic
        @NotNull
        public final Map<String, String> a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1116133467")) {
                return (Map) iSurgeon.surgeon$dispatch("1116133467", new Object[]{this});
            }
            HashMap mapA = c.a("appGroup", "AliApp", "appName", LogoEntryView.CONTENT_DESCRIPTION);
            String appLanguage = i.e().getAppLanguage() == null ? "en_US" : i.e().getAppLanguage();
            if (appLanguage != null && w.u(appLanguage, "_", false)) {
                appLanguage = ((String[]) new Regex("_").split(appLanguage, 0).toArray(new String[0]))[0];
            }
            String locale = Locale.getLocale(appLanguage);
            kotlin.jvm.internal.i.e(locale, "getLocale(prefixLan)");
            String id = TimeZone.getDefault().getID();
            Province provinceB = k.a().b();
            String str = InitSecurityBridge.BLANK_STRING;
            String str2 = provinceB != null ? provinceB.code : InitSecurityBridge.BLANK_STRING;
            City cityA = tg0.b.c().a();
            if (cityA != null) {
                str = cityA.code;
            }
            mapA.put("aeCountry", e.q().g());
            mapA.put("aeCurrency", bb0.b.j().getAppCurrencyCode());
            mapA.put("aeDevice", "app");
            mapA.put("aeRegion", e.q().g());
            mapA.put("aeLanguage", appLanguage);
            mapA.put("aeLocale", locale);
            mapA.put("aeTimeZone", id);
            mapA.put("aeDirection", com.aliexpress.service.utils.a.p(com.aidc.immortal.a.a) ? "rtl" : "ltr");
            mapA.put("aeCity", str);
            try {
                m mVar = m.a;
                int iA = mVar.a();
                int iB = mVar.b();
                mapA.put("aeDeviceLevel", String.valueOf(iA));
                mapA.put("aeDeviceScore", String.valueOf(iB));
                Result.constructor-impl(l.a);
            } catch (Throwable th) {
                Result.constructor-impl(g.a(th));
            }
            mapA.put("aeState", str2);
            mapA.put("aeAppKey", GdmNetConfig.e().d());
            mapA.put("aeAppVersion", com.aliexpress.service.utils.a.k(com.aidc.immortal.a.a));
            mapA.put("aeAppVersionNum", String.valueOf(com.aliexpress.service.utils.a.j(com.aidc.immortal.a.a)));
            mapA.put("aeSaasRegion", d20.a.a.d());
            try {
                mapA.put("aeStatusHeight", String.valueOf(com.aliexpress.adc.utils.i.k(com.aidc.immortal.a.a)));
                mapA.put("deviceId", ne.a.c(com.aidc.immortal.a.a));
                if (AdcConfigManager.a.e("enable_add_media_player", true)) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    mapA.put("adcSupportVideoPlayer", String.valueOf(InstrumentAPI.support(iSurgeon2, "-360578933") ? ((Boolean) iSurgeon2.surgeon$dispatch("-360578933", new Object[]{a.a})).booleanValue() : a.b));
                }
                DisplayMetrics displayMetricsE = xp.a.e();
                if (displayMetricsE != null) {
                    mapA.put("deviceWidth", String.valueOf(displayMetricsE.widthPixels));
                    mapA.put("deviceHeight", String.valueOf(displayMetricsE.heightPixels));
                }
                Result.constructor-impl((String) mapA.put("_isDarkMode", com.aliexpress.adc.utils.a.b()));
            } catch (Throwable th2) {
                Result.constructor-impl(g.a(th2));
            }
            return mapA;
        }

        @JvmStatic
        @NotNull
        public final JSONObject b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "867509983") ? (JSONObject) iSurgeon.surgeon$dispatch("867509983", new Object[]{this}) : new JSONObject(a());
        }

        public final void c() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1744675015")) {
                iSurgeon.surgeon$dispatch("-1744675015", new Object[]{this, Boolean.TRUE});
            } else {
                a.b = true;
            }
        }
    }

    @JvmStatic
    @NotNull
    public static final JSONObject a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1940593705") ? (JSONObject) iSurgeon.surgeon$dispatch("-1940593705", new Object[0]) : a.b();
    }
}
