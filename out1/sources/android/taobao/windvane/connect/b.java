package android.taobao.windvane.connect;

import aa0.z0;
import android.content.Context;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static b f249a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f250b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f251c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static String f252d = "unknown";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static String f253e = "unknown";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static String f254f = "unknown";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static String f255g = "unknown";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static String f256h = "unknown";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static String f257i = "unknown";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static long f258j = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static long f259k = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static long f260l = -1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static long f261m = -1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static long f262n = -1;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static long f263o = -1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static long f264p = -1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static long f265q = -1;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static long f266r = -1;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static long f267s = -1;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static long f268t = -1;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static long f269u = -1;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static long f270v = -1;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static boolean f271w = false;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static Context f272x;

    public static void a(String str, c cVar) {
        if (str == null) {
            return;
        }
        try {
            new HttpConnector().c(new d(str), cVar);
        } catch (Exception unused) {
        }
    }

    public static String b() {
        StringBuilder sb2 = new StringBuilder("GlobalStats { isFirstInstall: ");
        sb2.append(f250b);
        sb2.append(", isFirstLaunch: ");
        sb2.append(f251c);
        sb2.append(", lastAppVersion: ");
        sb2.append(f252d);
        sb2.append(", appVersion: ");
        sb2.append(f253e);
        sb2.append(", installType: ");
        sb2.append(f254f);
        sb2.append(", openAppType: ");
        sb2.append(f255g);
        sb2.append(", firstStartActivity: ");
        sb2.append(f256h);
        sb2.append(", targetActivity: ");
        sb2.append(f257i);
        sb2.append(", isShowNewUserLanding: false, isShowSplash: false, [appOnAttach - startProcess]SystemClockTime: ");
        sb2.append(f259k - f258j);
        sb2.append(", [appOnCreate - startProcess]SystemClockTime: ");
        sb2.append(f261m - f258j);
        sb2.append(", [mainActivityOnCreate - startProcess]SystemClockTime: ");
        sb2.append(f265q - f258j);
        sb2.append(", [interactiveV1 - startProcess]SystemClockTime: ");
        sb2.append(f267s - f258j);
        sb2.append(", [interactiveV2 - startProcess]SystemClockTime: ");
        sb2.append(f269u - f258j);
        sb2.append(", [targetActivityOnCreate - startProcess]SystemClockTime: ");
        sb2.append(f263o - f258j);
        sb2.append(", [targetActivityOnResume - startProcess]SystemClockTime: ");
        sb2.append(f264p - f258j);
        sb2.append(", isHomePageFromCacheInteractiveV2: ");
        return z0.c(sb2, " }", f271w);
    }

    public static synchronized b c() {
        try {
            if (f249a == null) {
                f249a = new b();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f249a;
    }

    public static long d() {
        return f265q - f258j;
    }

    public static String e() {
        StringBuilder sb2 = new StringBuilder("GlobalStats { isFirstInstall: ");
        sb2.append(f250b);
        sb2.append(", isFirstLaunch: ");
        sb2.append(f251c);
        sb2.append(", lastAppVersion: ");
        sb2.append(f252d);
        sb2.append(", appVersion: ");
        sb2.append(f253e);
        sb2.append(", installType: ");
        sb2.append(f254f);
        sb2.append(", openAppType: ");
        sb2.append(f255g);
        sb2.append(", firstStartActivity: ");
        sb2.append(f256h);
        sb2.append(", targetActivity: ");
        sb2.append(f257i);
        sb2.append(", isShowNewUserLanding: false, isShowSplash: false, startProcessSystemClockTime: ");
        sb2.append(f258j);
        sb2.append(", applicationOnAttachSystemClockTime: ");
        sb2.append(f259k);
        sb2.append(", applicationOnAttachSystemTime: ");
        sb2.append(f260l);
        sb2.append(", applicationOnCreateSystemClockTime: ");
        sb2.append(f261m);
        sb2.append(", applicationOnCreateSystemTime: ");
        sb2.append(f262n);
        sb2.append(", targetActivityOnCreateSystemClockTime: ");
        sb2.append(f263o);
        sb2.append(", targetActivityOnResumeSystemClockTime: ");
        sb2.append(f264p);
        sb2.append(", mainActivityOnCreateSystemClockTime: ");
        sb2.append(f265q);
        sb2.append(", mainActivityOnCreateSystemTime: ");
        sb2.append(f266r);
        sb2.append(", interactiveSystemClockTimeV1: ");
        sb2.append(f267s);
        sb2.append(", interactiveSystemTimeV1: ");
        sb2.append(f268t);
        sb2.append(", interactiveSystemClockTimeV2: ");
        sb2.append(f269u);
        sb2.append(", interactiveSystemTimeV2: ");
        sb2.append(f270v);
        sb2.append(", isHomePageFromCacheInteractiveV2: ");
        return z0.c(sb2, " }", f271w);
    }
}
