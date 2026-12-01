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
    public static final Class<?> f1712a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Field f1713b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Field f1714c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Method f1715d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Method f1716e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Method f1717f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Handler f1718g;

    public static final class a implements Application.ActivityLifecycleCallbacks {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f1719a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Activity f1720b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f1721c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f1722d = false;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f1723e = false;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f1724f = false;

        public a(@NonNull Activity activity) {
            this.f1720b = activity;
            this.f1721c = activity.hashCode();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityCreated(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityDestroyed(Activity activity) {
            if (this.f1720b == activity) {
                this.f1720b = null;
                this.f1723e = true;
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityPaused(Activity activity) {
            if (!this.f1723e || this.f1724f || this.f1722d) {
                return;
            }
            Object obj = this.f1719a;
            try {
                Object obj2 = g.f1714c.get(activity);
                if (obj2 == obj && activity.hashCode() == this.f1721c) {
                    g.f1718g.postAtFrontOfQueue(new f(g.f1713b.get(activity), obj2));
                    this.f1724f = true;
                    this.f1719a = null;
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
            if (this.f1720b == activity) {
                this.f1722d = true;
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
        f1718g = new Handler(Looper.getMainLooper());
        Method method = null;
        try {
            cls = Class.forName("android.app.ActivityThread");
        } catch (Throwable unused) {
            cls = null;
        }
        f1712a = cls;
        try {
            declaredField = Activity.class.getDeclaredField("mMainThread");
            declaredField.setAccessible(true);
        } catch (Throwable unused2) {
            declaredField = null;
        }
        f1713b = declaredField;
        try {
            declaredField2 = Activity.class.getDeclaredField("mToken");
            declaredField2.setAccessible(true);
        } catch (Throwable unused3) {
            declaredField2 = null;
        }
        f1714c = declaredField2;
        Class<?> cls3 = f1712a;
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
        f1715d = declaredMethod;
        Class<?> cls4 = f1712a;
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
        f1716e = declaredMethod2;
        Class<?> cls5 = f1712a;
        int i10 = Build.VERSION.SDK_INT;
        if ((i10 == 26 || i10 == 27) && cls5 != null) {
            try {
                Method declaredMethod3 = cls5.getDeclaredMethod("requestRelaunchActivity", IBinder.class, List.class, List.class, Integer.TYPE, cls2, Configuration.class, Configuration.class, cls2, cls2);
                declaredMethod3.setAccessible(true);
                method = declaredMethod3;
            } catch (Throwable unused6) {
            }
        }
        f1717f = method;
    }
}
