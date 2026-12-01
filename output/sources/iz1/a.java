package iz1;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import anet.channel.g;
import java.util.concurrent.CopyOnWriteArraySet;
import org.android.spdy.spduLog;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Context f56720a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f56721b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile boolean f56722c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static volatile long f56723d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final CopyOnWriteArraySet<b> f56724e = new CopyOnWriteArraySet<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C0653a f56725f;

    public interface b {
        void background();

        void foreground();
    }

    static {
        C0653a c0653a = new C0653a();
        c0653a.f56726a = 0;
        f56725f = c0653a;
    }

    public static void a(Context context) {
        if (context == null) {
            return;
        }
        try {
            f56720a = context;
            if (f56721b) {
                return;
            }
            Application application = context instanceof Application ? (Application) context : (Application) context.getApplicationContext();
            if (application == null) {
                spduLog.Tloge("tnetsdk.AppLifeCycle", null, "AppLifecycle initialize fail", "context", context);
            } else {
                application.registerActivityLifecycleCallbacks(f56725f);
                f56721b = true;
            }
        } catch (Exception e12) {
            e12.printStackTrace();
        }
    }

    public static boolean b() {
        if (f56721b) {
            return f56720a == null || f56722c;
        }
        try {
            Context context = g.f4362a;
            return ((Boolean) g.class.getMethod("isAppBackground", new Class[0]).invoke(g.class, new Object[0])).booleanValue();
        } catch (Throwable unused) {
            return false;
        }
    }

    public static boolean c() {
        return b() && f56723d > 0 && System.currentTimeMillis() - f56723d > 60000;
    }

    /* JADX INFO: renamed from: iz1.a$a, reason: collision with other inner class name */
    public static class C0653a implements Application.ActivityLifecycleCallbacks {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public volatile int f56726a;

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStarted(Activity activity) {
            this.f56726a++;
            if (a.b() && a.b()) {
                spduLog.Tloge("tnetsdk.AppLifeCycle", null, "[onForeground]", new Object[0]);
                a.f56722c = false;
                f.a(new iz1.b(true));
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStopped(Activity activity) {
            this.f56726a--;
            if (this.f56726a > 0 || a.b()) {
                return;
            }
            this.f56726a = 0;
            if (a.b()) {
                return;
            }
            spduLog.Tloge("tnetsdk.AppLifeCycle", null, "[onBackground]", new Object[0]);
            a.f56722c = true;
            a.f56723d = System.currentTimeMillis();
            f.a(new iz1.b(false));
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityDestroyed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityPaused(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityResumed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityCreated(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }
    }
}
