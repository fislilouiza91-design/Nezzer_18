package kv;

import android.app.Application;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import com.ahe.android.hybridengine.animation.m0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeflash.safemode.SafemodeActivity;
import com.aliexpress.android.aeflash.safemode.exception.FrequentlyCrashException;
import com.aliexpress.android.aeflash.safemode.startup.StartupContext;
import com.uc.crashsdk.export.CrashApi;
import com.uc.crashsdk.export.LogType;
import java.io.File;
import java.util.HashMap;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public static iv.a f60339b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public static StartupContext f60340c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public static Handler f60341d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public static com.aliexpress.android.aeflash.monitor.c f60342e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public static Boolean f60343f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static boolean f60344g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static long f60345h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final f f60338a = new f();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public static final a f60346i = new a();

    public static final class a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX WARN: Bottom block not found for handler: all -> 0x0018 */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void run() {
            /*
                r4 = this;
                com.alibaba.surgeon.bridge.ISurgeon r0 = kv.f.a.$surgeonFlag
                java.lang.String r1 = "2069403837"
                boolean r2 = com.alibaba.surgeon.instrument.InstrumentAPI.support(r0, r1)
                if (r2 == 0) goto L14
                r2 = 1
                java.lang.Object[] r2 = new java.lang.Object[r2]
                r3 = 0
                r2[r3] = r4
                r0.surgeon$dispatch(r1, r2)
                return
            L14:
                android.os.Looper.loop()     // Catch: java.lang.Throwable -> L18
                goto L14
            L18:
                r0 = move-exception
                boolean r0 = r0 instanceof com.aliexpress.android.aeflash.safemode.exception.QuitSafeModeException
                if (r0 == 0) goto L14
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: kv.f.a.run():void");
        }
    }

    public static void a(Throwable th2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1014895093")) {
            iSurgeon.surgeon$dispatch("-1014895093", new Object[]{th2});
        } else {
            com.aliexpress.android.aeflash.utils.e.f17641a.a("SafeMode", " onReceiveActivityCrashCallback", "Doing Nothing");
        }
    }

    public static void b(Bundle bundle) {
        boolean zEquals = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-61326250")) {
            iSurgeon.surgeon$dispatch("-61326250", new Object[]{bundle});
            return;
        }
        i.l(bundle, "native crash happend ");
        try {
            if (f60340c != null) {
                new HashMap().put("whyLaunch", String.valueOf(f60340c));
            }
            f fVar = f60338a;
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1773944781")) {
                zEquals = ((Boolean) iSurgeon2.surgeon$dispatch("-1773944781", new Object[]{fVar, bundle})).booleanValue();
            } else if (bundle != null) {
                zEquals = TextUtils.equals(bundle.getString("logType"), LogType.NATIVE_TYPE);
            }
            if (zEquals) {
                fVar.t();
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    public static void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1513562560")) {
            iSurgeon.surgeon$dispatch("-1513562560", new Object[0]);
            return;
        }
        com.aliexpress.android.aeflash.monitor.c cVar = f60342e;
        if (cVar == null) {
            return;
        }
        cVar.g();
    }

    public static void d(Thread.UncaughtExceptionHandler uncaughtExceptionHandler, Thread thread, Throwable th2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1716124548")) {
            iSurgeon.surgeon$dispatch("1716124548", new Object[]{uncaughtExceptionHandler, thread, th2});
            return;
        }
        f fVar = f60338a;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1484979290")) {
            iSurgeon2.surgeon$dispatch("1484979290", new Object[]{fVar});
        } else if (f60344g) {
            fVar.t();
        }
        if (uncaughtExceptionHandler == null) {
            return;
        }
        uncaughtExceptionHandler.uncaughtException(thread, th2);
    }

    public static void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-952435528")) {
            iSurgeon.surgeon$dispatch("-952435528", new Object[0]);
            return;
        }
        com.aliexpress.android.aeflash.monitor.c cVar = f60342e;
        if (cVar == null) {
            return;
        }
        cVar.h();
    }

    public final void f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1921999169")) {
            iSurgeon.surgeon$dispatch("1921999169", new Object[]{this, 30000});
            return;
        }
        Handler handler = f60341d;
        if (handler == null) {
            return;
        }
        handler.postDelayed(new b(), 30000);
    }

    public final void g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1547042790")) {
            iSurgeon.surgeon$dispatch("-1547042790", new Object[]{this, 30000});
            return;
        }
        Handler handler = f60341d;
        if (handler == null) {
            return;
        }
        handler.postDelayed(new d(0), 30000);
    }

    public final void h(@NotNull Application ctx) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "852405257")) {
            iSurgeon.surgeon$dispatch("852405257", new Object[]{this, ctx});
            return;
        }
        i.f(ctx, "ctx");
        try {
            Intent intentAddFlags = new Intent(ctx, (Class<?>) SafemodeActivity.class).addFlags(268435456);
            i.e(intentAddFlags, "Intent(ctx, SafemodeActi…t.FLAG_ACTIVITY_NEW_TASK)");
            ctx.startActivity(intentAddFlags);
            Handler handler = f60341d;
            a aVar = f60346i;
            if (handler != null) {
                handler.removeCallbacks(aVar);
            }
            Handler handler2 = f60341d;
            if (handler2 == null) {
                return;
            }
            handler2.post(aVar);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    public final void i() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1063384316")) {
            ((Integer) iSurgeon.surgeon$dispatch("1063384316", new Object[]{this})).getClass();
            return;
        }
        com.aliexpress.android.aeflash.monitor.c cVar = f60342e;
        if (cVar == null) {
            return;
        }
        cVar.b();
        cVar.c();
    }

    @Nullable
    public final StartupContext j() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1456800459") ? (StartupContext) iSurgeon.surgeon$dispatch("-1456800459", new Object[]{this}) : f60340c;
    }

    public final int k() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1632340359")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1632340359", new Object[]{this})).intValue();
        }
        com.aliexpress.android.aeflash.monitor.c cVar = f60342e;
        if (cVar == null) {
            return 0;
        }
        return cVar.c();
    }

    public final void l(@NotNull Application ctx) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1396886326")) {
            iSurgeon.surgeon$dispatch("1396886326", new Object[]{this, ctx});
        } else {
            i.f(ctx, "ctx");
            mv.b.c(ctx, new m0());
        }
    }

    public final void m(@NotNull iv.a aVar, @NotNull Application context, boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1515437333")) {
            iSurgeon.surgeon$dispatch("-1515437333", new Object[]{this, aVar, context, Boolean.valueOf(z12)});
            return;
        }
        i.f(context, "context");
        f60339b = aVar;
        f60341d = new Handler(Looper.getMainLooper());
        f60342e = new com.aliexpress.android.aeflash.monitor.c(context);
        f60343f = Boolean.valueOf(z12);
        f60344g = com.aliexpress.android.aeflash.utils.a.f17637a.b(context);
    }

    public final void n(Application application) {
        File dir;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "572142319")) {
            iSurgeon.surgeon$dispatch("572142319", new Object[]{this, application});
            return;
        }
        String name = null;
        if (application == null) {
            dir = null;
        } else {
            try {
                dir = application.getDir("tombstone", 0);
            } catch (Exception e12) {
                e12.printStackTrace();
                return;
            }
        }
        StringBuilder sb2 = new StringBuilder();
        if (dir != null) {
            name = dir.getName();
        }
        sb2.append((Object) name);
        String str = File.separator;
        sb2.append((Object) str);
        sb2.append("com.alibaba.module.demo");
        sb2.append((Object) str);
        sb2.append("crashsdk");
        String string = sb2.toString();
        String str2 = string + ((Object) str) + "logs";
        String str3 = string + ((Object) str) + "tags";
        Bundle bundle = new Bundle();
        bundle.putString("mCrashLogsFolderName", str2);
        bundle.putString("mTagFilesFolderName", str3);
        bundle.putString("mJavaCrashLogFileName", "java_" + System.currentTimeMillis() + "_java.log");
        bundle.putString("mNativeCrashLogFileName", "native_" + System.currentTimeMillis() + "_jni.log");
        bundle.putBoolean("enableJavaLog", false);
        bundle.putBoolean("enableUnexpLog", true);
        bundle.putBoolean("mCallJavaDefaultHandler", false);
        bundle.putBoolean("mCallNativeDefaultHandler", false);
        bundle.putBoolean("mZipLog", false);
        bundle.putBoolean("mEnableStatReport", false);
        bundle.putBoolean("useApplicationContext", false);
        bundle.putBoolean("mSyncUploadSetupCrashLogs", false);
        bundle.putInt("mDisableSignals", 16384);
        bundle.putInt("mDisableBackgroundSignals", 16384);
        bundle.putInt("mCrashRestartInterval", -1);
        CrashApi crashApiCreateInstanceEx = CrashApi.createInstanceEx(application, "native", false, bundle);
        i.e(crashApiCreateInstanceEx, "createInstanceEx(context, \"native\", false, args)");
        crashApiCreateInstanceEx.registerCallback(1, new e());
    }

    public final boolean o() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "309564733")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("309564733", new Object[]{this})).booleanValue();
        }
        StartupContext startupContext = f60340c;
        if (startupContext == null) {
            return false;
        }
        return !startupContext.isLaunchFromActivity();
    }

    public final boolean p(@Nullable Application application) {
        SharedPreferences sharedPreferences;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-795451308")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-795451308", new Object[]{this, application})).booleanValue();
        }
        if (application == null || (sharedPreferences = application.getSharedPreferences("safemode", 0)) == null) {
            return false;
        }
        return sharedPreferences.getBoolean("enable_native_crash_v2", false);
    }

    public final boolean q(@Nullable Application application) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "88500876")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("88500876", new Object[]{this, application})).booleanValue();
        }
        SharedPreferences sharedPreferences = application == null ? null : application.getSharedPreferences("safemode", 0);
        if (sharedPreferences == null) {
            return true;
        }
        return sharedPreferences.getBoolean("enable_safemode", true);
    }

    public final void r(@Nullable StartupContext startupContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-100128015")) {
            iSurgeon.surgeon$dispatch("-100128015", new Object[]{this, startupContext});
        } else {
            if (startupContext == null) {
                return;
            }
            f60340c = startupContext;
        }
    }

    public final void s(@NotNull Application context) {
        iv.a aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1499144611")) {
            iSurgeon.surgeon$dispatch("1499144611", new Object[]{this, context});
            return;
        }
        i.f(context, "context");
        try {
            if (f60344g) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "328732942")) {
                    iSurgeon2.surgeon$dispatch("328732942", new Object[]{this});
                } else {
                    final Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
                    Thread.setDefaultUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() { // from class: kv.c
                        @Override // java.lang.Thread.UncaughtExceptionHandler
                        public final void uncaughtException(Thread thread, Throwable th2) {
                            f.d(defaultUncaughtExceptionHandler, thread, th2);
                        }
                    });
                }
                if (i.a(f60343f, Boolean.TRUE)) {
                    n(context);
                }
                com.aliexpress.android.aeflash.utils.e eVar = com.aliexpress.android.aeflash.utils.e.f17641a;
                eVar.a("SafeMode", i.l(f60343f, " onInitNativeCrashHandler "));
                f60345h = SystemClock.uptimeMillis();
                com.aliexpress.android.aeflash.monitor.c cVar = f60342e;
                int iC = cVar == null ? 0 : cVar.c();
                com.aliexpress.android.aeflash.monitor.c cVar2 = f60342e;
                int iB = cVar2 == null ? 0 : cVar2.b();
                eVar.a("SafeMode", " crashCount: " + iB + ", startupCrashCount " + iC);
                if ((iB > 0 || iC > 0) && (aVar = f60339b) != null) {
                    aVar.b();
                }
                if (iC < 2) {
                    f();
                    g();
                    return;
                }
                iv.a aVar2 = f60339b;
                if (aVar2 != null) {
                    aVar2.c(f60342e);
                }
                com.aliexpress.android.aeflash.monitor.c cVar3 = f60342e;
                if (cVar3 == null) {
                    return;
                }
                cVar3.h();
            }
        } catch (Throwable th2) {
            if (th2 instanceof FrequentlyCrashException) {
                throw th2;
            }
            th2.printStackTrace();
        }
    }

    public final void t() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-47980896")) {
            iSurgeon.surgeon$dispatch("-47980896", new Object[]{this});
            return;
        }
        if (Math.abs(com.aliexpress.android.aeflash.utils.i.f17653a.c(f60345h)) <= 50000) {
            com.aliexpress.android.aeflash.monitor.c cVar = f60342e;
            if (cVar != null) {
                cVar.e();
            }
            g();
            return;
        }
        com.aliexpress.android.aeflash.monitor.c cVar2 = f60342e;
        if (cVar2 != null) {
            cVar2.h();
        }
        com.aliexpress.android.aeflash.monitor.c cVar3 = f60342e;
        if (cVar3 != null) {
            cVar3.d();
        }
        f();
    }
}
