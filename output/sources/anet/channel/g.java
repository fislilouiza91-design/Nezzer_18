package anet.channel;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Process;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import anet.channel.entity.ENV;
import anet.channel.util.ALog;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.ta.utdid2.device.UTDevice;
import com.taobao.ju.track.param.BaseParamBuilder;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Context f4362a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static String f4366e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static String f4367f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static String f4368g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static String f4370i;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static volatile long f4373l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static String f4374m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static String f4375n;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static ENV f4363b = ENV.ONLINE;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static String f4364c = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static String f4365d = "";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static String f4369h = "US";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static volatile boolean f4371j = true;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static SharedPreferences f4372k = null;

    public static void A(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1420758664")) {
            iSurgeon.surgeon$dispatch("-1420758664", new Object[]{str, str2});
            return;
        }
        if (!TextUtils.isEmpty(str2)) {
            f4368g = str2;
            t(str2);
            ALog.f("awcn.GlobalAppRuntimeInfo", "setUserIdAndCountry", null, "country", str2);
        }
        String str3 = f4367f;
        if (str3 == null || !str3.equals(str)) {
            f4367f = str;
            ALog.f("awcn.GlobalAppRuntimeInfo", "setUserIdAndCountry forceRefreshStrategy", null, "userId", str);
            anet.channel.strategy.n.a().d(r3.g.f().e());
            SharedPreferences sharedPreferences = f4372k;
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
        String str2 = f4370i;
        if (str2 == null || !str2.equals(str)) {
            f4370i = str;
        }
    }

    public static String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1927026953") ? (String) iSurgeon.surgeon$dispatch("1927026953", new Object[0]) : f4375n;
    }

    public static String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1001105022") ? (String) iSurgeon.surgeon$dispatch("-1001105022", new Object[0]) : f4374m;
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
        return InstrumentAPI.support(iSurgeon, "756999710") ? (Context) iSurgeon.surgeon$dispatch("756999710", new Object[0]) : f4362a;
    }

    public static String e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1876931745") ? (String) iSurgeon.surgeon$dispatch("1876931745", new Object[0]) : f4369h;
    }

    public static String f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1125134145") ? (String) iSurgeon.surgeon$dispatch("1125134145", new Object[0]) : f4365d;
    }

    public static ENV g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2092265767") ? (ENV) iSurgeon.surgeon$dispatch("-2092265767", new Object[0]) : f4363b;
    }

    @Deprecated
    public static long h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "376704140") ? ((Long) iSurgeon.surgeon$dispatch("376704140", new Object[0])).longValue() : f4373l;
    }

    public static String i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1697320796") ? (String) iSurgeon.surgeon$dispatch("-1697320796", new Object[0]) : f4368g;
    }

    public static String j() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1578821542") ? (String) iSurgeon.surgeon$dispatch("1578821542", new Object[0]) : f4366e;
    }

    public static String k() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-558356783") ? (String) iSurgeon.surgeon$dispatch("-558356783", new Object[0]) : f4367f;
    }

    public static String l() {
        Context context;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1888670091")) {
            return (String) iSurgeon.surgeon$dispatch("1888670091", new Object[0]);
        }
        if (f4370i == null && (context = f4362a) != null) {
            f4370i = UTDevice.getUtdid(context);
        }
        return f4370i;
    }

    public static boolean m() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1708703574")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1708703574", new Object[0])).booleanValue();
        }
        if (f4362a == null) {
            return true;
        }
        return f4371j;
    }

    public static boolean n() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "88438094")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("88438094", new Object[0])).booleanValue();
        }
        return m() && u3.d.f70274b > 0;
    }

    public static boolean o() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "545570011")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("545570011", new Object[0])).booleanValue();
        }
        if (TextUtils.isEmpty(f4364c) || TextUtils.isEmpty(f4365d)) {
            return true;
        }
        return f4364c.equalsIgnoreCase(f4365d);
    }

    public static boolean p() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "115215314")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("115215314", new Object[0])).booleanValue();
        }
        if (TextUtils.isEmpty(f4364c) || TextUtils.isEmpty(f4365d)) {
            return false;
        }
        return f4364c.equalsIgnoreCase(f4365d);
    }

    public static void q(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1786798603")) {
            iSurgeon.surgeon$dispatch("-1786798603", new Object[]{str});
        } else {
            f4375n = str;
        }
    }

    public static void r(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-277847559")) {
            iSurgeon.surgeon$dispatch("-277847559", new Object[]{Boolean.valueOf(z12)});
        } else {
            f4371j = z12;
        }
    }

    public static void s(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1741439190")) {
            iSurgeon.surgeon$dispatch("1741439190", new Object[]{context});
            return;
        }
        f4362a = context;
        if (context != null) {
            if (TextUtils.isEmpty(f4365d)) {
                f4365d = u3.s.e(context, Process.myPid());
            }
            if (TextUtils.isEmpty(f4364c)) {
                f4364c = u3.s.c(context);
            }
            if (f4372k == null) {
                SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
                f4372k = defaultSharedPreferences;
                f4367f = defaultSharedPreferences.getString("UserId", null);
                String string = f4372k.getString("UserCountry", null);
                if (string != null) {
                    f4369h = string;
                }
            }
            ALog.e("awcn.GlobalAppRuntimeInfo", "", null, "CurrentProcess", f4365d, "TargetProcess", f4364c);
        }
    }

    public static void t(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "734055669")) {
            iSurgeon.surgeon$dispatch("734055669", new Object[]{str});
            return;
        }
        if (TextUtils.isEmpty(str) || f4369h.equals(str)) {
            return;
        }
        f4369h = str;
        ALog.f("awcn.GlobalAppRuntimeInfo", "setCountry", null, "country", str);
        if (f4372k == null) {
            f4372k = PreferenceManager.getDefaultSharedPreferences(f4362a);
        }
        f4372k.edit().putString("UserCountry", str).apply();
    }

    public static void u(Application application) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "266889909")) {
            iSurgeon.surgeon$dispatch("266889909", new Object[]{application});
        } else if (application != null) {
            f4362a = application;
        }
    }

    public static void v(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1402313405")) {
            iSurgeon.surgeon$dispatch("1402313405", new Object[]{str});
        } else {
            f4365d = str;
        }
    }

    public static void w(ENV env) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1398944371")) {
            iSurgeon.surgeon$dispatch("-1398944371", new Object[]{env});
        } else {
            f4363b = env;
        }
    }

    @Deprecated
    public static void x(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-296290248")) {
            iSurgeon.surgeon$dispatch("-296290248", new Object[]{Long.valueOf(j12)});
        } else {
            f4373l = j12;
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
        f4366e = str;
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            int iIndexOf = str.indexOf("@");
            String strSubstring2 = iIndexOf != -1 ? str.substring(0, iIndexOf) : null;
            String strSubstring3 = str.substring(iIndexOf + 1);
            int iLastIndexOf = strSubstring3.lastIndexOf(BaseParamBuilder.DIVIDER);
            if (iLastIndexOf != -1) {
                String strSubstring4 = strSubstring3.substring(0, iLastIndexOf);
                strSubstring = strSubstring3.substring(iLastIndexOf + 1);
                strSubstring3 = strSubstring4;
            }
            f4374m = strSubstring;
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
        String str2 = f4367f;
        if (str2 == null || !str2.equals(str)) {
            f4367f = str;
            anet.channel.strategy.n.a().f(r3.c.a());
            SharedPreferences sharedPreferences = f4372k;
            if (sharedPreferences != null) {
                sharedPreferences.edit().putString("UserId", str).apply();
            }
        }
    }
}
