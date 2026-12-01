package u3;

import android.app.Activity;
import android.app.Application;
import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import android.os.Bundle;
import anet.channel.util.ALog;
import com.taobao.application.common.ApmManager;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final CopyOnWriteArraySet<InterfaceC0205d> f16346a = new CopyOnWriteArraySet<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile long f16347b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile boolean f16348c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final b f16349d = new b();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final c f16350e = new c();

    public static class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f16351a;

        public a(boolean z10) {
            this.f16351a = z10;
        }

        @Override // java.lang.Runnable
        public final void run() {
            for (InterfaceC0205d interfaceC0205d : d.f16346a) {
                try {
                    if (this.f16351a) {
                        interfaceC0205d.forground();
                    } else {
                        interfaceC0205d.background();
                    }
                } catch (Exception e10) {
                    ALog.d("awcn.AppLifeCycle", "notifyListener exception.", null, e10, new Object[0]);
                }
            }
        }
    }

    /* JADX INFO: renamed from: u3.d$d, reason: collision with other inner class name */
    public interface InterfaceC0205d {
        void background();

        void forground();
    }

    public static void a() {
        ALog.e("awcn.AppLifeCycle", "registerApmEventListener", null, new Object[0]);
        try {
            ApmManager.addApmEventListener(new u3.c());
        } catch (Exception e10) {
            ALog.d("awcn.AppLifeCycle", "registerApmEventListener exception. e=" + e10.toString(), null, e10, new Object[0]);
            if (anet.channel.b.K()) {
                ((Application) anet.channel.g.d().getApplicationContext()).registerActivityLifecycleCallbacks(f16349d);
                anet.channel.g.d().registerComponentCallbacks(f16350e);
            }
        }
    }

    public static void b(boolean z10) {
        ALog.f("awcn.AppLifeCycle", "notifyListener", null, "foreground", Boolean.valueOf(z10));
        g3.a.f13434b.b("Lifecycle", z10 ? "foreground" : "background");
        t3.b.g(new a(z10));
    }

    public static void c() {
        if (anet.channel.g.m()) {
            return;
        }
        anet.channel.g.r(true);
        f16347b = System.currentTimeMillis();
        anet.channel.strategy.a.f4017g.i();
        b(false);
    }

    public static void d() {
        if (anet.channel.g.m()) {
            anet.channel.g.r(false);
            f16348c = false;
            b(true);
        }
    }

    public static void e(InterfaceC0205d interfaceC0205d) {
        if (interfaceC0205d != null) {
            f16346a.add(interfaceC0205d);
        }
    }

    public static class c implements ComponentCallbacks2 {
        @Override // android.content.ComponentCallbacks2
        public final void onTrimMemory(int i10) {
            ALog.f("awcn.AppLifeCycle", "onTrimMemory", null, "level", Integer.valueOf(i10));
            if (i10 == 20) {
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
                d.f16348c = true;
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityResumed(Activity activity) {
            d.d();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStarted(Activity activity) {
            if (anet.channel.g.m()) {
                d.f16348c = true;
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
