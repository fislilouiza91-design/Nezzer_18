package s71;

import android.app.Activity;
import android.app.Application;
import android.os.Build;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import cd0.d;
import com.aliexpress.service.utils.l;
import com.aliexpress.turtle.base.pojo.LperfStatStrategy;
import com.aliexpress.turtle.base.pojo.VersionStrategy;
import com.aliexpress.turtle.base.pojo.VersionStrategyInfo;
import java.io.File;
import java.util.HashMap;
import java.util.List;
import q71.f;
import q71.g;
import q71.h;
import q71.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b {
    public static volatile b a;

    public static void a(String str) {
        l.e("PerfStat", android.taobao.windvane.embed.a.c("addBlackPage pageName: ", str), new Object[0]);
        u71.a.a().a.add(str);
    }

    public static b b() {
        if (a == null) {
            synchronized (b.class) {
                try {
                    if (a == null) {
                        a = new b();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return a;
    }

    public static void c() {
        String str;
        VersionStrategyInfo versionStrategy;
        VersionStrategy versionStrategy2;
        List<String> blackPageList;
        long j;
        long j2;
        if (Build.VERSION.SDK_INT >= 24) {
            a.i.e(d.a());
        } else {
            File file = new File("/proc/" + Process.myPid() + "/comm");
            long jLastModified = file.exists() ? file.lastModified() : -1L;
            a.i.e(jLastModified != -1 ? SystemClock.uptimeMillis() - (System.currentTimeMillis() - jLastModified) : SystemClock.uptimeMillis() - Process.getElapsedCpuTime());
        }
        String strB = i.a().b("appVersion");
        boolean z = true;
        String str2 = "updateInstallFirstLaunch";
        if (TextUtils.isEmpty(strB)) {
            Application application = g.a().a;
            if (application != null) {
                try {
                    j = application.getPackageManager().getPackageInfo(application.getPackageName(), 0).firstInstallTime;
                } catch (Throwable unused) {
                    j = -1;
                }
            } else {
                j = -1;
            }
            if (application != null) {
                try {
                    j2 = application.getPackageManager().getPackageInfo(application.getPackageName(), 0).lastUpdateTime;
                } catch (Throwable unused2) {
                    j2 = -1;
                }
            } else {
                j2 = -1;
            }
            if (j != -1 && j2 != -1 && j == j2) {
                str2 = "newInstallFirstLaunch";
            }
            HashMap map = g.a().b;
            str = map != null ? (String) map.get("appVersion") : "";
            if (TextUtils.isEmpty(str)) {
                str = h.a;
            }
            i.a().c("appVersion", str);
        } else {
            HashMap map2 = g.a().b;
            str = map2 != null ? (String) map2.get("appVersion") : "";
            if (TextUtils.isEmpty(str)) {
                str = h.a;
            }
            if (strB.equals(str)) {
                str2 = "normalColdStart";
                z = false;
            } else {
                i.a().c("appVersion", str);
            }
        }
        a.i.c = str2;
        l.e("GlobalLperfStats", "setLaunchType launchType:".concat(str2), new Object[0]);
        a aVar = a.i;
        aVar.d = z;
        l.e("GlobalLperfStats", "setIsFirstLaunch isFirstLaunch:" + aVar.d, new Object[0]);
        LperfStatStrategy lperfStatStrategyE = f.f().e();
        if (lperfStatStrategyE == null || !lperfStatStrategyE.isEnabled() || (versionStrategy = lperfStatStrategyE.getVersionStrategy()) == null || !versionStrategy.isEnabled() || (versionStrategy2 = versionStrategy.getVersionStrategy(h.a)) == null || !versionStrategy2.isEnabled() || (blackPageList = versionStrategy2.getBlackPageList()) == null || blackPageList.size() <= 0) {
            return;
        }
        for (int i = 0; i < blackPageList.size(); i++) {
            String str3 = blackPageList.get(i);
            if (!TextUtils.isEmpty(str3)) {
                a(str3);
            }
        }
    }

    public static void d(Activity activity) {
        String name = activity.getClass().getName();
        if (u71.a.a().a.contains(name)) {
            return;
        }
        a aVar = a.i;
        long jUptimeMillis = SystemClock.uptimeMillis();
        aVar.d(name);
        if (TextUtils.isEmpty(aVar.a) || !aVar.a.equals(name)) {
            return;
        }
        l.e("GlobalLperfStats", com.aliexpress.framework.pojo.b.c(new StringBuilder(), aVar.a, " setActivityInitTime time:", jUptimeMillis), new Object[0]);
        aVar.f(jUptimeMillis, name, "activityInitTime");
    }

    public static void e(Activity activity) {
        String name = activity.getClass().getName();
        if (u71.a.a().a.contains(name)) {
            return;
        }
        a aVar = a.i;
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (TextUtils.isEmpty(aVar.a) || !aVar.a.equals(name)) {
            return;
        }
        l.e("GlobalLperfStats", com.aliexpress.framework.pojo.b.c(new StringBuilder(), aVar.a, " setActivityOnCreateEndTime time:", jUptimeMillis), new Object[0]);
        aVar.f(jUptimeMillis, name, "activityOnCreateEndTime");
    }

    public static void f(Activity activity) {
        String name = activity.getClass().getName();
        if (u71.a.a().a.contains(name)) {
            return;
        }
        a aVar = a.i;
        long jUptimeMillis = SystemClock.uptimeMillis();
        aVar.d(name);
        if (TextUtils.isEmpty(aVar.a) || !aVar.a.equals(name)) {
            return;
        }
        l.e("GlobalLperfStats", com.aliexpress.framework.pojo.b.c(new StringBuilder(), aVar.a, " setActivityOnCreateStartTime time:", jUptimeMillis), new Object[0]);
        aVar.f(jUptimeMillis, name, "activityOnCreateStartTime");
    }

    public static void g(Activity activity) {
        String name = activity.getClass().getName();
        if (u71.a.a().a.contains(name)) {
            l.j("LPerfStat", android.taobao.windvane.extra.uc.i.b("Page ", name, " is in blackPageList"), new Object[0]);
            return;
        }
        a aVar = a.i;
        long jUptimeMillis = SystemClock.uptimeMillis();
        aVar.d(name);
        if (TextUtils.isEmpty(aVar.a) || !aVar.a.equals(name)) {
            return;
        }
        l.e("GlobalLperfStats", com.aliexpress.framework.pojo.b.c(new StringBuilder(), aVar.a, " setActivityOnCreateTime time:", jUptimeMillis), new Object[0]);
        aVar.f(jUptimeMillis, name, "activityOnCreateTime");
    }

    public static void h(String str, long j) {
        if (u71.a.a().a.contains(str)) {
            return;
        }
        a aVar = a.i;
        if (TextUtils.isEmpty(aVar.a) || !aVar.a.equals(str)) {
            return;
        }
        l.e("GlobalLperfStats", com.aliexpress.framework.pojo.b.c(new StringBuilder(), aVar.a, " setActivityOnDrawTime time:", j), new Object[0]);
        aVar.f(j, str, "activityOnDrawTime");
    }

    public static void i(String str, long j) {
        if (u71.a.a().a.contains(str)) {
            return;
        }
        a aVar = a.i;
        if (TextUtils.isEmpty(aVar.a) || !aVar.a.equals(str)) {
            return;
        }
        l.e("GlobalLperfStats", com.aliexpress.framework.pojo.b.c(new StringBuilder(), aVar.a, " setActivityOnInteractiveTime time:", j), new Object[0]);
        aVar.f(j, str, "activityOnInteractiveTime");
        if (aVar.g) {
            return;
        }
        synchronized (aVar) {
            try {
                if (!aVar.g) {
                    aVar.g = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void j(Activity activity) {
        String name = activity.getClass().getName();
        if (u71.a.a().a.contains(name)) {
            return;
        }
        a aVar = a.i;
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (TextUtils.isEmpty(aVar.a) || !aVar.a.equals(name)) {
            return;
        }
        l.e("GlobalLperfStats", com.aliexpress.framework.pojo.b.c(new StringBuilder(), aVar.a, " setActivityOnResumeEndTime time:", jUptimeMillis), new Object[0]);
        aVar.f(jUptimeMillis, name, "activityOnResumeEndTime");
    }

    public static void k(Activity activity) {
        String name = activity.getClass().getName();
        if (u71.a.a().a.contains(name)) {
            return;
        }
        a aVar = a.i;
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (TextUtils.isEmpty(aVar.a) || !aVar.a.equals(name)) {
            return;
        }
        l.e("GlobalLperfStats", com.aliexpress.framework.pojo.b.c(new StringBuilder(), aVar.a, " setActivityOnResumeStartTime time:", jUptimeMillis), new Object[0]);
        aVar.f(jUptimeMillis, name, "activityOnResumeStartTime");
    }

    public static void l(Activity activity) {
        String name = activity.getClass().getName();
        if (u71.a.a().a.contains(name)) {
            return;
        }
        a aVar = a.i;
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (TextUtils.isEmpty(aVar.a) || !aVar.a.equals(name)) {
            return;
        }
        l.e("GlobalLperfStats", com.aliexpress.framework.pojo.b.c(new StringBuilder(), aVar.a, " setActivityOnResumeTime time:", jUptimeMillis), new Object[0]);
        aVar.f(jUptimeMillis, name, "activityOnResumeTime");
    }

    public static void m(Activity activity) {
        String name = activity.getClass().getName();
        if (u71.a.a().a.contains(name)) {
            return;
        }
        a aVar = a.i;
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (TextUtils.isEmpty(aVar.a) || !aVar.a.equals(name)) {
            return;
        }
        l.e("GlobalLperfStats", com.aliexpress.framework.pojo.b.c(new StringBuilder(), aVar.a, " setActivityOnStartEndTime time:", jUptimeMillis), new Object[0]);
        aVar.f(jUptimeMillis, name, "activityOnStartEndTime");
    }

    public static void n(Activity activity) {
        String name = activity.getClass().getName();
        if (u71.a.a().a.contains(name)) {
            return;
        }
        a aVar = a.i;
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (TextUtils.isEmpty(aVar.a) || !aVar.a.equals(name)) {
            return;
        }
        l.e("GlobalLperfStats", com.aliexpress.framework.pojo.b.c(new StringBuilder(), aVar.a, " setActivityOnStartStartTime time:", jUptimeMillis), new Object[0]);
        aVar.f(jUptimeMillis, name, "activityOnStartStartTime");
    }

    public static void o(Activity activity) {
        String name = activity.getClass().getName();
        if (u71.a.a().a.contains(name)) {
            return;
        }
        a aVar = a.i;
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (TextUtils.isEmpty(aVar.a) || !aVar.a.equals(name)) {
            return;
        }
        l.e("GlobalLperfStats", com.aliexpress.framework.pojo.b.c(new StringBuilder(), aVar.a, " setActivityOnStartTime time:", jUptimeMillis), new Object[0]);
        aVar.f(jUptimeMillis, name, "activityOnStartTime");
    }

    public static void p(String str, long j) {
        if (u71.a.a().a.contains(str)) {
            return;
        }
        a aVar = a.i;
        if (TextUtils.isEmpty(aVar.a) || !aVar.a.equals(str)) {
            return;
        }
        l.e("GlobalLperfStats", com.aliexpress.framework.pojo.b.c(new StringBuilder(), aVar.a, " setActivityOnVisibleTime time:", j), new Object[0]);
        aVar.f(j, str, "activityOnVisibleTime");
    }

    public static void q(long j) {
        a aVar = a.i;
        StringBuilder sb = new StringBuilder();
        aVar.getClass();
        sb.append(a.a());
        sb.append(" setApplicationAttachContextEndTime time:");
        sb.append(j);
        l.e("GlobalLperfStats", sb.toString(), new Object[0]);
        aVar.f(j, a.a(), "applicationAttachContextEndTime");
    }

    public static void r(long j) {
        a aVar = a.i;
        StringBuilder sb = new StringBuilder();
        aVar.getClass();
        sb.append(a.a());
        sb.append(" setApplicationAttachContextStartTime time:");
        sb.append(j);
        l.e("GlobalLperfStats", sb.toString(), new Object[0]);
        aVar.f(j, a.a(), "applicationAttachContextStartTime");
    }

    public static void s(long j) {
        a aVar = a.i;
        StringBuilder sb = new StringBuilder();
        aVar.getClass();
        sb.append(a.a());
        sb.append(" setApplicationInitTime time:");
        sb.append(j);
        l.e("GlobalLperfStats", sb.toString(), new Object[0]);
        aVar.f(j, a.a(), "applicationInitTime");
    }

    public static void t(long j) {
        a aVar = a.i;
        StringBuilder sb = new StringBuilder();
        aVar.getClass();
        sb.append(a.a());
        sb.append(" setApplicationOnCreateEndTime time:");
        sb.append(j);
        l.e("GlobalLperfStats", sb.toString(), new Object[0]);
        aVar.f(j, a.a(), "applicationOnCreateEndTime");
    }

    public static void u(long j) {
        a aVar = a.i;
        StringBuilder sb = new StringBuilder();
        aVar.getClass();
        sb.append(a.a());
        sb.append(" setApplicationOnCreateStartTime time:");
        sb.append(j);
        l.e("GlobalLperfStats", sb.toString(), new Object[0]);
        aVar.f(j, a.a(), "applicationOnCreateStartTime");
    }
}
