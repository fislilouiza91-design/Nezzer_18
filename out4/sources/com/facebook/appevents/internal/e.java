package com.facebook.appevents.internal;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.os.Bundle;
import android.preference.PreferenceManager;
import com.facebook.LoggingBehavior;
import com.facebook.internal.FeatureManager;
import com.facebook.internal.FetchedAppSettingsManager;
import com.facebook.internal.d0;
import com.facebook.internal.o;
import com.facebook.internal.p0;
import com.facebook.p;
import com.taobao.android.tlog.protocol.Constants;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Timer;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class e {

    @NotNull
    public static final e a = new e();

    @NotNull
    public static final String b;
    public static final ScheduledExecutorService c;

    @Nullable
    public static volatile ScheduledFuture<?> d;

    @NotNull
    public static final Object e;

    @NotNull
    public static final AtomicInteger f;

    @Nullable
    public static volatile k g;

    @NotNull
    public static final AtomicBoolean h;

    @Nullable
    public static String i;
    public static long j;
    public static int k;

    @Nullable
    public static WeakReference<Activity> l;

    public static final class a implements Application.ActivityLifecycleCallbacks {
        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityCreated(@NotNull Activity activity, @Nullable Bundle bundle) {
            kotlin.jvm.internal.i.f(activity, "activity");
            d0.a aVar = d0.d;
            d0.a.a(LoggingBehavior.APP_EVENTS, e.b, Constants.AndroidJointPointKey.LIFECYCLE_KEY_ACTIVITY_CREATED);
            int i = f.a;
            e.c.execute(new c());
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityDestroyed(@NotNull Activity activity) {
            kotlin.jvm.internal.i.f(activity, "activity");
            d0.a aVar = d0.d;
            d0.a.a(LoggingBehavior.APP_EVENTS, e.b, Constants.AndroidJointPointKey.LIFECYCLE_KEY_ACTIVITY_DESTROYED);
            e.a.getClass();
            pg1.d dVar = pg1.d.a;
            if (dh1.a.b(pg1.d.class)) {
                return;
            }
            try {
                pg1.e eVarA = pg1.e.f.a();
                if (!dh1.a.b(eVarA)) {
                    try {
                        eVarA.e.remove(Integer.valueOf(activity.hashCode()));
                    } catch (Throwable th) {
                        dh1.a.a(eVarA, th);
                    }
                }
            } catch (Throwable th2) {
                dh1.a.a(pg1.d.class, th2);
            }
        }

        /* JADX WARN: Code duplicated, block: B:28:0x0072 A[Catch: all -> 0x007d, TryCatch #0 {all -> 0x007d, blocks: (B:8:0x0039, B:11:0x0042, B:28:0x0072, B:31:0x0077, B:14:0x0050, B:27:0x006f, B:17:0x0057, B:20:0x0062, B:24:0x006a, B:23:0x0067), top: B:38:0x0039, inners: #2 }] */
        /* JADX WARN: Code duplicated, block: B:30:0x0076  */
        /* JADX WARN: Code duplicated, block: B:31:0x0077 A[Catch: all -> 0x007d, TRY_LEAVE, TryCatch #0 {all -> 0x007d, blocks: (B:8:0x0039, B:11:0x0042, B:28:0x0072, B:31:0x0077, B:14:0x0050, B:27:0x006f, B:17:0x0057, B:20:0x0062, B:24:0x006a, B:23:0x0067), top: B:38:0x0039, inners: #2 }] */
        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityPaused(@NotNull Activity activity) {
            SensorManager sensorManager;
            kotlin.jvm.internal.i.f(activity, "activity");
            d0.a aVar = d0.d;
            d0.a.a(LoggingBehavior.APP_EVENTS, e.b, Constants.AndroidJointPointKey.LIFECYCLE_KEY_ACTIVITY_PAUSED);
            int i = f.a;
            e.a.getClass();
            AtomicInteger atomicInteger = e.f;
            if (atomicInteger.decrementAndGet() < 0) {
                atomicInteger.set(0);
            }
            e.a();
            final long jCurrentTimeMillis = System.currentTimeMillis();
            final String strL = p0.l(activity);
            pg1.d dVar = pg1.d.a;
            if (!dh1.a.b(pg1.d.class)) {
                try {
                    if (pg1.d.f.get()) {
                        pg1.e.f.a().c(activity);
                        pg1.h hVar = pg1.d.d;
                        if (hVar == null || dh1.a.b(hVar)) {
                            sensorManager = pg1.d.c;
                            if (sensorManager != null) {
                                sensorManager.unregisterListener(pg1.d.b);
                            }
                        } else {
                            try {
                                if (hVar.b.get() == null) {
                                    sensorManager = pg1.d.c;
                                    if (sensorManager != null) {
                                        sensorManager.unregisterListener(pg1.d.b);
                                    }
                                } else {
                                    try {
                                        Timer timer = hVar.c;
                                        if (timer != null) {
                                            timer.cancel();
                                        }
                                        hVar.c = null;
                                    } catch (Exception unused) {
                                    }
                                    sensorManager = pg1.d.c;
                                    if (sensorManager != null) {
                                        sensorManager.unregisterListener(pg1.d.b);
                                    }
                                }
                            } catch (Throwable th) {
                                dh1.a.a(hVar, th);
                            }
                        }
                    }
                } catch (Throwable th2) {
                    dh1.a.a(pg1.d.class, th2);
                }
            }
            e.c.execute(new Runnable() { // from class: com.facebook.appevents.internal.b
                @Override // java.lang.Runnable
                public final void run() {
                    final long j = jCurrentTimeMillis;
                    final String str = strL;
                    if (e.g == null) {
                        e.g = new k(Long.valueOf(j), null);
                    }
                    k kVar = e.g;
                    if (kVar != null) {
                        kVar.b = Long.valueOf(j);
                    }
                    if (e.f.get() <= 0) {
                        Runnable runnable = new Runnable() { // from class: com.facebook.appevents.internal.d
                            @Override // java.lang.Runnable
                            public final void run() {
                                long j2 = j;
                                String str2 = str;
                                if (e.g == null) {
                                    e.g = new k(Long.valueOf(j2), null);
                                }
                                if (e.f.get() <= 0) {
                                    l lVar = l.a;
                                    l.d(str2, e.g, e.i);
                                    SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(p.a()).edit();
                                    editorEdit.remove("com.facebook.appevents.SessionInfo.sessionStartTime");
                                    editorEdit.remove("com.facebook.appevents.SessionInfo.sessionEndTime");
                                    editorEdit.remove("com.facebook.appevents.SessionInfo.interruptionCount");
                                    editorEdit.remove("com.facebook.appevents.SessionInfo.sessionId");
                                    editorEdit.apply();
                                    SharedPreferences.Editor editorEdit2 = PreferenceManager.getDefaultSharedPreferences(p.a()).edit();
                                    editorEdit2.remove("com.facebook.appevents.SourceApplicationInfo.callingApplicationPackage");
                                    editorEdit2.remove("com.facebook.appevents.SourceApplicationInfo.openedByApplink");
                                    editorEdit2.apply();
                                    e.g = null;
                                }
                                synchronized (e.e) {
                                    e.d = null;
                                    kotlin.l lVar2 = kotlin.l.a;
                                }
                            }
                        };
                        synchronized (e.e) {
                            ScheduledExecutorService scheduledExecutorService = e.c;
                            e.a.getClass();
                            FetchedAppSettingsManager fetchedAppSettingsManager = FetchedAppSettingsManager.a;
                            o oVarB = FetchedAppSettingsManager.b(p.b());
                            e.d = scheduledExecutorService.schedule(runnable, oVarB == null ? 60 : oVarB.d, TimeUnit.SECONDS);
                            kotlin.l lVar = kotlin.l.a;
                        }
                    }
                    long j2 = e.j;
                    long j3 = j2 > 0 ? (j - j2) / ((long) 1000) : 0L;
                    h hVar2 = h.a;
                    Context contextA = p.a();
                    o oVarH = FetchedAppSettingsManager.h(p.b(), false);
                    if (oVarH != null && oVarH.g && j3 > 0) {
                        ng1.l lVar2 = new ng1.l(contextA, (String) null);
                        Bundle bundle = new Bundle(1);
                        bundle.putCharSequence("fb_aa_time_spent_view_name", str);
                        double d = j3;
                        if (com.facebook.d0.c() && !dh1.a.b(lVar2)) {
                            try {
                                lVar2.e("fb_aa_time_spent_on_view", Double.valueOf(d), bundle, false, e.b());
                            } catch (Throwable th3) {
                                dh1.a.a(lVar2, th3);
                            }
                        }
                    }
                    k kVar2 = e.g;
                    if (kVar2 == null) {
                        return;
                    }
                    kVar2.a();
                }
            });
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityResumed(@NotNull Activity activity) {
            kotlin.jvm.internal.i.f(activity, "activity");
            d0.a aVar = d0.d;
            d0.a.a(LoggingBehavior.APP_EVENTS, e.b, Constants.AndroidJointPointKey.LIFECYCLE_KEY_ACTIVITY_RESUMED);
            int i = f.a;
            e.l = new WeakReference<>(activity);
            e.f.incrementAndGet();
            e.a.getClass();
            e.a();
            final long jCurrentTimeMillis = System.currentTimeMillis();
            e.j = jCurrentTimeMillis;
            final String strL = p0.l(activity);
            pg1.i iVar = pg1.d.b;
            if (!dh1.a.b(pg1.d.class)) {
                try {
                    if (pg1.d.f.get()) {
                        pg1.e.f.a().a(activity);
                        Context applicationContext = activity.getApplicationContext();
                        String strB = p.b();
                        o oVarB = FetchedAppSettingsManager.b(strB);
                        boolean zA = kotlin.jvm.internal.i.a(oVarB == null ? null : Boolean.valueOf(oVarB.j), Boolean.TRUE);
                        pg1.d dVar = pg1.d.a;
                        if (zA) {
                            SensorManager sensorManager = (SensorManager) applicationContext.getSystemService("sensor");
                            if (sensorManager != null) {
                                pg1.d.c = sensorManager;
                                Sensor defaultSensor = sensorManager.getDefaultSensor(1);
                                pg1.h hVar = new pg1.h(activity);
                                pg1.d.d = hVar;
                                pg1.c cVar = new pg1.c(oVarB, strB);
                                iVar.getClass();
                                if (!dh1.a.b(iVar)) {
                                    try {
                                        iVar.a = cVar;
                                    } catch (Throwable th) {
                                        dh1.a.a(iVar, th);
                                    }
                                }
                                sensorManager.registerListener(iVar, defaultSensor, 2);
                                if (oVarB != null && oVarB.j) {
                                    hVar.c();
                                }
                            }
                        } else {
                            dVar.getClass();
                            dh1.a.b(dVar);
                        }
                        dVar.getClass();
                        dh1.a.b(dVar);
                    }
                } catch (Throwable th2) {
                    dh1.a.a(pg1.d.class, th2);
                }
            }
            og1.b bVar = og1.b.a;
            if (!dh1.a.b(og1.b.class)) {
                try {
                    if (og1.b.b) {
                        CopyOnWriteArraySet copyOnWriteArraySet = og1.d.d;
                        if (!new HashSet(og1.d.a()).isEmpty()) {
                            HashMap map = og1.e.e;
                            og1.e.a.b(activity);
                        }
                    }
                } catch (Exception unused) {
                } catch (Throwable th3) {
                    dh1.a.a(og1.b.class, th3);
                }
            }
            wg1.e.d(activity);
            sg1.i.a();
            final Context applicationContext2 = activity.getApplicationContext();
            e.c.execute(new Runnable() { // from class: com.facebook.appevents.internal.a
                @Override // java.lang.Runnable
                public final void run() {
                    k kVar;
                    long j = jCurrentTimeMillis;
                    String str = strL;
                    Context context = applicationContext2;
                    k kVar2 = e.g;
                    Long l = kVar2 == null ? null : kVar2.b;
                    if (e.g == null) {
                        e.g = new k(Long.valueOf(j), null);
                        l lVar = l.a;
                        String str2 = e.i;
                        kotlin.jvm.internal.i.e(context, "appContext");
                        l.b(context, str, str2);
                    } else if (l != null) {
                        long jLongValue = j - l.longValue();
                        e.a.getClass();
                        FetchedAppSettingsManager fetchedAppSettingsManager = FetchedAppSettingsManager.a;
                        o oVarB2 = FetchedAppSettingsManager.b(p.b());
                        if (jLongValue > (oVarB2 == null ? 60 : oVarB2.d) * 1000) {
                            l lVar2 = l.a;
                            l.d(str, e.g, e.i);
                            String str3 = e.i;
                            kotlin.jvm.internal.i.e(context, "appContext");
                            l.b(context, str, str3);
                            e.g = new k(Long.valueOf(j), null);
                        } else if (jLongValue > 1000 && (kVar = e.g) != null) {
                            kVar.d++;
                        }
                    }
                    k kVar3 = e.g;
                    if (kVar3 != null) {
                        kVar3.b = Long.valueOf(j);
                    }
                    k kVar4 = e.g;
                    if (kVar4 == null) {
                        return;
                    }
                    kVar4.a();
                }
            });
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivitySaveInstanceState(@NotNull Activity activity, @NotNull Bundle bundle) {
            kotlin.jvm.internal.i.f(activity, "activity");
            kotlin.jvm.internal.i.f(bundle, "outState");
            d0.a aVar = d0.d;
            d0.a.a(LoggingBehavior.APP_EVENTS, e.b, Constants.AndroidJointPointKey.LIFECYCLE_KEY_ACTIVITY_SAVEINSTANCESTATE);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStarted(@NotNull Activity activity) {
            kotlin.jvm.internal.i.f(activity, "activity");
            e.k++;
            d0.a aVar = d0.d;
            d0.a.a(LoggingBehavior.APP_EVENTS, e.b, Constants.AndroidJointPointKey.LIFECYCLE_KEY_ACTIVITY_STARTED);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStopped(@NotNull Activity activity) {
            kotlin.jvm.internal.i.f(activity, "activity");
            d0.a aVar = d0.d;
            d0.a.a(LoggingBehavior.APP_EVENTS, e.b, Constants.AndroidJointPointKey.LIFECYCLE_KEY_ACTIVITY_STOPPED);
            ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = ng1.l.c;
            String str = ng1.i.a;
            if (!dh1.a.b(ng1.i.class)) {
                try {
                    ng1.i.d.execute(new ng1.f());
                } catch (Throwable th) {
                    dh1.a.a(ng1.i.class, th);
                }
            }
            e.k--;
        }
    }

    static {
        String canonicalName = e.class.getCanonicalName();
        if (canonicalName == null) {
            canonicalName = "com.facebook.appevents.internal.ActivityLifecycleTracker";
        }
        b = canonicalName;
        c = Executors.newSingleThreadScheduledExecutor();
        e = new Object();
        f = new AtomicInteger(0);
        h = new AtomicBoolean(false);
    }

    public static void a() {
        ScheduledFuture<?> scheduledFuture;
        synchronized (e) {
            try {
                if (d != null && (scheduledFuture = d) != null) {
                    scheduledFuture.cancel(false);
                }
                d = null;
                kotlin.l lVar = kotlin.l.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @JvmStatic
    @Nullable
    public static final UUID b() {
        k kVar;
        if (g == null || (kVar = g) == null) {
            return null;
        }
        return kVar.c;
    }

    @JvmStatic
    public static final void c(@NotNull Application application, @Nullable String str) {
        kotlin.jvm.internal.i.f(application, "application");
        if (h.compareAndSet(false, true)) {
            FeatureManager featureManager = FeatureManager.a;
            FeatureManager.a(new androidx.concurrent.futures.a(), FeatureManager.Feature.CodelessEvents);
            i = str;
            application.registerActivityLifecycleCallbacks(new a());
        }
    }
}
