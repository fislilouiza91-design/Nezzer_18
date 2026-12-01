package tg0;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.LocaleList;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.apibase.util.LanguageUtil;
import com.aliexpress.framework.pojo.MailingAddress;
import com.taobao.ju.track.param.BaseParamBuilder;
import com.taobao.tao.messagekit.core.Contants.Constant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class i implements LanguageUtil.LanguageInterface {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static String f69202e = "en";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static i f69203f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String[] f69204g = {"en", "ru", "pt", "es", "id", "tr", "fr", "de", "it", "th", "he", "ja", "ko", "pl", "nl", "ar", "vi", "uk", "sv", "fi", Constant.Monitor.C_CONSUME_SUCCESS, "da", "hu", "no", "zh", "sr", "sw", "si", "ur", "bn", "ne"};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String[] f69205h = {"zh", "zh_TW", "zh_HK"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f69206a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Locale f69207b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String[] f69208c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Context f69209d;

    /* JADX WARN: Code duplicated, block: B:34:0x0099  */
    public i(@NonNull Context context) {
        String strN;
        String str;
        boolean zBooleanValue = false;
        context = context == null ? com.aidc.immortal.a.f8351a : context;
        this.f69209d = context;
        this.f69208c = f();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "132708199")) {
            iSurgeon.surgeon$dispatch("132708199", new Object[]{this});
            return;
        }
        String str2 = null;
        if (context == null) {
            try {
                context = com.aidc.immortal.a.f8351a;
            } catch (Exception unused) {
                strN = null;
            }
        }
        strN = ib0.a.d(context).n("language", null);
        if (strN != null) {
            try {
                String strG = e.q().g();
                List<String> listH = h(strG);
                if (l() || m()) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-115733246")) {
                        str2 = (String) iSurgeon2.surgeon$dispatch("-115733246", new Object[]{this, strN});
                    } else if (strN.contains(BaseParamBuilder.DIVIDER)) {
                        String[] strArrSplit = strN.split(BaseParamBuilder.DIVIDER);
                        if (strArrSplit.length > 1) {
                            str2 = strArrSplit[0];
                        }
                    } else {
                        str2 = strN;
                    }
                    if (listH.contains(strN) || listH.contains(str2)) {
                        return;
                    }
                    ib0.a.c().A("language", "en_" + strG);
                    return;
                }
                return;
            } catch (Exception e12) {
                e12.printStackTrace();
                return;
            }
        }
        Locale locale = Locale.getDefault();
        String strD = d();
        String[] strArrF = f();
        this.f69208c = strArrF;
        if (strArrF != null) {
            for (String str3 : strArrF) {
                if (locale.getLanguage().equals(new Locale(str3).getLanguage())) {
                    strD = str3;
                    break;
                }
            }
        }
        if ("zh".equalsIgnoreCase(strD)) {
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-1940692057")) {
                str = (String) iSurgeon3.surgeon$dispatch("-1940692057", new Object[]{locale});
            } else {
                String country = locale.getCountry();
                if ("TW".equalsIgnoreCase(country)) {
                    strD = "zh_TW";
                } else if ("HK".equalsIgnoreCase(country) || "MO".equalsIgnoreCase(country)) {
                    str = "zh_HK";
                } else if ("Hant".equalsIgnoreCase(locale.getScript())) {
                    strD = "zh_TW";
                } else {
                    strD = "zh";
                }
            }
            strD = str;
        }
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "1549699470")) {
            zBooleanValue = ((Boolean) iSurgeon4.surgeon$dispatch("1549699470", new Object[]{strD})).booleanValue();
        } else if (strD != null) {
            String[] strArr = f69205h;
            for (int i12 = 0; i12 < 3; i12++) {
                if (strArr[i12].equals(strD)) {
                    zBooleanValue = true;
                    break;
                }
            }
        }
        ib0.a.c().A("language", zBooleanValue ? d() : strD);
    }

    public static String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2131781078") ? (String) iSurgeon.surgeon$dispatch("-2131781078", new Object[0]) : MailingAddress.TARGET_LANG_EN;
    }

    public static i e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-238460446")) {
            return (i) iSurgeon.surgeon$dispatch("-238460446", new Object[0]);
        }
        if (f69203f == null) {
            synchronized (i.class) {
                try {
                    if (f69203f == null) {
                        f69203f = new i(com.aidc.immortal.a.f8351a);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f69203f;
    }

    @NonNull
    public static List<String> h(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "48880212")) {
            return (List) iSurgeon.surgeon$dispatch("48880212", new Object[]{str});
        }
        ib0.a aVarE = ib0.a.e("language");
        String strN = aVarE.n("language_mapping_v2_" + str, null);
        if (!TextUtils.isEmpty(strN)) {
            return Arrays.asList(strN.split(","));
        }
        String strN2 = aVarE.n("language_mapping_" + str, null);
        return TextUtils.isEmpty(strN2) ? new ArrayList() : Arrays.asList(strN2.split(BaseParamBuilder.DIVIDER));
    }

    public static String i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "524740088") ? (String) iSurgeon.surgeon$dispatch("524740088", new Object[0]) : f69202e;
    }

    public static void k(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1755562973")) {
            iSurgeon.surgeon$dispatch("-1755562973", new Object[]{context});
            return;
        }
        if (f69203f == null) {
            synchronized (i.class) {
                try {
                    if (f69203f == null) {
                        f69203f = new i(context);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public static boolean l() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1516737664") ? ((Boolean) iSurgeon.surgeon$dispatch("1516737664", new Object[0])).booleanValue() : ib0.a.e("language").a("language_switch", false);
    }

    public static boolean m() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1350225916") ? ((Boolean) iSurgeon.surgeon$dispatch("1350225916", new Object[0])).booleanValue() : ib0.a.e("language").a("is_language_mapping_success", false);
    }

    public static String n(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-949204701")) {
            return (String) iSurgeon.surgeon$dispatch("-949204701", new Object[]{str});
        }
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        String[] strArrSplit = str.split(BaseParamBuilder.DIVIDER);
        if (strArrSplit.length <= 1) {
            return strArrSplit[0].toLowerCase();
        }
        return strArrSplit[0].toLowerCase() + BaseParamBuilder.DIVIDER + strArrSplit[1].toUpperCase();
    }

    public static void o(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1272157414")) {
            iSurgeon.surgeon$dispatch("1272157414", new Object[]{str});
        } else {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            f69202e = str;
        }
    }

    public static Context q(Context context, Locale locale) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-930636413")) {
            return (Context) iSurgeon.surgeon$dispatch("-930636413", new Object[]{context, locale});
        }
        try {
            Resources resources = context.getResources();
            Configuration configuration = resources.getConfiguration();
            if (Build.VERSION.SDK_INT < 24) {
                configuration.locale = locale;
                resources.updateConfiguration(configuration, resources.getDisplayMetrics());
                return context;
            }
            configuration.setLocale(locale);
            com.alibaba.sky.auth.snsuser.ui.c.b();
            LocaleList localeListB = com.alibaba.sky.auth.snsuser.ui.b.b(new Locale[]{locale});
            LocaleList.setDefault(localeListB);
            configuration.setLocales(localeListB);
            return context.createConfigurationContext(configuration);
        } catch (Exception unused) {
        }
    }

    public final void a(Resources resources, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "672156761")) {
            iSurgeon.surgeon$dispatch("672156761", new Object[]{this, resources, str});
            return;
        }
        try {
            Configuration configuration = resources.getConfiguration();
            DisplayMetrics displayMetrics = resources.getDisplayMetrics();
            Locale localeC = c();
            configuration.locale = localeC;
            if (localeC == null) {
                configuration.locale = Locale.getDefault();
            }
            configuration.setLayoutDirection(configuration.locale);
            resources.updateConfiguration(configuration, displayMetrics);
        } catch (Exception e12) {
            com.aliexpress.service.utils.l.d("", e12, new Object[0]);
        }
    }

    public final synchronized void b(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1964703826")) {
            iSurgeon.surgeon$dispatch("1964703826", new Object[]{this, str});
            return;
        }
        if (this.f69206a != null) {
            try {
                this.f69206a = this.f69206a.split(BaseParamBuilder.DIVIDER)[0] + BaseParamBuilder.DIVIDER + str;
            } catch (Exception e12) {
                com.aliexpress.service.utils.l.c("LanguageManager", e12.toString(), new Object[0]);
            }
        }
    }

    public final synchronized Locale c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "998955417")) {
            return (Locale) iSurgeon.surgeon$dispatch("998955417", new Object[]{this});
        }
        String[] strArrSplit = com.aliexpress.framework.pojo.Locale.getLocale(g()).split(BaseParamBuilder.DIVIDER);
        String str = strArrSplit[0];
        String str2 = strArrSplit.length > 1 ? strArrSplit[1] : "";
        Locale locale = this.f69207b;
        if (locale == null || !locale.getLanguage().equalsIgnoreCase(str) || !this.f69207b.getCountry().equalsIgnoreCase(str2)) {
            this.f69207b = new Locale(str, str2);
        }
        return this.f69207b;
    }

    public final String[] f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "427710409")) {
            return (String[]) iSurgeon.surgeon$dispatch("427710409", new Object[]{this});
        }
        if (this.f69208c == null) {
            this.f69208c = f69204g;
        }
        return this.f69208c;
    }

    public final String g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "197270156")) {
            return (String) iSurgeon.surgeon$dispatch("197270156", new Object[]{this});
        }
        Context context = this.f69209d;
        if (context == null) {
            context = com.aidc.immortal.a.f8351a;
        }
        return ib0.a.d(context).n("language", d());
    }

    @Override // com.aliexpress.common.apibase.util.LanguageUtil.LanguageInterface
    public final synchronized String getAppLanguage() {
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1914094092")) {
            return (String) iSurgeon.surgeon$dispatch("-1914094092", new Object[]{this});
        }
        String str2 = this.f69206a;
        if (str2 != null) {
            return str2;
        }
        String strD = d();
        try {
            Context context = this.f69209d;
            if (context == null) {
                context = com.aidc.immortal.a.f8351a;
            }
            String strN = ib0.a.d(context).n("language", strD);
            if (j(strN)) {
                str = strN.split(BaseParamBuilder.DIVIDER)[0] + BaseParamBuilder.DIVIDER + e.q().g();
            } else {
                str = "en_" + e.q().g();
            }
            strD = str;
            this.f69206a = strD;
        } catch (Exception e12) {
            com.aliexpress.service.utils.l.c("LanguageManager", e12.toString(), new Object[0]);
        }
        return strD;
    }

    public final boolean j(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "810138147")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("810138147", new Object[]{this, str})).booleanValue();
        }
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String str2 = str.split(BaseParamBuilder.DIVIDER)[0];
        String[] strArrF = f();
        this.f69208c = strArrF;
        if (strArrF != null && !TextUtils.isEmpty(str2)) {
            for (String str3 : this.f69208c) {
                if (str2.equalsIgnoreCase(str3)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void p(Resources resources, String str) {
        boolean zBooleanValue;
        String strN;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "828707212")) {
            iSurgeon.surgeon$dispatch("828707212", new Object[]{this, str, resources});
            return;
        }
        if (!j(str)) {
            str = "en";
        }
        boolean z12 = str != null ? !str.equalsIgnoreCase(this.f69206a) : false;
        synchronized (this) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1507325950")) {
                iSurgeon2.surgeon$dispatch("-1507325950", new Object[]{this, str});
            } else {
                String strG = e.q().g();
                String str2 = str.split(BaseParamBuilder.DIVIDER)[0];
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "-1277160694")) {
                    zBooleanValue = ((Boolean) iSurgeon3.surgeon$dispatch("-1277160694", new Object[]{str})).booleanValue();
                } else {
                    zBooleanValue = str.contains(BaseParamBuilder.DIVIDER);
                }
                if (zBooleanValue) {
                    strN = n(str);
                } else {
                    strN = str2 + BaseParamBuilder.DIVIDER + strG;
                }
                this.f69206a = str2 + BaseParamBuilder.DIVIDER + strG;
                ISurgeon iSurgeon4 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon4, "1841787741")) {
                    iSurgeon4.surgeon$dispatch("1841787741", new Object[]{this, strN});
                } else {
                    ib0.a.c().A("language", strN);
                }
            }
        }
        a(resources, str);
        ISurgeon iSurgeon5 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon5, "-1477982786")) {
            iSurgeon5.surgeon$dispatch("-1477982786", new Object[]{this});
        } else {
            try {
                Configuration configuration = new Configuration();
                Locale localeC = e().c();
                if (Build.VERSION.SDK_INT >= 24) {
                    configuration.setLocale(localeC);
                    com.alibaba.sky.auth.snsuser.ui.c.b();
                    LocaleList localeListB = com.alibaba.sky.auth.snsuser.ui.b.b(new Locale[]{localeC});
                    LocaleList.setDefault(localeListB);
                    configuration.setLocales(localeListB);
                } else {
                    configuration.locale = localeC;
                }
                com.aidc.immortal.a.f8351a.getResources().updateConfiguration(configuration, null);
            } catch (Exception e12) {
                com.aliexpress.service.utils.l.d("LanguageManager", e12, new Object[0]);
            }
        }
        if (z12) {
            l2.a.b(com.aidc.immortal.a.f8351a).d(new Intent("language_changed_broadcast_event"));
        }
    }
}
