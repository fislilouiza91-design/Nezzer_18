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
    public static Context a = null;
    public static boolean b = false;
    public static volatile boolean c = false;
    public static volatile long d;
    public static final CopyOnWriteArraySet<b> e = new CopyOnWriteArraySet<>();
    public static final C0083a f;

    public interface b {
        void background();

        void foreground();
    }

    static {
        C0083a c0083a = new C0083a();
        c0083a.a = 0;
        f = c0083a;
    }

    public static void a(Context context) {
        if (context == null) {
            return;
        }
        try {
            a = context;
            if (b) {
                return;
            }
            Application application = context instanceof Application ? (Application) context : (Application) context.getApplicationContext();
            if (application == null) {
                spduLog.Tloge("tnetsdk.AppLifeCycle", null, "AppLifecycle initialize fail", "context", context);
            } else {
                application.registerActivityLifecycleCallbacks(f);
                b = true;
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static boolean b() {
        if (b) {
            return a == null || c;
        }
        try {
            Context context = g.a;
            return ((Boolean) g.class.getMethod("isAppBackground", new Class[0]).invoke(g.class, new Object[0])).booleanValue();
        } catch (Throwable unused) {
            return false;
        }
    }

    public static boolean c() {
        return b() && d > 0 && System.currentTimeMillis() - d > 60000;
    }

    /* JADX INFO: renamed from: iz1.a$a, reason: collision with other inner class name */
    public static class C0083a implements Application.ActivityLifecycleCallbacks {
        public volatile int a;

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStarted(Activity activity) {
            this.a++;
            if (a.b() && a.b()) {
                spduLog.Tloge("tnetsdk.AppLifeCycle", null, "[onForeground]", new Object[0]);
                a.c = false;
                f.a(new iz1.b(true));
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStopped(Activity activity) {
            this.a--;
            if (this.a > 0 || a.b()) {
                return;
            }
            this.a = 0;
            if (a.b()) {
                return;
            }
            spduLog.Tloge("tnetsdk.AppLifeCycle", null, "[onBackground]", new Object[0]);
            a.c = true;
            a.d = System.currentTimeMillis();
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
