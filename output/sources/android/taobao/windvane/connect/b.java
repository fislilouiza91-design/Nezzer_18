package android.taobao.windvane.connect;

import aa0.z0;
import android.content.Context;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static b f769a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f770b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f771c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static String f772d = "unknown";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static String f773e = "unknown";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static String f774f = "unknown";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static String f775g = "unknown";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static String f776h = "unknown";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static String f777i = "unknown";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static long f778j = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static long f779k = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static long f780l = -1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static long f781m = -1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static long f782n = -1;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static long f783o = -1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static long f784p = -1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static long f785q = -1;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static long f786r = -1;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static long f787s = -1;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static long f788t = -1;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static long f789u = -1;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static long f790v = -1;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static boolean f791w = false;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static Context f792x;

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
        sb2.append(f770b);
        sb2.append(", isFirstLaunch: ");
        sb2.append(f771c);
        sb2.append(", lastAppVersion: ");
        sb2.append(f772d);
        sb2.append(", appVersion: ");
        sb2.append(f773e);
        sb2.append(", installType: ");
        sb2.append(f774f);
        sb2.append(", openAppType: ");
        sb2.append(f775g);
        sb2.append(", firstStartActivity: ");
        sb2.append(f776h);
        sb2.append(", targetActivity: ");
        sb2.append(f777i);
        sb2.append(", isShowNewUserLanding: false, isShowSplash: false, [appOnAttach - startProcess]SystemClockTime: ");
        sb2.append(f779k - f778j);
        sb2.append(", [appOnCreate - startProcess]SystemClockTime: ");
        sb2.append(f781m - f778j);
        sb2.append(", [mainActivityOnCreate - startProcess]SystemClockTime: ");
        sb2.append(f785q - f778j);
        sb2.append(", [interactiveV1 - startProcess]SystemClockTime: ");
        sb2.append(f787s - f778j);
        sb2.append(", [interactiveV2 - startProcess]SystemClockTime: ");
        sb2.append(f789u - f778j);
        sb2.append(", [targetActivityOnCreate - startProcess]SystemClockTime: ");
        sb2.append(f783o - f778j);
        sb2.append(", [targetActivityOnResume - startProcess]SystemClockTime: ");
        sb2.append(f784p - f778j);
        sb2.append(", isHomePageFromCacheInteractiveV2: ");
        return z0.c(sb2, " }", f791w);
    }

    public static synchronized b c() {
        try {
            if (f769a == null) {
                f769a = new b();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f769a;
    }

    public static long d() {
        return f785q - f778j;
    }

    public static String e() {
        StringBuilder sb2 = new StringBuilder("GlobalStats { isFirstInstall: ");
        sb2.append(f770b);
        sb2.append(", isFirstLaunch: ");
        sb2.append(f771c);
        sb2.append(", lastAppVersion: ");
        sb2.append(f772d);
        sb2.append(", appVersion: ");
        sb2.append(f773e);
        sb2.append(", installType: ");
        sb2.append(f774f);
        sb2.append(", openAppType: ");
        sb2.append(f775g);
        sb2.append(", firstStartActivity: ");
        sb2.append(f776h);
        sb2.append(", targetActivity: ");
        sb2.append(f777i);
        sb2.append(", isShowNewUserLanding: false, isShowSplash: false, startProcessSystemClockTime: ");
        sb2.append(f778j);
        sb2.append(", applicationOnAttachSystemClockTime: ");
        sb2.append(f779k);
        sb2.append(", applicationOnAttachSystemTime: ");
        sb2.append(f780l);
        sb2.append(", applicationOnCreateSystemClockTime: ");
        sb2.append(f781m);
        sb2.append(", applicationOnCreateSystemTime: ");
        sb2.append(f782n);
        sb2.append(", targetActivityOnCreateSystemClockTime: ");
        sb2.append(f783o);
        sb2.append(", targetActivityOnResumeSystemClockTime: ");
        sb2.append(f784p);
        sb2.append(", mainActivityOnCreateSystemClockTime: ");
        sb2.append(f785q);
        sb2.append(", mainActivityOnCreateSystemTime: ");
        sb2.append(f786r);
        sb2.append(", interactiveSystemClockTimeV1: ");
        sb2.append(f787s);
        sb2.append(", interactiveSystemTimeV1: ");
        sb2.append(f788t);
        sb2.append(", interactiveSystemClockTimeV2: ");
        sb2.append(f789u);
        sb2.append(", interactiveSystemTimeV2: ");
        sb2.append(f790v);
        sb2.append(", isHomePageFromCacheInteractiveV2: ");
        return z0.c(sb2, " }", f791w);
    }
}
