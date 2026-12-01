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
    public static volatile boolean f16320a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile w2.b f16321b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final AtomicBoolean f16322c = new AtomicBoolean(false);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static AtomicBoolean f16323d = new AtomicBoolean(false);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static String f16324e = "aidc";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static String f16325f = "network";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static Boolean f16326g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static CopyOnWriteArrayList<String> f16327h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static Boolean f16328i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static Boolean f16329j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static Boolean f16330k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static Boolean f16331l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static Boolean f16332m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static Boolean f16333n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static Boolean f16334o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static Boolean f16335p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static Boolean f16336q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static Boolean f16337r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static Boolean f16338s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static Boolean f16339t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static Boolean f16340u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static long f16341v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static Boolean f16342w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static Context f16343x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final Handler f16344y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static int f16345z;

    /* JADX INFO: renamed from: u3.a$a, reason: collision with other inner class name */
    public static class RunnableC0204a implements Runnable {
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
        f16328i = bool;
        f16329j = bool;
        Boolean bool2 = Boolean.TRUE;
        f16330k = bool2;
        f16331l = bool2;
        f16332m = bool2;
        f16333n = bool2;
        f16334o = bool2;
        f16335p = bool2;
        f16336q = bool2;
        f16337r = bool2;
        f16338s = bool;
        f16339t = bool2;
        f16340u = bool;
        f16341v = 0L;
        f16342w = null;
        f16344y = new Handler(Looper.getMainLooper());
        f16345z = 0;
    }

    public static void a() {
        Context context = f16343x;
        SharedPreferences.Editor editorEdit = (context == null ? null : context.getSharedPreferences("network_ab", 0)).edit();
        Boolean boolH = h("xquic_enable");
        if (boolH != null) {
            f16326g = boolH;
            editorEdit.putBoolean("xquic_enable", boolH.booleanValue());
            ALog.e("awcn.ABSwitchUtils", "updateABDataConfig, isXquicEnable: " + f16326g, null, new Object[0]);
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
            f16328i = boolH2;
            editorEdit.putBoolean("amdc_net_detect_sort_switch", boolH2.booleanValue());
            ALog.e("awcn.ABSwitchUtils", "updateABDataConfig,amdc_net_detect_sort_switch:" + boolH2, null, new Object[0]);
        }
        Boolean boolH3 = h("amdc_v7_switch2");
        if (boolH3 != null) {
            f16329j = boolH3;
            editorEdit.putBoolean("amdc_v7_switch2", boolH3.booleanValue());
            ALog.e("awcn.ABSwitchUtils", "updateABDataConfig,amdc_v7_switch2:" + boolH3, null, new Object[0]);
        }
        Boolean boolH4 = h("amdc_policy_opt");
        if (boolH4 != null) {
            f16330k = boolH4;
            editorEdit.putBoolean("amdc_policy_opt", boolH4.booleanValue());
            ALog.e("awcn.ABSwitchUtils", "updateABDataConfig,amdc_policy_opt:" + boolH4, null, new Object[0]);
        }
        Boolean boolH5 = h("h3_detect_opt_v2");
        if (boolH5 != null) {
            f16331l = boolH5;
            editorEdit.putBoolean("h3_detect_opt_v2", boolH5.booleanValue());
            ALog.e("awcn.ABSwitchUtils", "updateABDataConfig,h3_detect_opt_v2:" + boolH5, null, new Object[0]);
        }
        Boolean boolH6 = h("h3_heartbeat_opt");
        if (boolH6 != null) {
            f16332m = boolH6;
            editorEdit.putBoolean("h3_heartbeat_opt", boolH6.booleanValue());
            ALog.e("awcn.ABSwitchUtils", "updateABDataConfig,h3_heartbeat_opt:" + boolH6, null, new Object[0]);
        }
        Boolean boolH7 = h("h3_opt_v3");
        if (boolH7 != null) {
            f16333n = boolH7;
            editorEdit.putBoolean("h3_opt_v3", boolH7.booleanValue());
            ALog.e("awcn.ABSwitchUtils", "updateABDataConfig,h3_opt_v3:" + boolH7, null, new Object[0]);
        }
        Boolean boolH8 = h("h3_opt_v4");
        if (boolH8 != null) {
            f16334o = boolH8;
            editorEdit.putBoolean("h3_opt_v4", boolH8.booleanValue());
            ALog.e("awcn.ABSwitchUtils", "updateABDataConfig,h3_opt_v4:" + boolH8, null, new Object[0]);
        }
        Boolean boolH9 = h("preset_session_enable");
        if (boolH9 != null) {
            f16335p = boolH9;
            editorEdit.putBoolean("preset_session_enable", boolH9.booleanValue());
            ALog.e("awcn.ABSwitchUtils", "updateABDataConfig,preset_session_enable:" + boolH9, null, new Object[0]);
        }
        Boolean boolH10 = h("long_link_retry_enable");
        if (boolH10 != null) {
            f16336q = boolH10;
            editorEdit.putBoolean("long_link_retry_enable", boolH10.booleanValue());
            ALog.e("awcn.ABSwitchUtils", "updateABDataConfig,long_link_retry_enable:" + boolH10, null, new Object[0]);
        }
        Boolean boolH11 = h("timer_h3_create");
        if (boolH11 != null) {
            f16337r = boolH11;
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
            f16338s = boolH13;
            editorEdit.putBoolean("network_close_session_opt", boolH13.booleanValue());
            ALog.e("awcn.ABSwitchUtils", "updateABDataConfig,network_close_session_opt:" + boolH13, null, new Object[0]);
        }
        Boolean boolH14 = h("network_session_info_opt");
        if (boolH14 != null) {
            f16339t = boolH14;
            editorEdit.putBoolean("network_session_info_opt", boolH14.booleanValue());
            ALog.e("awcn.ABSwitchUtils", "updateABDataConfig,network_session_info_opt:" + boolH14, null, new Object[0]);
        }
        Boolean boolH15 = h("network_h2_first_opt");
        if (boolH15 != null) {
            f16340u = boolH15;
            editorEdit.putBoolean("network_h2_first_opt", boolH15.booleanValue());
            ALog.e("awcn.ABSwitchUtils", "updateABDataConfig,network_h2_first_opt:" + boolH15, null, new Object[0]);
        }
        String strF2 = f("net_full_low_latency_ping_time");
        if (strF2 != null) {
            try {
                long j10 = Long.parseLong(strF2);
                f16341v = j10;
                editorEdit.putLong("net_full_low_latency_ping_time", j10);
            } catch (Throwable unused) {
            }
            ALog.e("awcn.ABSwitchUtils", "updateABDataConfig,net_full_low_latency_ping_time:".concat(strF2), null, new Object[0]);
        }
        editorEdit.apply();
    }

    public static void b() {
        try {
            int i10 = f16345z;
            f16345z = i10 + 1;
            if (i10 < 3) {
                f16344y.postDelayed(new RunnableC0204a(), 5000L);
            }
        } catch (Throwable unused) {
        }
    }

    public static void c() {
        try {
            int i10 = f16345z;
            f16345z = i10 + 1;
            if (i10 < 3) {
                t3.b.h(new b(), 5000L, TimeUnit.MILLISECONDS);
            }
        } catch (Throwable unused) {
        }
    }

    public static long d() {
        if (!f16320a) {
            return 0L;
        }
        try {
            if (f16321b != null) {
                return f16321b.e(f16324e, f16325f);
            }
        } catch (Throwable unused) {
            ALog.e("awcn.ABSwitchUtils", "ABGlobal get error", null, new Object[0]);
            f16320a = false;
        }
        return 0L;
    }

    public static long e() {
        if (!f16320a) {
            return 0L;
        }
        try {
            if (f16321b != null) {
                return f16321b.c(f16324e, f16325f);
            }
            return 0L;
        } catch (Throwable unused) {
            ALog.e("awcn.ABSwitchUtils", "ABGlobal get error", null, new Object[0]);
            f16320a = false;
            return 0L;
        }
    }

    public static String f(String str) {
        if (f16320a) {
            try {
                if (f16321b != null) {
                    return f16321b.d(f16324e, f16325f, str);
                }
            } catch (Throwable unused) {
                ALog.e("awcn.ABSwitchUtils", "ABGlobal get error", null, new Object[0]);
                f16320a = false;
            }
        }
        return null;
    }

    public static void g(Context context) {
        if (context == null) {
            return;
        }
        if (context instanceof Application) {
            f16343x = context;
        } else {
            f16343x = context.getApplicationContext();
        }
        if (f16320a) {
            try {
                if (f16322c.compareAndSet(false, true)) {
                    try {
                        if ("com.alibaba.aliexpresshd".equals(anet.channel.g.f())) {
                            f16321b = new w2.a();
                            f16323d.set(true);
                        } else {
                            f16321b = new bu1.b();
                        }
                    } catch (Throwable th2) {
                        ALog.d("awcn.ABSwitchUtils", "iabTest init error", null, th2, new Object[0]);
                        f16321b = null;
                    }
                    if (f16321b != null) {
                        f16321b.b(f16324e, f16325f);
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
                f16320a = false;
            }
        }
    }

    public static Boolean h(String str) {
        if (f16320a) {
            try {
                if (f16321b != null) {
                    return f16321b.a(f16324e, f16325f, str);
                }
            } catch (Throwable unused) {
                ALog.e("awcn.ABSwitchUtils", "ABGlobal get error", null, new Object[0]);
                f16320a = false;
            }
        }
        return null;
    }

    public static boolean i() {
        if (anet.channel.b.Z0()) {
            return false;
        }
        return f16336q.booleanValue();
    }

    /* JADX WARN: Code duplicated, block: B:4:0x000d  */
    public static Boolean j() {
        Boolean boolA;
        if (f16320a) {
            try {
                if (f16321b != null) {
                    boolA = f16321b.a("aidc", "policyrace_android", "policyrace");
                } else {
                    boolA = null;
                }
            } catch (Throwable unused) {
                ALog.e("awcn.ABSwitchUtils", "ABGlobal get error", null, new Object[0]);
                f16320a = false;
            }
        } else {
            boolA = null;
        }
        if (boolA == null) {
            ALog.e("awcn.ABSwitchUtils", "isPolicyRaceOpened use sp value", null, "isPolicyRaceOpened", f16342w);
            return f16342w;
        }
        if (!boolA.equals(f16342w)) {
            f16342w = boolA;
            Context context = f16343x;
            (context == null ? null : context.getSharedPreferences("network_ab", 0)).edit().putBoolean("policyrace", boolA.booleanValue()).apply();
            ALog.e("awcn.ABSwitchUtils", "isPolicyRaceOpened update from ab", null, "isPolicyRaceOpened", f16342w);
        }
        return f16342w;
    }

    public static boolean k() {
        return f16335p.booleanValue();
    }

    public static void l() {
        Context context = f16343x;
        SharedPreferences sharedPreferences = context == null ? null : context.getSharedPreferences("network_ab", 0);
        f16326g = sharedPreferences.contains("xquic_enable") ? Boolean.valueOf(sharedPreferences.getBoolean("xquic_enable", false)) : null;
        ALog.e("awcn.ABSwitchUtils", "loadSPConfig, isXquicEnable: " + f16326g, null, new Object[0]);
        f16328i = Boolean.valueOf(sharedPreferences.getBoolean("amdc_net_detect_sort_switch", false));
        ALog.e("awcn.ABSwitchUtils", "loadSPConfig, amdc_net_detect_sort_switch:" + f16328i, null, new Object[0]);
        if (sharedPreferences.contains("amdc_v7_switch2")) {
            f16329j = Boolean.valueOf(sharedPreferences.getBoolean("amdc_v7_switch2", false));
            ALog.e("awcn.ABSwitchUtils", "loadSPConfig, amdc_v7_switch2:" + f16329j, null, new Object[0]);
        }
        f16330k = Boolean.valueOf(sharedPreferences.getBoolean("amdc_policy_opt", true));
        ALog.e("awcn.ABSwitchUtils", "loadSPConfig, amdc_policy_opt:" + f16330k, null, new Object[0]);
        f16331l = Boolean.valueOf(sharedPreferences.getBoolean("h3_detect_opt_v2", true));
        ALog.e("awcn.ABSwitchUtils", "loadSPConfig, h3_detect_opt_v2:" + f16331l, null, new Object[0]);
        f16332m = Boolean.valueOf(sharedPreferences.getBoolean("h3_heartbeat_opt", true));
        ALog.e("awcn.ABSwitchUtils", "loadSPConfig, h3_heartbeat_opt:" + f16332m, null, new Object[0]);
        f16333n = Boolean.valueOf(sharedPreferences.getBoolean("h3_opt_v3", true));
        ALog.e("awcn.ABSwitchUtils", "loadSPConfig, h3_opt_v3:" + f16333n, null, new Object[0]);
        f16334o = Boolean.valueOf(sharedPreferences.getBoolean("h3_opt_v4", true));
        ALog.e("awcn.ABSwitchUtils", "loadSPConfig, h3_opt_v4:" + f16334o, null, new Object[0]);
        if (sharedPreferences.contains("preset_session_enable")) {
            f16335p = Boolean.valueOf(sharedPreferences.getBoolean("preset_session_enable", true));
            ALog.e("awcn.ABSwitchUtils", "loadSPConfig, preset_session_enable:" + f16335p, null, new Object[0]);
        }
        if (sharedPreferences.contains("long_link_retry_enable")) {
            f16336q = Boolean.valueOf(sharedPreferences.getBoolean("long_link_retry_enable", true));
            ALog.e("awcn.ABSwitchUtils", "loadSPConfig, long_link_retry_enable:" + f16336q, null, new Object[0]);
        }
        if (sharedPreferences.contains("timer_h3_create")) {
            f16337r = Boolean.valueOf(sharedPreferences.getBoolean("timer_h3_create", true));
            ALog.e("awcn.ABSwitchUtils", "loadSPConfig, timer_h3_create:" + f16337r, null, new Object[0]);
        }
        if (sharedPreferences.contains("network_session_reuse_opt")) {
            boolean z10 = sharedPreferences.getBoolean("network_session_reuse_opt", false);
            anet.channel.b.g3(z10);
            ALog.e("awcn.ABSwitchUtils", "loadSPConfig, network_session_reuse_opt:" + z10, null, new Object[0]);
        }
        if (sharedPreferences.contains("network_close_session_opt")) {
            f16338s = Boolean.valueOf(sharedPreferences.getBoolean("network_close_session_opt", false));
            ALog.e("awcn.ABSwitchUtils", "loadSPConfig, network_close_session_opt:" + f16338s, null, new Object[0]);
        }
        if (sharedPreferences.contains("network_session_info_opt")) {
            f16339t = Boolean.valueOf(sharedPreferences.getBoolean("network_session_info_opt", true));
            ALog.e("awcn.ABSwitchUtils", "loadSPConfig, network_session_info_opt:" + f16339t, null, new Object[0]);
        }
        if (sharedPreferences.contains("network_h2_first_opt")) {
            f16340u = Boolean.valueOf(sharedPreferences.getBoolean("network_h2_first_opt", false));
            ALog.e("awcn.ABSwitchUtils", "loadSPConfig, network_h2_first_opt:" + f16340u, null, new Object[0]);
        }
        if (sharedPreferences.contains("net_full_low_latency_ping_time")) {
            f16341v = sharedPreferences.getLong("net_full_low_latency_ping_time", 0L);
            ALog.e("awcn.ABSwitchUtils", "loadSPConfig, net_full_low_latency_ping_time:" + f16341v, null, new Object[0]);
        }
        if (sharedPreferences.contains("policyrace")) {
            f16342w = Boolean.valueOf(sharedPreferences.getBoolean("policyrace", false));
            ALog.e("awcn.ABSwitchUtils", "loadSPConfig, policyrace:" + f16342w, null, new Object[0]);
        }
    }

    public static void m(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            CopyOnWriteArrayList<String> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            JSONArray jSONArray = new JSONArray(str);
            for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                String string = jSONArray.getString(i10);
                if (!TextUtils.isEmpty(string)) {
                    copyOnWriteArrayList.add(string);
                }
            }
            f16327h = copyOnWriteArrayList;
        } catch (Exception e10) {
            ALog.d("awcn.ABSwitchUtils", "[load okhttpUrlList] error", null, e10, new Object[0]);
        }
    }
}
