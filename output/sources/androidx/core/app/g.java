package androidx.core.app;

import android.app.Activity;
import android.app.Application;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Class<?> f2240a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Field f2241b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Field f2242c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Method f2243d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Method f2244e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Method f2245f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Handler f2246g;

    public static final class a implements Application.ActivityLifecycleCallbacks {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f2247a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Activity f2248b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f2249c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f2250d = false;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f2251e = false;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f2252f = false;

        public a(@NonNull Activity activity) {
            this.f2248b = activity;
            this.f2249c = activity.hashCode();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityCreated(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityDestroyed(Activity activity) {
            if (this.f2248b == activity) {
                this.f2248b = null;
                this.f2251e = true;
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityPaused(Activity activity) {
            if (!this.f2251e || this.f2252f || this.f2250d) {
                return;
            }
            Object obj = this.f2247a;
            try {
                Object obj2 = g.f2242c.get(activity);
                if (obj2 == obj && activity.hashCode() == this.f2249c) {
                    g.f2246g.postAtFrontOfQueue(new f(g.f2241b.get(activity), obj2));
                    this.f2252f = true;
                    this.f2247a = null;
                }
            } catch (Throwable unused) {
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityResumed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStarted(Activity activity) {
            if (this.f2248b == activity) {
                this.f2250d = true;
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStopped(Activity activity) {
        }
    }

    static {
        Class<?> cls;
        Field declaredField;
        Field declaredField2;
        Method declaredMethod;
        Method declaredMethod2;
        Class<?> cls2 = Boolean.TYPE;
        f2246g = new Handler(Looper.getMainLooper());
        Method method = null;
        try {
            cls = Class.forName("android.app.ActivityThread");
        } catch (Throwable unused) {
            cls = null;
        }
        f2240a = cls;
        try {
            declaredField = Activity.class.getDeclaredField("mMainThread");
            declaredField.setAccessible(true);
        } catch (Throwable unused2) {
            declaredField = null;
        }
        f2241b = declaredField;
        try {
            declaredField2 = Activity.class.getDeclaredField("mToken");
            declaredField2.setAccessible(true);
        } catch (Throwable unused3) {
            declaredField2 = null;
        }
        f2242c = declaredField2;
        Class<?> cls3 = f2240a;
        if (cls3 == null) {
            declaredMethod = null;
        } else {
            try {
                declaredMethod = cls3.getDeclaredMethod("performStopActivity", IBinder.class, cls2, String.class);
                declaredMethod.setAccessible(true);
            } catch (Throwable unused4) {
                declaredMethod = null;
            }
        }
        f2243d = declaredMethod;
        Class<?> cls4 = f2240a;
        if (cls4 == null) {
            declaredMethod2 = null;
        } else {
            try {
                declaredMethod2 = cls4.getDeclaredMethod("performStopActivity", IBinder.class, cls2);
                declaredMethod2.setAccessible(true);
            } catch (Throwable unused5) {
                declaredMethod2 = null;
            }
        }
        f2244e = declaredMethod2;
        Class<?> cls5 = f2240a;
        int i12 = Build.VERSION.SDK_INT;
        if ((i12 == 26 || i12 == 27) && cls5 != null) {
            try {
                Method declaredMethod3 = cls5.getDeclaredMethod("requestRelaunchActivity", IBinder.class, List.class, List.class, Integer.TYPE, cls2, Configuration.class, Configuration.class, cls2, cls2);
                declaredMethod3.setAccessible(true);
                method = declaredMethod3;
            } catch (Throwable unused6) {
            }
        }
        f2245f = method;
    }
}
