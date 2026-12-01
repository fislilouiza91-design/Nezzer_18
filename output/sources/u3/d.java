package u3;

import android.app.Activity;
import android.app.Application;
import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import android.os.Bundle;
import anet.channel.util.ALog;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.taobao.application.common.ApmManager;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final CopyOnWriteArraySet<InterfaceC0981d> f70273a = new CopyOnWriteArraySet<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile long f70274b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile boolean f70275c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final b f70276d = new b();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final c f70277e = new c();

    public static class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f70278a;

        public a(boolean z12) {
            this.f70278a = z12;
        }

        @Override // java.lang.Runnable
        public final void run() {
            for (InterfaceC0981d interfaceC0981d : d.f70273a) {
                try {
                    if (this.f70278a) {
                        interfaceC0981d.forground();
                    } else {
                        interfaceC0981d.background();
                    }
                } catch (Exception e12) {
                    ALog.d("awcn.AppLifeCycle", "notifyListener exception.", null, e12, new Object[0]);
                }
            }
        }
    }

    /* JADX INFO: renamed from: u3.d$d, reason: collision with other inner class name */
    public interface InterfaceC0981d {
        void background();

        void forground();
    }

    public static void a() {
        ALog.e("awcn.AppLifeCycle", "registerApmEventListener", null, new Object[0]);
        try {
            ApmManager.addApmEventListener(new u3.c());
        } catch (Exception e12) {
            ALog.d("awcn.AppLifeCycle", "registerApmEventListener exception. e=" + e12.toString(), null, e12, new Object[0]);
            if (anet.channel.b.K()) {
                ((Application) anet.channel.g.d().getApplicationContext()).registerActivityLifecycleCallbacks(f70276d);
                anet.channel.g.d().registerComponentCallbacks(f70277e);
            }
        }
    }

    public static void b(boolean z12) {
        ALog.f("awcn.AppLifeCycle", "notifyListener", null, "foreground", Boolean.valueOf(z12));
        g3.a.f53343b.b("Lifecycle", z12 ? "foreground" : "background");
        t3.b.g(new a(z12));
    }

    public static void c() {
        if (anet.channel.g.m()) {
            return;
        }
        anet.channel.g.r(true);
        f70274b = System.currentTimeMillis();
        anet.channel.strategy.a.f4558g.i();
        b(false);
    }

    public static void d() {
        if (anet.channel.g.m()) {
            anet.channel.g.r(false);
            f70275c = false;
            b(true);
        }
    }

    public static void e(InterfaceC0981d interfaceC0981d) {
        if (interfaceC0981d != null) {
            f70273a.add(interfaceC0981d);
        }
    }

    public static class c implements ComponentCallbacks2 {
        @Override // android.content.ComponentCallbacks2
        public final void onTrimMemory(int i12) {
            ALog.f("awcn.AppLifeCycle", "onTrimMemory", null, FirebaseAnalytics.Param.LEVEL, Integer.valueOf(i12));
            if (i12 == 20) {
                d.c();
            }
        }

        @Override // android.content.ComponentCallbacks
        public final void onLowMemory() {
        }

        @Override // android.content.ComponentCallbacks
        public final void onConfigurationChanged(Configuration configuration) {
        }
    }

    public static class b implements Application.ActivityLifecycleCallbacks {
        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityCreated(Activity activity, Bundle bundle) {
            if (anet.channel.g.m()) {
                d.f70275c = true;
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityResumed(Activity activity) {
            d.d();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStarted(Activity activity) {
            if (anet.channel.g.m()) {
                d.f70275c = true;
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityDestroyed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityPaused(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStopped(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }
    }
}
