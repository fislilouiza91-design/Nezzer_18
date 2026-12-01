package anet.channel;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Process;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import anet.channel.entity.ENV;
import anet.channel.util.ALog;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.ta.utdid2.device.UTDevice;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Context f3834a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static String f3838e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static String f3839f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static String f3840g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static String f3842i;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static volatile long f3845l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static String f3846m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static String f3847n;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static ENV f3835b = ENV.ONLINE;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static String f3836c = CodeInputView.EMPTY_TEXT;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static String f3837d = CodeInputView.EMPTY_TEXT;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static String f3841h = "US";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static volatile boolean f3843j = true;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static SharedPreferences f3844k = null;

    public static void A(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1420758664")) {
            iSurgeon.surgeon$dispatch("-1420758664", new Object[]{str, str2});
            return;
        }
        if (!TextUtils.isEmpty(str2)) {
            f3840g = str2;
            t(str2);
            ALog.f("awcn.GlobalAppRuntimeInfo", "setUserIdAndCountry", null, "country", str2);
        }
        String str3 = f3839f;
        if (str3 == null || !str3.equals(str)) {
            f3839f = str;
            ALog.f("awcn.GlobalAppRuntimeInfo", "setUserIdAndCountry forceRefreshStrategy", null, "userId", str);
            anet.channel.strategy.n.a().d(r3.g.f().e());
            SharedPreferences sharedPreferences = f3844k;
            if (sharedPreferences != null) {
                sharedPreferences.edit().putString("UserId", str).apply();
            }
        }
    }

    public static void B(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "910598219")) {
            iSurgeon.surgeon$dispatch("910598219", new Object[]{str});
            return;
        }
        String str2 = f3842i;
        if (str2 == null || !str2.equals(str)) {
            f3842i = str;
        }
    }

    public static String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1927026953") ? (String) iSurgeon.surgeon$dispatch("1927026953", new Object[0]) : f3847n;
    }

    public static String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1001105022") ? (String) iSurgeon.surgeon$dispatch("-1001105022", new Object[0]) : f3846m;
    }

    public static CopyOnWriteArrayList<String> c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "277871594")) {
            return (CopyOnWriteArrayList) iSurgeon.surgeon$dispatch("277871594", new Object[0]);
        }
        return null;
    }

    public static Context d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "756999710") ? (Context) iSurgeon.surgeon$dispatch("756999710", new Object[0]) : f3834a;
    }

    public static String e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1876931745") ? (String) iSurgeon.surgeon$dispatch("1876931745", new Object[0]) : f3841h;
    }

    public static String f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1125134145") ? (String) iSurgeon.surgeon$dispatch("1125134145", new Object[0]) : f3837d;
    }

    public static ENV g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2092265767") ? (ENV) iSurgeon.surgeon$dispatch("-2092265767", new Object[0]) : f3835b;
    }

    @Deprecated
    public static long h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "376704140") ? ((Long) iSurgeon.surgeon$dispatch("376704140", new Object[0])).longValue() : f3845l;
    }

    public static String i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1697320796") ? (String) iSurgeon.surgeon$dispatch("-1697320796", new Object[0]) : f3840g;
    }

    public static String j() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1578821542") ? (String) iSurgeon.surgeon$dispatch("1578821542", new Object[0]) : f3838e;
    }

    public static String k() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-558356783") ? (String) iSurgeon.surgeon$dispatch("-558356783", new Object[0]) : f3839f;
    }

    public static String l() {
        Context context;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1888670091")) {
            return (String) iSurgeon.surgeon$dispatch("1888670091", new Object[0]);
        }
        if (f3842i == null && (context = f3834a) != null) {
            f3842i = UTDevice.getUtdid(context);
        }
        return f3842i;
    }

    public static boolean m() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1708703574")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1708703574", new Object[0])).booleanValue();
        }
        if (f3834a == null) {
            return true;
        }
        return f3843j;
    }

    public static boolean n() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "88438094")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("88438094", new Object[0])).booleanValue();
        }
        return m() && u3.d.f16347b > 0;
    }

    public static boolean o() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "545570011")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("545570011", new Object[0])).booleanValue();
        }
        if (TextUtils.isEmpty(f3836c) || TextUtils.isEmpty(f3837d)) {
            return true;
        }
        return f3836c.equalsIgnoreCase(f3837d);
    }

    public static boolean p() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "115215314")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("115215314", new Object[0])).booleanValue();
        }
        if (TextUtils.isEmpty(f3836c) || TextUtils.isEmpty(f3837d)) {
            return false;
        }
        return f3836c.equalsIgnoreCase(f3837d);
    }

    public static void q(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1786798603")) {
            iSurgeon.surgeon$dispatch("-1786798603", new Object[]{str});
        } else {
            f3847n = str;
        }
    }

    public static void r(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-277847559")) {
            iSurgeon.surgeon$dispatch("-277847559", new Object[]{Boolean.valueOf(z10)});
        } else {
            f3843j = z10;
        }
    }

    public static void s(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1741439190")) {
            iSurgeon.surgeon$dispatch("1741439190", new Object[]{context});
            return;
        }
        f3834a = context;
        if (context != null) {
            if (TextUtils.isEmpty(f3837d)) {
                f3837d = u3.s.e(context, Process.myPid());
            }
            if (TextUtils.isEmpty(f3836c)) {
                f3836c = u3.s.c(context);
            }
            if (f3844k == null) {
                SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
                f3844k = defaultSharedPreferences;
                f3839f = defaultSharedPreferences.getString("UserId", null);
                String string = f3844k.getString("UserCountry", null);
                if (string != null) {
                    f3841h = string;
                }
            }
            ALog.e("awcn.GlobalAppRuntimeInfo", CodeInputView.EMPTY_TEXT, null, "CurrentProcess", f3837d, "TargetProcess", f3836c);
        }
    }

    public static void t(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "734055669")) {
            iSurgeon.surgeon$dispatch("734055669", new Object[]{str});
            return;
        }
        if (TextUtils.isEmpty(str) || f3841h.equals(str)) {
            return;
        }
        f3841h = str;
        ALog.f("awcn.GlobalAppRuntimeInfo", "setCountry", null, "country", str);
        if (f3844k == null) {
            f3844k = PreferenceManager.getDefaultSharedPreferences(f3834a);
        }
        f3844k.edit().putString("UserCountry", str).apply();
    }

    public static void u(Application application) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "266889909")) {
            iSurgeon.surgeon$dispatch("266889909", new Object[]{application});
        } else if (application != null) {
            f3834a = application;
        }
    }

    public static void v(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1402313405")) {
            iSurgeon.surgeon$dispatch("1402313405", new Object[]{str});
        } else {
            f3837d = str;
        }
    }

    public static void w(ENV env) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1398944371")) {
            iSurgeon.surgeon$dispatch("-1398944371", new Object[]{env});
        } else {
            f3835b = env;
        }
    }

    @Deprecated
    public static void x(long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-296290248")) {
            iSurgeon.surgeon$dispatch("-296290248", new Object[]{Long.valueOf(j10)});
        } else {
            f3845l = j10;
        }
    }

    public static void y(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1406070776")) {
            iSurgeon.surgeon$dispatch("1406070776", new Object[]{str});
            return;
        }
        String strSubstring = null;
        ALog.f("awcn.GlobalAppRuntimeInfo", "setTtid", null, "ttid", str);
        f3838e = str;
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            int iIndexOf = str.indexOf("@");
            String strSubstring2 = iIndexOf != -1 ? str.substring(0, iIndexOf) : null;
            String strSubstring3 = str.substring(iIndexOf + 1);
            int iLastIndexOf = strSubstring3.lastIndexOf("_");
            if (iLastIndexOf != -1) {
                String strSubstring4 = strSubstring3.substring(0, iLastIndexOf);
                strSubstring = strSubstring3.substring(iLastIndexOf + 1);
                strSubstring3 = strSubstring4;
            }
            f3846m = strSubstring;
            r3.a.g(strSubstring3, strSubstring, strSubstring2);
        } catch (Exception unused) {
        }
    }

    public static void z(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1524283091")) {
            iSurgeon.surgeon$dispatch("-1524283091", new Object[]{str});
            return;
        }
        String str2 = f3839f;
        if (str2 == null || !str2.equals(str)) {
            f3839f = str;
            anet.channel.strategy.n.a().f(r3.c.a());
            SharedPreferences sharedPreferences = f3844k;
            if (sharedPreferences != null) {
                sharedPreferences.edit().putString("UserId", str).apply();
            }
        }
    }
}
