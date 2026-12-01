package lv;

import android.app.ActivityManager;
import android.app.Application;
import android.app.ApplicationExitInfo;
import android.app.ApplicationStartInfo;
import android.os.Build;
import android.os.SystemClock;
import androidx.core.view.x1;
import androidx.core.view.y1;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.collections.r;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final e a = new e();

    @Nullable
    public final List a(@NotNull Application application, boolean z) {
        Object obj;
        ArrayList arrayList;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1834620874")) {
            return (List) iSurgeon.surgeon$dispatch("-1834620874", new Object[]{this, application, Boolean.valueOf(z)});
        }
        try {
            if (Build.VERSION.SDK_INT < 30) {
                obj = Result.constructor-impl(l.a);
                Throwable th = Result.exceptionOrNull-impl(obj);
                if (th != null) {
                    th.printStackTrace();
                }
                return null;
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            Object systemService = application.getSystemService("activity");
            ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
            List listB = activityManager == null ? null : x1.b(activityManager, application.getPackageName());
            if (listB == null) {
                arrayList = null;
            } else {
                arrayList = new ArrayList();
                for (Object obj2 : listB) {
                    if (kotlin.jvm.internal.i.a(application.getPackageName(), y1.b(androidx.work.impl.utils.b.a(obj2)))) {
                        arrayList.add(obj2);
                    }
                }
            }
            if (z) {
                if (arrayList != null) {
                    int i = 0;
                    for (Object obj3 : arrayList) {
                        int i2 = i + 1;
                        if (i < 0) {
                            r.l();
                            throw null;
                        }
                        ApplicationExitInfo applicationExitInfoA = androidx.work.impl.utils.b.a(obj3);
                        com.aliexpress.service.utils.l.c("CrashFinder", "ApplicationExitInfo " + i + " \n reason: " + androidx.work.impl.utils.c.a(applicationExitInfoA) + ", time: " + applicationExitInfoA.getTimestamp() + ", description: " + ((Object) applicationExitInfoA.getDescription()), new Object[0]);
                        i = i2;
                    }
                }
                long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                StringBuilder sb = new StringBuilder();
                sb.append("getHistoricalProcessExitReasons cost: ");
                sb.append(jElapsedRealtime2);
                sb.append(" size: ");
                sb.append(listB == null ? null : Integer.valueOf(listB.size()));
                com.aliexpress.service.utils.l.c("CrashFinder", sb.toString(), new Object[0]);
            }
            return arrayList;
        } catch (Throwable th2) {
            obj = Result.constructor-impl(kotlin.g.a(th2));
        }
    }

    @Nullable
    public final List b(@NotNull Application application, boolean z) {
        Object obj;
        ArrayList arrayList;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1485575024")) {
            return (List) iSurgeon.surgeon$dispatch("1485575024", new Object[]{this, application, Boolean.valueOf(z)});
        }
        kotlin.jvm.internal.i.f(application, "context");
        try {
            if (Build.VERSION.SDK_INT < 30) {
                obj = Result.constructor-impl(l.a);
                Throwable th = Result.exceptionOrNull-impl(obj);
                if (th != null) {
                    th.printStackTrace();
                }
                return null;
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            Object systemService = application.getSystemService("activity");
            ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
            List listB = activityManager == null ? null : x1.b(activityManager, application.getPackageName());
            if (listB == null) {
                arrayList = null;
            } else {
                arrayList = new ArrayList();
                for (Object obj2 : listB) {
                    ApplicationExitInfo applicationExitInfoA = androidx.work.impl.utils.b.a(obj2);
                    kotlin.jvm.internal.i.e(applicationExitInfoA, "it");
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1858442587") ? ((Boolean) iSurgeon2.surgeon$dispatch("-1858442587", new Object[]{a, application, applicationExitInfoA})).booleanValue() : kotlin.jvm.internal.i.a(application.getPackageName(), y1.b(applicationExitInfoA)) && (androidx.work.impl.utils.c.a(applicationExitInfoA) == 4 || androidx.work.impl.utils.c.a(applicationExitInfoA) == 5)) {
                        arrayList.add(obj2);
                    }
                }
            }
            if (z) {
                if (arrayList != null) {
                    int i = 0;
                    for (Object obj3 : arrayList) {
                        int i2 = i + 1;
                        if (i < 0) {
                            r.l();
                            throw null;
                        }
                        ApplicationExitInfo applicationExitInfoA2 = androidx.work.impl.utils.b.a(obj3);
                        com.aliexpress.service.utils.l.c("CrashFinder", "ApplicationExitInfo " + i + " \n reason: " + androidx.work.impl.utils.c.a(applicationExitInfoA2) + ", time: " + applicationExitInfoA2.getTimestamp() + ", description: " + ((Object) applicationExitInfoA2.getDescription()), new Object[0]);
                        i = i2;
                    }
                }
                long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                StringBuilder sb = new StringBuilder();
                sb.append("getHistoricalProcessExitReasons cost: ");
                sb.append(jElapsedRealtime2);
                sb.append(" size: ");
                sb.append(listB == null ? null : Integer.valueOf(listB.size()));
                com.aliexpress.service.utils.l.c("CrashFinder", sb.toString(), new Object[0]);
            }
            return arrayList;
        } catch (Throwable th2) {
            obj = Result.constructor-impl(kotlin.g.a(th2));
        }
    }

    @Nullable
    public final ApplicationStartInfo c(@NotNull Application application, boolean z) {
        List historicalProcessStartReasons;
        ArrayList arrayList;
        Object next;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1312889015")) {
            return a.a(iSurgeon.surgeon$dispatch("-1312889015", new Object[]{this, application, Boolean.valueOf(z)}));
        }
        try {
            if (Build.VERSION.SDK_INT < 35) {
                Result.constructor-impl(l.a);
                return null;
            }
            Object systemService = application.getSystemService("activity");
            ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
            if (activityManager == null || (historicalProcessStartReasons = activityManager.getHistoricalProcessStartReasons(0)) == null) {
                arrayList = null;
            } else {
                arrayList = new ArrayList();
                for (Object obj : historicalProcessStartReasons) {
                    if (kotlin.jvm.internal.i.a(application.getPackageName(), a.a(obj).getProcessName())) {
                        arrayList.add(obj);
                    }
                }
            }
            if (z && arrayList != null) {
                int i = 0;
                for (Object obj2 : arrayList) {
                    int i2 = i + 1;
                    if (i < 0) {
                        r.l();
                        throw null;
                    }
                    ApplicationStartInfo applicationStartInfoA = a.a(obj2);
                    com.aliexpress.service.utils.l.c("CrashFinder", "ApplicationStartInfo " + i + " \n reason: " + applicationStartInfoA.getReason() + ", intent: " + applicationStartInfoA.getIntent() + ", mode: " + applicationStartInfoA.getLaunchMode() + ", type: " + applicationStartInfoA.getStartType() + ", force: " + applicationStartInfoA.wasForceStopped(), new Object[0]);
                    i = i2;
                }
            }
            if (arrayList == null) {
                return null;
            }
            Iterator it = arrayList.iterator();
            if (it.hasNext()) {
                next = it.next();
                if (it.hasNext()) {
                    Long l = (Long) a.a(next).getStartupTimestamps().get(0);
                    long jLongValue = l == null ? 0L : l.longValue();
                    do {
                        Object next2 = it.next();
                        Long l2 = (Long) a.a(next2).getStartupTimestamps().get(0);
                        long jLongValue2 = l2 == null ? 0L : l2.longValue();
                        if (jLongValue < jLongValue2) {
                            next = next2;
                            jLongValue = jLongValue2;
                        }
                    } while (it.hasNext());
                }
            } else {
                next = null;
            }
            return a.a(next);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }
}
