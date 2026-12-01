package aa0;

import android.app.Activity;
import android.app.Application;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.activity.ComponentActivity;
import com.alibaba.aliexpresshd.home.ui.MainActivity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.optimize.startup.abtest.StartupAB;
import com.aliexpress.module.home.kr.anc.tab.KRHomeFragmentV5;
import com.aliexpress.service.app.BaseApplication;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class z implements Application.ActivityLifecycleCallbacks, qr0.i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final z a = new z();

    @NotNull
    public static final AtomicBoolean b = new AtomicBoolean(false);
    public static final boolean c;

    @NotNull
    public static final kotlin.e d;

    @Nullable
    public static volatile String e;

    @NotNull
    public static final x90.a f;

    @NotNull
    public static final Handler g;

    @Nullable
    public static final v h;

    static {
        boolean z = Build.VERSION.SDK_INT >= 34;
        c = z;
        d = kotlin.f.b(new u());
        x90.a aVar = new x90.a();
        aVar.a = 0L;
        f = aVar;
        g = new Handler(Looper.getMainLooper());
        h = z ? new v() : null;
    }

    public static boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2106852107") ? ((Boolean) iSurgeon.surgeon$dispatch("-2106852107", new Object[0])).booleanValue() : StartupAB.G().T();
    }

    public static void b() {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1258647414")) {
            iSurgeon.surgeon$dispatch("1258647414", new Object[0]);
            return;
        }
        if (StartupAB.G().q0()) {
            return;
        }
        try {
            za0.i iVar = (za0.i) za0.k.d(za0.i.class);
            if (iVar != null && !iVar.b()) {
                com.aliexpress.module.launcher.monitor.util.a.c("ReportUserScreenshotUtEvent", "isLogined false, do nothing", new Object[0]);
                return;
            }
            obj = Result.constructor-impl(kotlin.l.a);
            Throwable th = Result.exceptionOrNull-impl(obj);
            if (th != null) {
                com.aliexpress.module.launcher.monitor.util.a.c("ReportUserScreenshotUtEvent", d8.b.a("get login status error: ", th), new Object[0]);
                th.printStackTrace();
            }
            com.aliexpress.module.launcher.monitor.util.a.b("ReportUserScreenshotUtEvent", "onScreenCaptured: " + e, new Object[0]);
            f.a(new x(0));
        } catch (Throwable th2) {
            obj = Result.constructor-impl(kotlin.g.a(th2));
        }
    }

    public static void c(WeakReference weakReference) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "265720393")) {
            iSurgeon.surgeon$dispatch("265720393", new Object[]{weakReference});
            return;
        }
        Activity activity = (Activity) weakReference.get();
        if (activity == null || activity.isFinishing() || activity.isDestroyed()) {
            return;
        }
        try {
            k0.a.g(activity, null, null, false);
            obj = Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            th2.printStackTrace();
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static void d(Application application) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1777310029")) {
            iSurgeon.surgeon$dispatch("-1777310029", new Object[]{application});
            return;
        }
        List activities = BaseApplication.getActivities();
        int size = activities.size();
        z zVar = a;
        if (size == 1) {
            Activity activity = (Activity) activities.get(0);
            e = activity.getClass().getName();
            com.aliexpress.module.launcher.monitor.util.a.b("ReportUserScreenshotUtEvent", "init first activity routing: " + activity, new Object[0]);
            o0.a.h();
            if (!zVar.g(activity)) {
                zVar.f(activity);
            }
        }
        application.registerActivityLifecycleCallbacks(zVar);
    }

    public static void e() {
        Object obj;
        final int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1268600920")) {
            iSurgeon.surgeon$dispatch("1268600920", new Object[0]);
            return;
        }
        com.aliexpress.module.launcher.monitor.util.a.c("ReportUserScreenshotUtEvent", "report user screenshot, after debounce: " + e, new Object[0]);
        try {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "444172213")) {
                iSurgeon2.surgeon$dispatch("444172213", new Object[]{a});
            } else {
                Activity topActivity = BaseApplication.getTopActivity();
                if (topActivity != null && !topActivity.isFinishing() && !topActivity.isDestroyed()) {
                    final WeakReference weakReference = new WeakReference(topActivity);
                    g.postDelayed(new Runnable() { // from class: aa0.y
                        @Override // java.lang.Runnable
                        public final void run() {
                            switch (i) {
                                case 0:
                                    z.c((WeakReference) weakReference);
                                    break;
                                case 1:
                                    ((ComponentActivity) weakReference).invalidateMenu();
                                    break;
                                case 2:
                                    MainActivity.F((MainActivity) weakReference);
                                    break;
                                default:
                                    KRHomeFragmentV5.o3((KRHomeFragmentV5) weakReference);
                                    break;
                            }
                        }
                    }, 200L);
                }
            }
            obj = Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            th2.printStackTrace();
        }
    }

    public final void f(Activity activity) {
        v vVar;
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "96721369")) {
            iSurgeon.surgeon$dispatch("96721369", new Object[]{this, activity});
            return;
        }
        if (!c || (vVar = h) == null) {
            return;
        }
        try {
            activity.registerScreenCaptureCallback(activity.getMainExecutor(), vVar);
            obj = Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            th2.printStackTrace();
        }
    }

    public final boolean g(Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-557038817")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-557038817", new Object[]{this, activity})).booleanValue();
        }
        if (!StartupAB.G().q0()) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1571385320") ? ((Boolean) iSurgeon2.surgeon$dispatch("1571385320", new Object[]{this})).booleanValue() : ((Boolean) d.getValue()).booleanValue()) {
                String name = activity.getClass().getName();
                if (r0.a().contains(name) || name.equals("com.aliexpress.module.share.ui.AEShareV2Activity")) {
                }
            }
            return false;
        }
        return true;
    }

    public final void init(@NotNull Application application) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1087908731")) {
            iSurgeon.surgeon$dispatch("1087908731", new Object[]{this, application});
            return;
        }
        StringBuilder sb = new StringBuilder("init: sdk=");
        sb.append(Build.VERSION.SDK_INT);
        sb.append(", target34=");
        boolean z = c;
        sb.append(z);
        sb.append(", floatingPanel=");
        sb.append(StartupAB.G().q0());
        com.aliexpress.module.launcher.monitor.util.a.b("ReportUserScreenshotUtEvent", sb.toString(), new Object[0]);
        if (!z) {
            com.aliexpress.module.launcher.monitor.util.a.c("ReportUserScreenshotUtEvent", "screenCaptureCallback unavailable below Android 14, old chain skipped, new chain still active", new Object[0]);
            if (!StartupAB.G().q0()) {
                return;
            }
        }
        if (b.compareAndSet(false, true)) {
            com.aliexpress.module.launcher.monitor.util.a.c("ReportUserScreenshotUtEvent", "hasUiOpened " + BaseApplication.hasOpenActivity() + ", registerActivityLifecycleCallbacks", new Object[0]);
            o0.a.e(application);
            new Handler(Looper.getMainLooper()).post(new w(application, 0));
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(@NotNull Activity activity, @Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-779195226")) {
            iSurgeon.surgeon$dispatch("-779195226", new Object[]{this, activity, bundle});
        } else {
            kotlin.jvm.internal.i.f(activity, "activity");
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(@NotNull Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-624603235")) {
            iSurgeon.surgeon$dispatch("-624603235", new Object[]{this, activity});
        } else {
            kotlin.jvm.internal.i.f(activity, "activity");
            h0.a.l(activity);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(@NotNull Activity activity) {
        v vVar;
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-93402262")) {
            iSurgeon.surgeon$dispatch("-93402262", new Object[]{this, activity});
            return;
        }
        kotlin.jvm.internal.i.f(activity, "activity");
        com.aliexpress.module.launcher.monitor.util.a.b("ReportUserScreenshotUtEvent", "onActivityPaused: activity=".concat(activity.getClass().getName()), new Object[0]);
        h0.a.l(activity);
        o0.a.g();
        if (g(activity)) {
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "477433906")) {
            iSurgeon2.surgeon$dispatch("477433906", new Object[]{this, activity});
            return;
        }
        if (!c || (vVar = h) == null) {
            return;
        }
        try {
            activity.unregisterScreenCaptureCallback(vVar);
            obj = Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            th2.printStackTrace();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(@NotNull Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1010995551")) {
            iSurgeon.surgeon$dispatch("1010995551", new Object[]{this, activity});
            return;
        }
        kotlin.jvm.internal.i.f(activity, "activity");
        e = activity.getClass().getName();
        boolean zG = g(activity);
        com.aliexpress.module.launcher.monitor.util.a.b("ReportUserScreenshotUtEvent", "onActivityResumed: activity=" + e + ", floatingPanel=" + StartupAB.G().q0() + ", skipScreenCaptureCallback=" + zG, new Object[0]);
        o0.a.h();
        if (zG) {
            return;
        }
        f(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(@NotNull Activity activity, @NotNull Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "441764989")) {
            iSurgeon.surgeon$dispatch("441764989", new Object[]{this, activity, bundle});
        } else {
            kotlin.jvm.internal.i.f(activity, "activity");
            kotlin.jvm.internal.i.f(bundle, "outState");
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(@NotNull Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "196739573")) {
            iSurgeon.surgeon$dispatch("196739573", new Object[]{this, activity});
        } else {
            kotlin.jvm.internal.i.f(activity, "activity");
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(@NotNull Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-12091863")) {
            iSurgeon.surgeon$dispatch("-12091863", new Object[]{this, activity});
        } else {
            kotlin.jvm.internal.i.f(activity, "activity");
        }
    }
}
