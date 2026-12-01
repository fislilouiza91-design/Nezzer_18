package xp;

import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Build;
import android.taobao.windvane.extra.uc.u;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.ui.model.bean.AdcAppInfoBean;
import com.aliexpress.adc.utils.d;
import com.aliexpress.adc.utils.i;
import java.util.Locale;
import java.util.Map;
import jq.c;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@SourceDebugExtension({"SMAP\nAdcEnvironment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AdcEnvironment.kt\ncom/aliexpress/adc/bridge/env/AdcEnvironment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,259:1\n1#2:260\n*E\n"})
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a a = new a();

    /* JADX WARN: Code duplicated, block: B:16:0x00b9  */
    @JvmStatic
    @NotNull
    public static final JSONObject b(@Nullable c cVar) {
        int safeAreaInsetTop;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "232225695")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("232225695", new Object[]{cVar});
        }
        JSONObject jSONObjectA = u.a("platform", "Android", "osName", "Android");
        a aVar = a;
        jSONObjectA.put("osVersion", aVar.f());
        jSONObjectA.put("phaVersion", "1.0");
        jSONObjectA.put("appName", aVar.d());
        jSONObjectA.put("appVersion", wa0.b.c());
        jSONObjectA.put("deviceModel", Build.MODEL);
        DisplayMetrics displayMetricsE = e();
        if (displayMetricsE != null) {
            jSONObjectA.put("deviceWidth", Integer.valueOf(displayMetricsE.widthPixels));
            jSONObjectA.put("deviceHeight", Integer.valueOf(displayMetricsE.heightPixels));
            jSONObjectA.put("scale", Float.valueOf(displayMetricsE.density));
        }
        if (cVar == null) {
            safeAreaInsetTop = 0;
        } else {
            JSONObject jSONObjectG = cVar.g();
            if (jSONObjectG != null) {
                jSONObjectA.putAll(jSONObjectG);
            }
            AdcAppInfoBean adcAppInfoBeanE = cVar.e();
            if (adcAppInfoBeanE != null) {
                safeAreaInsetTop = adcAppInfoBeanE.getSafeAreaInsetTop();
                jSONObjectA.put("navigationBarHidden", Boolean.valueOf(adcAppInfoBeanE.isNavigationBarHidden()));
                jSONObjectA.put("navigationBarHeight", Integer.valueOf(adcAppInfoBeanE.getNavigationBarHeight()));
                jSONObjectA.put("containerType", adcAppInfoBeanE.getContainerType());
            } else {
                safeAreaInsetTop = 0;
            }
        }
        jSONObjectA.put("__enable_new_js_api__", Boolean.TRUE);
        jSONObjectA.put("safeAreaInsetTop", Integer.valueOf(safeAreaInsetTop));
        jSONObjectA.put("safeAreaInsetBottom", 0);
        jSONObjectA.put("safeAreaInsetLeft", 0);
        jSONObjectA.put("safeAreaInsetRight", 0);
        try {
            Context contextB = ir.c.b();
            jSONObjectA.put("adcDeviceWidth", Float.valueOf(i.p(i.i())));
            jSONObjectA.put("adcDeviceHeight", Float.valueOf(i.p(i.h())));
            jSONObjectA.put("adcStatusBarHeight", Float.valueOf(i.p(i.k(contextB))));
            jSONObjectA.put("adcSafeAreaInsetLeft", 0);
            jSONObjectA.put("adcSafeAreaInsetRight", 0);
            jSONObjectA.put("adcSafeAreaInsetBottom", 0);
            jSONObjectA.put("adcSafeAreaInsetTop", Float.valueOf(i.p(i.k(contextB))));
            v7.a.c.getClass();
            jSONObjectA.put("aeFontFamily", v7.a.a.a());
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
        aVar.a(jSONObjectA, ir.c.a().h());
        return jSONObjectA;
    }

    @JvmStatic
    @NotNull
    public static final JSONObject c(@NotNull String str) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "608874147")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("608874147", new Object[]{str});
        }
        JSONObject jSONObjectA = u.a("platform", "Android", "osName", "Android");
        a aVar = a;
        jSONObjectA.put("osVersion", aVar.f());
        jSONObjectA.put("phaVersion", "1.0");
        jSONObjectA.put("appName", aVar.d());
        jSONObjectA.put("appVersion", wa0.b.c());
        jSONObjectA.put("deviceModel", Build.MODEL);
        DisplayMetrics displayMetricsE = e();
        if (displayMetricsE != null) {
            jSONObjectA.put("deviceWidth", Integer.valueOf(displayMetricsE.widthPixels));
            jSONObjectA.put("deviceHeight", Integer.valueOf(displayMetricsE.heightPixels));
            jSONObjectA.put("scale", Float.valueOf(displayMetricsE.density));
        }
        try {
            Uri uri = Uri.parse(str);
            kotlin.jvm.internal.i.e(uri, "uri");
            jSONObjectA.put("navigationBarHidden", Boolean.valueOf(er.a.E(uri)));
            jSONObjectA.put("containerType", er.a.i(uri));
            jSONObjectA.put("safeAreaInsetTop", Integer.valueOf(er.a.n(uri)));
            obj = Result.constructor-impl(l.a);
        } catch (Throwable th) {
            obj = Result.constructor-impl(g.a(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            d.k(th2);
        }
        jSONObjectA.put("navigationBarHeight", 0);
        jSONObjectA.put("__enable_new_js_api__", Boolean.TRUE);
        jSONObjectA.put("safeAreaInsetBottom", 0);
        jSONObjectA.put("safeAreaInsetLeft", 0);
        jSONObjectA.put("safeAreaInsetRight", 0);
        try {
            Context contextB = ir.c.b();
            jSONObjectA.put("adcDeviceWidth", Float.valueOf(i.p(i.i())));
            jSONObjectA.put("adcDeviceHeight", Float.valueOf(i.p(i.h())));
            jSONObjectA.put("adcStatusBarHeight", Float.valueOf(i.p(i.k(contextB))));
            jSONObjectA.put("adcSafeAreaInsetLeft", 0);
            jSONObjectA.put("adcSafeAreaInsetRight", 0);
            jSONObjectA.put("adcSafeAreaInsetBottom", 0);
            jSONObjectA.put("adcSafeAreaInsetTop", Float.valueOf(i.p(i.k(contextB))));
            v7.a.c.getClass();
            jSONObjectA.put("aeFontFamily", v7.a.a.a());
            Result.constructor-impl(l.a);
        } catch (Throwable th3) {
            Result.constructor-impl(g.a(th3));
        }
        aVar.a(jSONObjectA, ir.c.a().h());
        jSONObjectA.put("manifestUrl", str);
        return jSONObjectA;
    }

    @JvmStatic
    @Nullable
    public static final DisplayMetrics e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-729061746")) {
            return (DisplayMetrics) iSurgeon.surgeon$dispatch("-729061746", new Object[0]);
        }
        Resources resources = ir.c.b().getResources();
        if (resources != null) {
            return resources.getDisplayMetrics();
        }
        return null;
    }

    public final void a(JSONObject jSONObject, Map<String, String> map) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2855503")) {
            iSurgeon.surgeon$dispatch("-2855503", new Object[]{this, jSONObject, map});
            return;
        }
        if (map == null) {
            return;
        }
        try {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                if (!TextUtils.isEmpty(key)) {
                    jSONObject.put(key, value);
                }
            }
            obj = Result.constructor-impl(l.a);
        } catch (Throwable th) {
            obj = Result.constructor-impl(g.a(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            d.i("==env", th2.toString());
        }
    }

    public final String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "741767438")) {
            return (String) iSurgeon.surgeon$dispatch("741767438", new Object[]{this});
        }
        String packageName = ir.c.b().getPackageName();
        kotlin.jvm.internal.i.e(packageName, "context.packageName");
        return packageName;
    }

    public final String f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1733335690")) {
            return (String) iSurgeon.surgeon$dispatch("-1733335690", new Object[]{this});
        }
        String str = Build.VERSION.RELEASE;
        if (str == null) {
            return str;
        }
        Locale locale = Locale.ROOT;
        kotlin.jvm.internal.i.e(locale, "ROOT");
        String upperCase = str.toUpperCase(locale);
        kotlin.jvm.internal.i.e(upperCase, "this as java.lang.String).toUpperCase(locale)");
        if (upperCase.equals("P")) {
            return "9.0.0";
        }
        return upperCase.equals("Q") ? "10.0.0" : str;
    }
}
