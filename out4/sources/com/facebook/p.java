package com.facebook;

import android.app.Application;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.AsyncTask;
import androidx.annotation.RestrictTo;
import com.ahe.android.hybridengine.animation.m0;
import com.facebook.appevents.internal.AppLinkManager;
import com.facebook.internal.BoltsMeasurementEventListener;
import com.facebook.internal.FeatureManager;
import com.facebook.internal.FetchedAppSettingsManager;
import com.facebook.internal.g0;
import com.facebook.internal.j0;
import com.facebook.internal.p0;
import com.facebook.internal.q0;
import java.io.File;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Locale;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Deprecated;
import kotlin.collections.o0;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class p {

    @Nullable
    public static Executor d;

    @Nullable
    public static volatile String e;

    @Nullable
    public static volatile String f;

    @Nullable
    public static volatile String g;

    @Nullable
    public static volatile Boolean h;
    public static com.facebook.internal.c0<File> j;
    public static Context k;

    @NotNull
    public static final String n;

    @JvmField
    public static boolean o;

    @JvmField
    public static boolean p;

    @JvmField
    public static boolean q;

    @NotNull
    public static final AtomicBoolean r;

    @NotNull
    public static volatile String s;

    @NotNull
    public static volatile String t;

    @NotNull
    public static final m0 u;
    public static boolean v;

    @NotNull
    public static final p a = new p();
    public static final String b = p.class.getCanonicalName();

    @NotNull
    public static final HashSet<LoggingBehavior> c = o0.a(new LoggingBehavior[]{LoggingBehavior.DEVELOPER_ERRORS});

    @NotNull
    public static final AtomicLong i = new AtomicLong(65536);
    public static int l = 64206;

    @NotNull
    public static final ReentrantLock m = new ReentrantLock();

    static {
        int i2 = j0.a;
        n = "v16.0";
        r = new AtomicBoolean(false);
        s = "instagram.com";
        t = "facebook.com";
        u = new m0();
    }

    @JvmStatic
    @NotNull
    public static final Context a() {
        q0.g();
        Context context = k;
        if (context != null) {
            return context;
        }
        kotlin.jvm.internal.i.o("applicationContext");
        throw null;
    }

    @JvmStatic
    @NotNull
    public static final String b() {
        q0.g();
        String str = e;
        if (str != null) {
            return str;
        }
        throw new FacebookException("A valid Facebook app id must be set in the AndroidManifest.xml or set by calling FacebookSdk.setApplicationId before initializing the sdk.");
    }

    @JvmStatic
    @NotNull
    public static final String c() {
        q0.g();
        String str = g;
        if (str != null) {
            return str;
        }
        throw new FacebookException("A valid Facebook client token must be set in the AndroidManifest.xml or set by calling FacebookSdk.setClientToken before initializing the sdk. Visit https://developers.facebook.com/docs/android/getting-started#add-app_id for more information.");
    }

    @JvmStatic
    @NotNull
    public static final Executor d() {
        ReentrantLock reentrantLock = m;
        reentrantLock.lock();
        try {
            if (d == null) {
                d = AsyncTask.THREAD_POOL_EXECUTOR;
            }
            kotlin.l lVar = kotlin.l.a;
            reentrantLock.unlock();
            Executor executor = d;
            if (executor != null) {
                return executor;
            }
            throw new IllegalStateException("Required value was null.");
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    @JvmStatic
    @NotNull
    public static final String e() {
        p0 p0Var = p0.a;
        String str = n;
        String.format("getGraphApiVersion: %s", Arrays.copyOf(new Object[]{str}, 1));
        return str;
    }

    @JvmStatic
    @NotNull
    public static final String f() {
        AccessToken.INSTANCE.getClass();
        AccessToken accessTokenD = AccessToken.Companion.d();
        String graphDomain = accessTokenD != null ? accessTokenD.getGraphDomain() : null;
        p0 p0Var = p0.a;
        String str = t;
        if (graphDomain != null) {
            if (graphDomain.equals("gaming")) {
                return kotlin.text.t.p(str, "facebook.com", "fb.gg");
            }
            if (graphDomain.equals("instagram")) {
                return kotlin.text.t.p(str, "facebook.com", "instagram.com");
            }
        }
        return str;
    }

    @JvmStatic
    public static final boolean g(@NotNull Context context) {
        kotlin.jvm.internal.i.f(context, "context");
        q0.g();
        return context.getSharedPreferences("com.facebook.sdk.appEventPreferences", 0).getBoolean("limitEventUsage", false);
    }

    @JvmStatic
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public static final synchronized boolean h() {
        return v;
    }

    @JvmStatic
    public static final void i(@NotNull LoggingBehavior loggingBehavior) {
        kotlin.jvm.internal.i.f(loggingBehavior, "behavior");
        synchronized (c) {
        }
    }

    @JvmStatic
    public static final void j(@Nullable Context context) {
        if (context == null) {
            return;
        }
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
            kotlin.jvm.internal.i.e(applicationInfo, "try {\n          context.packageManager.getApplicationInfo(\n              context.packageName, PackageManager.GET_META_DATA)\n        } catch (e: PackageManager.NameNotFoundException) {\n          return\n        }");
            if (applicationInfo.metaData == null) {
                return;
            }
            if (e == null) {
                Object obj = applicationInfo.metaData.get("com.facebook.sdk.ApplicationId");
                if (obj instanceof String) {
                    String str = (String) obj;
                    Locale locale = Locale.ROOT;
                    kotlin.jvm.internal.i.e(locale, "ROOT");
                    String lowerCase = str.toLowerCase(locale);
                    kotlin.jvm.internal.i.e(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
                    if (kotlin.text.t.t(lowerCase, "fb", false)) {
                        String strSubstring = str.substring(2);
                        kotlin.jvm.internal.i.e(strSubstring, "(this as java.lang.String).substring(startIndex)");
                        e = strSubstring;
                    } else {
                        e = str;
                    }
                } else if (obj instanceof Number) {
                    throw new FacebookException("App Ids cannot be directly placed in the manifest.They must be prefixed by 'fb' or be placed in the string resource file.");
                }
            }
            if (f == null) {
                f = applicationInfo.metaData.getString("com.facebook.sdk.ApplicationName");
            }
            if (g == null) {
                g = applicationInfo.metaData.getString("com.facebook.sdk.ClientToken");
            }
            if (l == 64206) {
                l = applicationInfo.metaData.getInt("com.facebook.sdk.CallbackOffset", 64206);
            }
            if (h == null) {
                h = Boolean.valueOf(applicationInfo.metaData.getBoolean("com.facebook.sdk.CodelessDebugLogEnabled", false));
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
    }

    @Deprecated(message = "")
    @JvmStatic
    public static final synchronized void k(@NotNull Context context) {
        kotlin.jvm.internal.i.f(context, "applicationContext");
        l(context);
    }

    @Deprecated(message = "")
    @JvmStatic
    public static final synchronized void l(@NotNull Context context) {
        try {
            kotlin.jvm.internal.i.f(context, "applicationContext");
            AtomicBoolean atomicBoolean = r;
            if (atomicBoolean.get()) {
                return;
            }
            boolean zA = false;
            q0.b(context, false);
            context.checkCallingOrSelfPermission("android.permission.INTERNET");
            Context applicationContext = context.getApplicationContext();
            kotlin.jvm.internal.i.e(applicationContext, "applicationContext.applicationContext");
            k = applicationContext;
            ng1.k.a(context);
            Context context2 = k;
            if (context2 == null) {
                kotlin.jvm.internal.i.o("applicationContext");
                throw null;
            }
            j(context2);
            String str = e;
            if (str == null || str.length() == 0) {
                throw new FacebookException("A valid Facebook app id must be set in the AndroidManifest.xml or set by calling FacebookSdk.setApplicationId before initializing the sdk.");
            }
            String str2 = g;
            if (str2 == null || str2.length() == 0) {
                throw new FacebookException("A valid Facebook app client token must be set in the AndroidManifest.xml or set by calling FacebookSdk.setClientToken before initializing the sdk.");
            }
            atomicBoolean.set(true);
            d0 d0Var = d0.a;
            if (!dh1.a.b(d0.class)) {
                try {
                    d0.a.e();
                    zA = d0.d.a();
                } catch (Throwable th) {
                    dh1.a.a(d0.class, th);
                }
            }
            if (zA) {
                v = true;
            }
            Context context3 = k;
            if (context3 == null) {
                kotlin.jvm.internal.i.o("applicationContext");
                throw null;
            }
            if ((context3 instanceof Application) && d0.c()) {
                com.facebook.appevents.internal.e eVar = com.facebook.appevents.internal.e.a;
                Context context4 = k;
                if (context4 == null) {
                    kotlin.jvm.internal.i.o("applicationContext");
                    throw null;
                }
                com.facebook.appevents.internal.e.c((Application) context4, e);
            }
            AppLinkManager appLinkManagerA = AppLinkManager.b.a();
            if (appLinkManagerA != null) {
                Context context5 = k;
                if (context5 == null) {
                    kotlin.jvm.internal.i.o("applicationContext");
                    throw null;
                }
                Application application = (Application) context5;
                if (!dh1.a.b(appLinkManagerA)) {
                    try {
                        application.registerActivityLifecycleCallbacks(new com.facebook.appevents.internal.g());
                    } catch (Throwable th2) {
                        dh1.a.a(appLinkManagerA, th2);
                    }
                }
            }
            FetchedAppSettingsManager.d();
            g0.r();
            BoltsMeasurementEventListener.Companion aVar = BoltsMeasurementEventListener.INSTANCE;
            Context context6 = k;
            if (context6 == null) {
                kotlin.jvm.internal.i.o("applicationContext");
                throw null;
            }
            aVar.getClass();
            BoltsMeasurementEventListener.Companion.a(context6);
            final k kVar = new k();
            final com.facebook.internal.c0<File> c0Var = new com.facebook.internal.c0<>();
            c0Var.b = new CountDownLatch(1);
            d().execute(new FutureTask(new Callable() { // from class: com.facebook.internal.b0
                /* JADX WARN: Type inference failed for: r2v1, types: [T, java.lang.Object] */
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    c0 c0Var2 = c0Var;
                    CountDownLatch countDownLatch = c0Var2.b;
                    try {
                        c0Var2.a = kVar.call();
                    } finally {
                        if (countDownLatch != null) {
                            countDownLatch.countDown();
                        }
                    }
                }
            }));
            j = c0Var;
            FeatureManager featureManager = FeatureManager.a;
            FeatureManager.a(new l(), FeatureManager.Feature.Instrument);
            FeatureManager.a(new bn0.p(), FeatureManager.Feature.AppEvents);
            FeatureManager.a(new m(), FeatureManager.Feature.ChromeCustomTabsPrefetching);
            FeatureManager.a(new androidx.emoji2.text.flatbuffer.d(), FeatureManager.Feature.IgnoreAppSwitchToLoggedOut);
            FeatureManager.a(new androidx.fragment.app.a(), FeatureManager.Feature.BypassAppSwitch);
            d().execute(new FutureTask(new n()));
        } catch (Throwable th3) {
            throw th3;
        }
    }

    @JvmStatic
    public static final void m() {
        d0 d0Var = d0.a;
        if (!dh1.a.b(d0.class)) {
            try {
                d0.a aVar = d0.e;
                aVar.c = Boolean.TRUE;
                aVar.d = System.currentTimeMillis();
                boolean z = d0.b.get();
                d0 d0Var2 = d0.a;
                if (z) {
                    d0Var2.l(aVar);
                } else {
                    d0Var2.e();
                }
            } catch (Throwable th) {
                dh1.a.a(d0.class, th);
            }
        }
        Application application = (Application) a();
        com.facebook.appevents.internal.e eVar = com.facebook.appevents.internal.e.a;
        com.facebook.appevents.internal.e.c(application, b());
    }
}
