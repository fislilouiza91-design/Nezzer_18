package u3;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import anet.channel.util.ALog;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile boolean f70247a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile w2.b f70248b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final AtomicBoolean f70249c = new AtomicBoolean(false);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static AtomicBoolean f70250d = new AtomicBoolean(false);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static String f70251e = "aidc";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static String f70252f = "network";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static Boolean f70253g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static CopyOnWriteArrayList<String> f70254h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static Boolean f70255i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static Boolean f70256j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static Boolean f70257k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static Boolean f70258l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static Boolean f70259m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static Boolean f70260n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static Boolean f70261o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static Boolean f70262p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static Boolean f70263q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static Boolean f70264r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static Boolean f70265s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static Boolean f70266t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static Boolean f70267u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static long f70268v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static Boolean f70269w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static Context f70270x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final Handler f70271y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static int f70272z;

    /* JADX INFO: renamed from: u3.a$a, reason: collision with other inner class name */
    public static class RunnableC0980a implements Runnable {
        @Override // java.lang.Runnable
        public final void run() {
            ALog.f("awcn.ABSwitchUtils", "start updateABDataConfig", null, new Object[0]);
            a.a();
            a.b();
        }
    }

    public static class b implements Runnable {
        @Override // java.lang.Runnable
        public final void run() {
            ALog.f("awcn.ABSwitchUtils", "start updateABDataConfig async", null, new Object[0]);
            a.a();
            a.c();
        }
    }

    static {
        Boolean bool = Boolean.FALSE;
        f70255i = bool;
        f70256j = bool;
        Boolean bool2 = Boolean.TRUE;
        f70257k = bool2;
        f70258l = bool2;
        f70259m = bool2;
        f70260n = bool2;
        f70261o = bool2;
        f70262p = bool2;
        f70263q = bool2;
        f70264r = bool2;
        f70265s = bool;
        f70266t = bool2;
        f70267u = bool;
        f70268v = 0L;
        f70269w = null;
        f70271y = new Handler(Looper.getMainLooper());
        f70272z = 0;
    }

    public static void a() {
        Context context = f70270x;
        SharedPreferences.Editor editorEdit = (context == null ? null : context.getSharedPreferences("network_ab", 0)).edit();
        Boolean boolH = h("xquic_enable");
        if (boolH != null) {
            f70253g = boolH;
            editorEdit.putBoolean("xquic_enable", boolH.booleanValue());
            ALog.e("awcn.ABSwitchUtils", "updateABDataConfig, isXquicEnable: " + f70253g, null, new Object[0]);
        }
        String strF = f("okhttp_url_list");
        if (TextUtils.isEmpty(strF)) {
            editorEdit.remove("okhttp_url_list");
        } else {
            m(strF);
            editorEdit.putString("okhttp_url_list", strF);
            ALog.e("awcn.ABSwitchUtils", "updateABDataConfig, okhttpUrlList: " + strF, null, new Object[0]);
        }
        Boolean boolH2 = h("amdc_net_detect_sort_switch");
        if (boolH2 != null) {
            f70255i = boolH2;
            editorEdit.putBoolean("amdc_net_detect_sort_switch", boolH2.booleanValue());
            ALog.e("awcn.ABSwitchUtils", "updateABDataConfig,amdc_net_detect_sort_switch:" + boolH2, null, new Object[0]);
        }
        Boolean boolH3 = h("amdc_v7_switch2");
        if (boolH3 != null) {
            f70256j = boolH3;
            editorEdit.putBoolean("amdc_v7_switch2", boolH3.booleanValue());
            ALog.e("awcn.ABSwitchUtils", "updateABDataConfig,amdc_v7_switch2:" + boolH3, null, new Object[0]);
        }
        Boolean boolH4 = h("amdc_policy_opt");
        if (boolH4 != null) {
            f70257k = boolH4;
            editorEdit.putBoolean("amdc_policy_opt", boolH4.booleanValue());
            ALog.e("awcn.ABSwitchUtils", "updateABDataConfig,amdc_policy_opt:" + boolH4, null, new Object[0]);
        }
        Boolean boolH5 = h("h3_detect_opt_v2");
        if (boolH5 != null) {
            f70258l = boolH5;
            editorEdit.putBoolean("h3_detect_opt_v2", boolH5.booleanValue());
            ALog.e("awcn.ABSwitchUtils", "updateABDataConfig,h3_detect_opt_v2:" + boolH5, null, new Object[0]);
        }
        Boolean boolH6 = h("h3_heartbeat_opt");
        if (boolH6 != null) {
            f70259m = boolH6;
            editorEdit.putBoolean("h3_heartbeat_opt", boolH6.booleanValue());
            ALog.e("awcn.ABSwitchUtils", "updateABDataConfig,h3_heartbeat_opt:" + boolH6, null, new Object[0]);
        }
        Boolean boolH7 = h("h3_opt_v3");
        if (boolH7 != null) {
            f70260n = boolH7;
            editorEdit.putBoolean("h3_opt_v3", boolH7.booleanValue());
            ALog.e("awcn.ABSwitchUtils", "updateABDataConfig,h3_opt_v3:" + boolH7, null, new Object[0]);
        }
        Boolean boolH8 = h("h3_opt_v4");
        if (boolH8 != null) {
            f70261o = boolH8;
            editorEdit.putBoolean("h3_opt_v4", boolH8.booleanValue());
            ALog.e("awcn.ABSwitchUtils", "updateABDataConfig,h3_opt_v4:" + boolH8, null, new Object[0]);
        }
        Boolean boolH9 = h("preset_session_enable");
        if (boolH9 != null) {
            f70262p = boolH9;
            editorEdit.putBoolean("preset_session_enable", boolH9.booleanValue());
            ALog.e("awcn.ABSwitchUtils", "updateABDataConfig,preset_session_enable:" + boolH9, null, new Object[0]);
        }
        Boolean boolH10 = h("long_link_retry_enable");
        if (boolH10 != null) {
            f70263q = boolH10;
            editorEdit.putBoolean("long_link_retry_enable", boolH10.booleanValue());
            ALog.e("awcn.ABSwitchUtils", "updateABDataConfig,long_link_retry_enable:" + boolH10, null, new Object[0]);
        }
        Boolean boolH11 = h("timer_h3_create");
        if (boolH11 != null) {
            f70264r = boolH11;
            editorEdit.putBoolean("timer_h3_create", boolH11.booleanValue());
            ALog.e("awcn.ABSwitchUtils", "updateABDataConfig,timer_h3_create:" + boolH11, null, new Object[0]);
        }
        Boolean boolH12 = h("network_session_reuse_opt");
        if (boolH12 != null) {
            anet.channel.b.g3(boolH12.booleanValue());
            editorEdit.putBoolean("network_session_reuse_opt", boolH12.booleanValue());
            ALog.e("awcn.ABSwitchUtils", "updateABDataConfig,network_session_reuse_opt:" + boolH12, null, new Object[0]);
        }
        Boolean boolH13 = h("network_close_session_opt");
        if (boolH13 != null) {
            f70265s = boolH13;
            editorEdit.putBoolean("network_close_session_opt", boolH13.booleanValue());
            ALog.e("awcn.ABSwitchUtils", "updateABDataConfig,network_close_session_opt:" + boolH13, null, new Object[0]);
        }
        Boolean boolH14 = h("network_session_info_opt");
        if (boolH14 != null) {
            f70266t = boolH14;
            editorEdit.putBoolean("network_session_info_opt", boolH14.booleanValue());
            ALog.e("awcn.ABSwitchUtils", "updateABDataConfig,network_session_info_opt:" + boolH14, null, new Object[0]);
        }
        Boolean boolH15 = h("network_h2_first_opt");
        if (boolH15 != null) {
            f70267u = boolH15;
            editorEdit.putBoolean("network_h2_first_opt", boolH15.booleanValue());
            ALog.e("awcn.ABSwitchUtils", "updateABDataConfig,network_h2_first_opt:" + boolH15, null, new Object[0]);
        }
        String strF2 = f("net_full_low_latency_ping_time");
        if (strF2 != null) {
            try {
                long j12 = Long.parseLong(strF2);
                f70268v = j12;
                editorEdit.putLong("net_full_low_latency_ping_time", j12);
            } catch (Throwable unused) {
            }
            ALog.e("awcn.ABSwitchUtils", "updateABDataConfig,net_full_low_latency_ping_time:".concat(strF2), null, new Object[0]);
        }
        editorEdit.apply();
    }

    public static void b() {
        try {
            int i12 = f70272z;
            f70272z = i12 + 1;
            if (i12 < 3) {
                f70271y.postDelayed(new RunnableC0980a(), 5000L);
            }
        } catch (Throwable unused) {
        }
    }

    public static void c() {
        try {
            int i12 = f70272z;
            f70272z = i12 + 1;
            if (i12 < 3) {
                t3.b.h(new b(), 5000L, TimeUnit.MILLISECONDS);
            }
        } catch (Throwable unused) {
        }
    }

    public static long d() {
        if (!f70247a) {
            return 0L;
        }
        try {
            if (f70248b != null) {
                return f70248b.e(f70251e, f70252f);
            }
        } catch (Throwable unused) {
            ALog.e("awcn.ABSwitchUtils", "ABGlobal get error", null, new Object[0]);
            f70247a = false;
        }
        return 0L;
    }

    public static long e() {
        if (!f70247a) {
            return 0L;
        }
        try {
            if (f70248b != null) {
                return f70248b.c(f70251e, f70252f);
            }
            return 0L;
        } catch (Throwable unused) {
            ALog.e("awcn.ABSwitchUtils", "ABGlobal get error", null, new Object[0]);
            f70247a = false;
            return 0L;
        }
    }

    public static String f(String str) {
        if (f70247a) {
            try {
                if (f70248b != null) {
                    return f70248b.d(f70251e, f70252f, str);
                }
            } catch (Throwable unused) {
                ALog.e("awcn.ABSwitchUtils", "ABGlobal get error", null, new Object[0]);
                f70247a = false;
            }
        }
        return null;
    }

    public static void g(Context context) {
        if (context == null) {
            return;
        }
        if (context instanceof Application) {
            f70270x = context;
        } else {
            f70270x = context.getApplicationContext();
        }
        if (f70247a) {
            try {
                if (f70249c.compareAndSet(false, true)) {
                    try {
                        if ("com.alibaba.aliexpresshd".equals(anet.channel.g.f())) {
                            f70248b = new w2.a();
                            f70250d.set(true);
                        } else {
                            f70248b = new bu1.b();
                        }
                    } catch (Throwable th2) {
                        ALog.d("awcn.ABSwitchUtils", "iabTest init error", null, th2, new Object[0]);
                        f70248b = null;
                    }
                    if (f70248b != null) {
                        f70248b.b(f70251e, f70252f);
                    }
                    l();
                    t3.b.g(new u3.b());
                    if (anet.channel.b.L()) {
                        c();
                    } else {
                        b();
                    }
                }
            } catch (Throwable unused) {
                ALog.e("awcn.ABSwitchUtils", "AB register error", null, new Object[0]);
                f70247a = false;
            }
        }
    }

    public static Boolean h(String str) {
        if (f70247a) {
            try {
                if (f70248b != null) {
                    return f70248b.a(f70251e, f70252f, str);
                }
            } catch (Throwable unused) {
                ALog.e("awcn.ABSwitchUtils", "ABGlobal get error", null, new Object[0]);
                f70247a = false;
            }
        }
        return null;
    }

    public static boolean i() {
        if (anet.channel.b.Z0()) {
            return false;
        }
        return f70263q.booleanValue();
    }

    /* JADX WARN: Code duplicated, block: B:4:0x000d  */
    public static Boolean j() {
        Boolean boolA;
        if (f70247a) {
            try {
                if (f70248b != null) {
                    boolA = f70248b.a("aidc", "policyrace_android", "policyrace");
                } else {
                    boolA = null;
                }
            } catch (Throwable unused) {
                ALog.e("awcn.ABSwitchUtils", "ABGlobal get error", null, new Object[0]);
                f70247a = false;
            }
        } else {
            boolA = null;
        }
        if (boolA == null) {
            ALog.e("awcn.ABSwitchUtils", "isPolicyRaceOpened use sp value", null, "isPolicyRaceOpened", f70269w);
            return f70269w;
        }
        if (!boolA.equals(f70269w)) {
            f70269w = boolA;
            Context context = f70270x;
            (context == null ? null : context.getSharedPreferences("network_ab", 0)).edit().putBoolean("policyrace", boolA.booleanValue()).apply();
            ALog.e("awcn.ABSwitchUtils", "isPolicyRaceOpened update from ab", null, "isPolicyRaceOpened", f70269w);
        }
        return f70269w;
    }

    public static boolean k() {
        return f70262p.booleanValue();
    }

    public static void l() {
        Context context = f70270x;
        SharedPreferences sharedPreferences = context == null ? null : context.getSharedPreferences("network_ab", 0);
        f70253g = sharedPreferences.contains("xquic_enable") ? Boolean.valueOf(sharedPreferences.getBoolean("xquic_enable", false)) : null;
        ALog.e("awcn.ABSwitchUtils", "loadSPConfig, isXquicEnable: " + f70253g, null, new Object[0]);
        f70255i = Boolean.valueOf(sharedPreferences.getBoolean("amdc_net_detect_sort_switch", false));
        ALog.e("awcn.ABSwitchUtils", "loadSPConfig, amdc_net_detect_sort_switch:" + f70255i, null, new Object[0]);
        if (sharedPreferences.contains("amdc_v7_switch2")) {
            f70256j = Boolean.valueOf(sharedPreferences.getBoolean("amdc_v7_switch2", false));
            ALog.e("awcn.ABSwitchUtils", "loadSPConfig, amdc_v7_switch2:" + f70256j, null, new Object[0]);
        }
        f70257k = Boolean.valueOf(sharedPreferences.getBoolean("amdc_policy_opt", true));
        ALog.e("awcn.ABSwitchUtils", "loadSPConfig, amdc_policy_opt:" + f70257k, null, new Object[0]);
        f70258l = Boolean.valueOf(sharedPreferences.getBoolean("h3_detect_opt_v2", true));
        ALog.e("awcn.ABSwitchUtils", "loadSPConfig, h3_detect_opt_v2:" + f70258l, null, new Object[0]);
        f70259m = Boolean.valueOf(sharedPreferences.getBoolean("h3_heartbeat_opt", true));
        ALog.e("awcn.ABSwitchUtils", "loadSPConfig, h3_heartbeat_opt:" + f70259m, null, new Object[0]);
        f70260n = Boolean.valueOf(sharedPreferences.getBoolean("h3_opt_v3", true));
        ALog.e("awcn.ABSwitchUtils", "loadSPConfig, h3_opt_v3:" + f70260n, null, new Object[0]);
        f70261o = Boolean.valueOf(sharedPreferences.getBoolean("h3_opt_v4", true));
        ALog.e("awcn.ABSwitchUtils", "loadSPConfig, h3_opt_v4:" + f70261o, null, new Object[0]);
        if (sharedPreferences.contains("preset_session_enable")) {
            f70262p = Boolean.valueOf(sharedPreferences.getBoolean("preset_session_enable", true));
            ALog.e("awcn.ABSwitchUtils", "loadSPConfig, preset_session_enable:" + f70262p, null, new Object[0]);
        }
        if (sharedPreferences.contains("long_link_retry_enable")) {
            f70263q = Boolean.valueOf(sharedPreferences.getBoolean("long_link_retry_enable", true));
            ALog.e("awcn.ABSwitchUtils", "loadSPConfig, long_link_retry_enable:" + f70263q, null, new Object[0]);
        }
        if (sharedPreferences.contains("timer_h3_create")) {
            f70264r = Boolean.valueOf(sharedPreferences.getBoolean("timer_h3_create", true));
            ALog.e("awcn.ABSwitchUtils", "loadSPConfig, timer_h3_create:" + f70264r, null, new Object[0]);
        }
        if (sharedPreferences.contains("network_session_reuse_opt")) {
            boolean z12 = sharedPreferences.getBoolean("network_session_reuse_opt", false);
            anet.channel.b.g3(z12);
            ALog.e("awcn.ABSwitchUtils", "loadSPConfig, network_session_reuse_opt:" + z12, null, new Object[0]);
        }
        if (sharedPreferences.contains("network_close_session_opt")) {
            f70265s = Boolean.valueOf(sharedPreferences.getBoolean("network_close_session_opt", false));
            ALog.e("awcn.ABSwitchUtils", "loadSPConfig, network_close_session_opt:" + f70265s, null, new Object[0]);
        }
        if (sharedPreferences.contains("network_session_info_opt")) {
            f70266t = Boolean.valueOf(sharedPreferences.getBoolean("network_session_info_opt", true));
            ALog.e("awcn.ABSwitchUtils", "loadSPConfig, network_session_info_opt:" + f70266t, null, new Object[0]);
        }
        if (sharedPreferences.contains("network_h2_first_opt")) {
            f70267u = Boolean.valueOf(sharedPreferences.getBoolean("network_h2_first_opt", false));
            ALog.e("awcn.ABSwitchUtils", "loadSPConfig, network_h2_first_opt:" + f70267u, null, new Object[0]);
        }
        if (sharedPreferences.contains("net_full_low_latency_ping_time")) {
            f70268v = sharedPreferences.getLong("net_full_low_latency_ping_time", 0L);
            ALog.e("awcn.ABSwitchUtils", "loadSPConfig, net_full_low_latency_ping_time:" + f70268v, null, new Object[0]);
        }
        if (sharedPreferences.contains("policyrace")) {
            f70269w = Boolean.valueOf(sharedPreferences.getBoolean("policyrace", false));
            ALog.e("awcn.ABSwitchUtils", "loadSPConfig, policyrace:" + f70269w, null, new Object[0]);
        }
    }

    public static void m(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            CopyOnWriteArrayList<String> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            JSONArray jSONArray = new JSONArray(str);
            for (int i12 = 0; i12 < jSONArray.length(); i12++) {
                String string = jSONArray.getString(i12);
                if (!TextUtils.isEmpty(string)) {
                    copyOnWriteArrayList.add(string);
                }
            }
            f70254h = copyOnWriteArrayList;
        } catch (Exception e12) {
            ALog.d("awcn.ABSwitchUtils", "[load okhttpUrlList] error", null, e12, new Object[0]);
        }
    }
}
