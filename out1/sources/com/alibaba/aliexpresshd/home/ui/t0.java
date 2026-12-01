package com.alibaba.aliexpresshd.home.ui;

import android.annotation.SuppressLint;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.os.Build;
import android.text.TextUtils;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.framework.pojo.City;
import com.aliexpress.framework.pojo.Province;
import com.aliexpress.module.ugc.adapter.service.IUgcAdapterService;
import com.aliexpress.module.ugc.adapter.service.UgcAdapterServiceFinder;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class t0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final t0 f8553a = new t0();

    public static void a(String str, Map map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1470167065")) {
            iSurgeon.surgeon$dispatch("1470167065", new Object[]{str, map});
            return;
        }
        if (map != null) {
            try {
                String str2 = (String) map.get("isEnable");
                if (str2 != null && str2.length() > 0) {
                    ib0.a.c().u("ae_dynamic_data_switch", TextUtils.equals((CharSequence) map.get("isEnable"), "true"));
                    return;
                }
            } catch (Exception unused) {
                return;
            }
        }
        ib0.a.c().u("ae_dynamic_data_switch", false);
    }

    public static void b(String str, Map map) {
        String str2;
        String str3;
        String str4;
        String str5;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1376771627")) {
            iSurgeon.surgeon$dispatch("-1376771627", new Object[]{str, map});
            return;
        }
        SharedPreferences.Editor editorEdit = com.aidc.immortal.a.f6247a.getSharedPreferences("safemode", 0).edit();
        if (map != null && (str4 = (String) map.get("enable_safemode")) != null && str4.length() > 0 && (str5 = (String) map.get("enable_native_crash_v2")) != null && str5.length() > 0) {
            boolean zEquals = TextUtils.equals((CharSequence) map.get("enable_safemode"), "true");
            boolean zEquals2 = TextUtils.equals((CharSequence) map.get("enable_native_crash_v2"), "true");
            editorEdit.putBoolean("enable_safemode", zEquals);
            editorEdit.putBoolean("enable_native_crash_v2", zEquals2);
        }
        if (map != null && (str3 = (String) map.get("enable_abnormal_launch")) != null && str3.length() > 0) {
            editorEdit.putBoolean("enable_abnormal_launch", TextUtils.equals((CharSequence) map.get("enable_abnormal_launch"), "true"));
        }
        if (map != null && (str2 = (String) map.get("abnormal_blacklist")) != null && str2.length() > 0) {
            editorEdit.putString("abnormal_blacklist", (String) map.get("abnormal_blacklist"));
        }
        editorEdit.commit();
    }

    public static void c(String str, Map map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "662308902")) {
            iSurgeon.surgeon$dispatch("662308902", new Object[]{str, map});
            return;
        }
        if (map != null) {
            try {
                String str2 = (String) map.get("isEnable");
                if (str2 != null && str2.length() > 0) {
                    ib0.a.c().u("live_preload", TextUtils.equals((CharSequence) map.get("isEnable"), "true"));
                    return;
                }
            } catch (Exception unused) {
                return;
            }
        }
        ib0.a.c().u("live_preload", false);
    }

    public final void d(@Nullable String str) {
        boolean zEqualsIgnoreCase = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1880481475")) {
            iSurgeon.surgeon$dispatch("1880481475", new Object[]{this, str});
            return;
        }
        try {
            androidx.core.os.n nVar = androidx.core.os.i.a(Resources.getSystem().getConfiguration()).f1853a;
            HashMap map = new HashMap(4);
            if (nVar.size() > 0) {
                Locale locale = nVar.get(0);
                String language = null;
                String language2 = locale == null ? null : locale.getLanguage();
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1559439796")) {
                    str = (String) iSurgeon2.surgeon$dispatch("-1559439796", new Object[]{f8553a, str});
                } else if (str != null && kotlin.text.w.u(str, "_", false)) {
                    List listM = kotlin.text.w.M(str, new String[]{"_"}, 0, 6);
                    if (!listM.isEmpty()) {
                        str = (String) kotlin.collections.y.G(listM);
                    }
                }
                map.put("sysLang", language2);
                map.put("appLang", str);
                map.put("sysLangCount", nVar.size() + CodeInputView.EMPTY_TEXT);
                Locale localeC = nVar.c(new String[]{str});
                if (str != null) {
                    if (localeC != null) {
                        language = localeC.getLanguage();
                    }
                    zEqualsIgnoreCase = str.equalsIgnoreCase(language);
                }
                map.put("isLangMatchV2", String.valueOf(zEqualsIgnoreCase));
                Objects.toString(map.get("isLangMatchV2"));
            }
            ke.i.u("langUni", map);
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th2) {
            Result.constructor-impl(kotlin.g.a(th2));
        }
    }

    @NotNull
    public final HashMap<String, String> e() {
        String str;
        String str2;
        String str3;
        String str4;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1729871953")) {
            return (HashMap) iSurgeon.surgeon$dispatch("1729871953", new Object[]{this});
        }
        HashMap<String, String> map = new HashMap<>();
        String strG = tg0.e.q().g();
        String str5 = CodeInputView.EMPTY_TEXT;
        if (strG == null) {
            strG = CodeInputView.EMPTY_TEXT;
        }
        map.put("shipToCountry", strG);
        Province provinceB = tg0.k.a().b();
        if (provinceB == null || (str = provinceB.name) == null) {
            str = CodeInputView.EMPTY_TEXT;
        }
        map.put("shipToState", str);
        Province provinceB2 = tg0.k.a().b();
        if (provinceB2 == null || (str2 = provinceB2.code) == null) {
            str2 = CodeInputView.EMPTY_TEXT;
        }
        map.put("shipToStateCode", str2);
        City cityA = tg0.b.c().a();
        if (cityA == null || (str3 = cityA.name) == null) {
            str3 = CodeInputView.EMPTY_TEXT;
        }
        map.put("shipToCity", str3);
        City cityA2 = tg0.b.c().a();
        if (cityA2 != null && (str4 = cityA2.code) != null) {
            str5 = str4;
        }
        map.put("shipToCityCode", str5);
        return map;
    }

    public final void f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1007481129")) {
            iSurgeon.surgeon$dispatch("-1007481129", new Object[]{this});
        } else if (TextUtils.isEmpty(ib0.a.c().n("app_first_start_time", CodeInputView.EMPTY_TEXT))) {
            ib0.a.c().A("app_first_start_time", new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()).format(new Date()));
        }
    }

    public final void g() {
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1583668473")) {
            iSurgeon.surgeon$dispatch("1583668473", new Object[]{this});
            return;
        }
        HashMap map = new HashMap(8);
        String strG = tg0.e.q().g();
        kotlin.jvm.internal.i.e(strG, "getInstance().countryCode");
        map.put("country", strG);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1717144860")) {
            str = (String) iSurgeon2.surgeon$dispatch("1717144860", new Object[]{this});
        } else {
            String[] strArr = Build.SUPPORTED_ABIS;
            String str2 = (strArr == null || strArr.length == 0) ? CodeInputView.EMPTY_TEXT : strArr[0];
            if (TextUtils.isEmpty(str2)) {
                str2 = "armeabi";
            }
            if (kotlin.text.t.m(str2, "x86", true) || kotlin.text.t.m(str2, "x86_64", true)) {
                str = "X86_CTRL";
            } else {
                str = (kotlin.text.t.m(str2, "mips", true) || kotlin.text.t.m(str2, "mips64", true)) ? "MIPS_CTRL" : "ARMEABI_CTRL";
            }
        }
        com.aliexpress.service.utils.l.e(MainActivity.MY_LOG_TAG, kotlin.jvm.internal.i.l(str, "Cpu Type: "), new Object[0]);
        ke.i.u(str, map);
    }

    public final void h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1956789208")) {
            iSurgeon.surgeon$dispatch("1956789208", new Object[]{this});
            return;
        }
        try {
            zg0.a.c("ae_dynamic_data_switch", new s0());
            boolean zA = ib0.a.c().a("ae_dynamic_data_switch", false);
            IUgcAdapterService iUgcAdapterServiceFindInFeature$default = UgcAdapterServiceFinder.findInFeature$default(UgcAdapterServiceFinder.INSTANCE, false, 1, (Object) null);
            if (iUgcAdapterServiceFindInFeature$default == null) {
                return;
            }
            iUgcAdapterServiceFindInFeature$default.setDynamicDataEngineEnable(Boolean.valueOf(zA));
        } catch (Exception unused) {
        }
    }

    public final void i() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "490776420")) {
            iSurgeon.surgeon$dispatch("490776420", new Object[]{this});
        } else {
            try {
                zg0.a.c("ae_live_preload_switch", new r0());
            } catch (Exception unused) {
            }
        }
    }

    @SuppressLint({"ApplySharedPref"})
    public final void j() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "732521813")) {
            iSurgeon.surgeon$dispatch("732521813", new Object[]{this});
        } else {
            zg0.a.c("safemode", new q0());
        }
    }
}
