package com.aliexpress.service.app;

import android.app.Activity;
import android.app.Application;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.core.view.g2;
import androidx.core.view.h1;
import androidx.fragment.app.Fragment;
import dh0.f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class BaseApplication extends BaseCompatApplication {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final ArrayList f39202f = new ArrayList();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f39203a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList<c> f39204b = new ArrayList<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList<b> f39205c = new ArrayList<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList<d> f39206d = new ArrayList<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList<e> f39207e = new ArrayList<>();

    public class a implements Application.ActivityLifecycleCallbacks {
        public a() {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityCreated(Activity activity, Bundle bundle) {
            BaseApplication.f39202f.add(activity);
            BaseApplication.access$100(activity.getWindow());
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityDestroyed(Activity activity) {
            BaseApplication.f39202f.remove(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityPaused(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityResumed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStarted(Activity activity) {
            BaseApplication.access$200(BaseApplication.this, true);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStopped(Activity activity) {
            BaseApplication.access$200(BaseApplication.this, false);
        }
    }

    public interface b {
        void a(Activity activity);

        void b(Activity activity);
    }

    public interface c {
        void onApplicationEnterBackground(Application application);

        void onApplicationEnterForeground(Application application);
    }

    public interface d {
        void a();

        void b();

        void c();

        void d();

        void e();

        void f();

        void g();

        void h();

        void i();
    }

    public interface e {
        void a();
    }

    public static void access$100(Window window) {
        int i12;
        g2.e bVar;
        if (window != null && (i12 = Build.VERSION.SDK_INT) >= 35) {
            try {
                h1.a(window, false);
                window.setStatusBarColor(0);
                window.setNavigationBarColor(0);
                if (i12 >= 28) {
                    int i13 = i12 >= 30 ? 3 : 1;
                    WindowManager.LayoutParams attributes = window.getAttributes();
                    if (attributes.layoutInDisplayCutoutMode != i13) {
                        attributes.layoutInDisplayCutoutMode = i13;
                        window.setAttributes(attributes);
                    }
                }
                if (i12 >= 29) {
                    window.setStatusBarContrastEnforced(false);
                    window.setNavigationBarContrastEnforced(false);
                }
                boolean z12 = !f.d();
                View decorView = window.getDecorView();
                if (i12 >= 30) {
                    bVar = new g2.d(window);
                } else if (i12 >= 26) {
                    bVar = new g2.c(window, decorView);
                } else {
                    bVar = i12 >= 23 ? new g2.b(window, decorView) : new g2.a(window, decorView);
                }
                bVar.a(z12);
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }
    }

    public static void access$200(BaseApplication baseApplication, boolean z12) {
        Object[] objArrB;
        Object[] objArrB2;
        int i12 = 0;
        if (z12) {
            int i13 = baseApplication.f39203a;
            baseApplication.f39203a = i13 + 1;
            if (i13 != 0 || (objArrB2 = baseApplication.b()) == null) {
                return;
            }
            int length = objArrB2.length;
            while (i12 < length) {
                ((c) objArrB2[i12]).onApplicationEnterForeground(baseApplication);
                i12++;
            }
            return;
        }
        int i14 = baseApplication.f39203a - 1;
        baseApplication.f39203a = i14;
        if (i14 != 0 || (objArrB = baseApplication.b()) == null) {
            return;
        }
        int length2 = objArrB.length;
        while (i12 < length2) {
            ((c) objArrB[i12]).onApplicationEnterBackground(baseApplication);
            i12++;
        }
    }

    public static void finishAllActivity() {
        try {
            Iterator it = f39202f.iterator();
            while (it.hasNext()) {
                ((Activity) it.next()).finish();
            }
        } catch (Throwable unused) {
        }
    }

    public static List<Activity> getActivities() {
        return f39202f;
    }

    public static Activity getTopActivity() {
        ArrayList arrayList = f39202f;
        if (arrayList.isEmpty()) {
            return null;
        }
        return (Activity) ah1.c.a(1, arrayList);
    }

    public static boolean hasOpenActivity() {
        return !f39202f.isEmpty();
    }

    public static int indexOf(Activity activity) {
        if (activity != null) {
            return f39202f.indexOf(activity);
        }
        return -1;
    }

    public final Object[] a() {
        Object[] array;
        synchronized (this.f39205c) {
            try {
                array = this.f39205c.size() > 0 ? this.f39205c.toArray() : null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return array;
    }

    public final Object[] b() {
        Object[] array;
        synchronized (this.f39204b) {
            try {
                array = this.f39204b.size() > 0 ? this.f39204b.toArray() : null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return array;
    }

    public final Object[] c() {
        Object[] array;
        synchronized (this.f39206d) {
            try {
                array = this.f39206d.size() > 0 ? this.f39206d.toArray() : null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return array;
    }

    public void dispatchActivityUserInteractionInner(Activity activity) {
        Object[] objArrA = a();
        if (objArrA != null) {
            for (Object obj : objArrA) {
                ((b) obj).b(activity);
            }
        }
    }

    public void dispatchActivityUserLeaveHintInner(Activity activity) {
        Object[] objArrA = a();
        if (objArrA != null) {
            for (Object obj : objArrA) {
                ((b) obj).a(activity);
            }
        }
    }

    public void dispatchFragmentAttachedInner(Fragment fragment, Activity activity) {
        Object[] objArrC = c();
        if (objArrC != null) {
            for (Object obj : objArrC) {
                ((d) obj).a();
            }
        }
    }

    public void dispatchFragmentCreatedInner(Fragment fragment, Bundle bundle) {
        Object[] objArrC = c();
        if (objArrC != null) {
            for (Object obj : objArrC) {
                ((d) obj).i();
            }
        }
    }

    public void dispatchFragmentDestroyedInner(Fragment fragment) {
        Object[] objArrC = c();
        if (objArrC != null) {
            for (Object obj : objArrC) {
                ((d) obj).f();
            }
        }
    }

    public void dispatchFragmentDetachedInner(Fragment fragment) {
        Object[] objArrC = c();
        if (objArrC != null) {
            for (Object obj : objArrC) {
                ((d) obj).d();
            }
        }
    }

    public void dispatchFragmentPausedInner(Fragment fragment) {
        Object[] objArrC = c();
        if (objArrC != null) {
            for (Object obj : objArrC) {
                ((d) obj).h();
            }
        }
    }

    public void dispatchFragmentResumedInner(Fragment fragment) {
        Object[] objArrC = c();
        if (objArrC != null) {
            for (Object obj : objArrC) {
                ((d) obj).g();
            }
        }
    }

    public void dispatchFragmentSaveInstanceStateInner(Fragment fragment, Bundle bundle) {
        Object[] objArrC = c();
        if (objArrC != null) {
            for (Object obj : objArrC) {
                ((d) obj).b();
            }
        }
    }

    public void dispatchFragmentStartedInner(Fragment fragment) {
        Object[] objArrC = c();
        if (objArrC != null) {
            for (Object obj : objArrC) {
                ((d) obj).e();
            }
        }
    }

    public void dispatchFragmentStoppedInner(Fragment fragment) {
        Object[] objArrC = c();
        if (objArrC != null) {
            for (Object obj : objArrC) {
                ((d) obj).c();
            }
        }
    }

    public void dispatchFragmentViewCreatedInner(Fragment fragment, View view, Bundle bundle) {
        Object[] array;
        synchronized (this.f39207e) {
            try {
                array = this.f39207e.size() > 0 ? this.f39207e.toArray() : null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (array != null) {
            for (Object obj : array) {
                ((e) obj).a();
            }
        }
    }

    public boolean isApplicationForground() {
        return this.f39203a > 0;
    }

    @Override // com.aliexpress.service.app.BaseCompatApplication, android.app.Application
    public void onCreate() {
        super.onCreate();
        registerActivityLifecycleCallbacks(new a());
    }

    public void registerActivityUserCallbacks(b bVar) {
        synchronized (this.f39205c) {
            this.f39205c.add(bVar);
        }
    }

    public void registerApplicationCallbacks(c cVar) {
        synchronized (this.f39204b) {
            this.f39204b.add(cVar);
        }
    }

    public void registerFragmentLifecycleCallbacks(d dVar) {
        synchronized (this.f39206d) {
            this.f39206d.add(dVar);
        }
    }

    public void registerFragmentViewCallbacks(e eVar) {
        synchronized (this.f39207e) {
            this.f39207e.add(eVar);
        }
    }

    public void unregisterActivityUserCallbacks(b bVar) {
        synchronized (this.f39205c) {
            this.f39205c.remove(bVar);
        }
    }

    public void unregisterApplicationCallbacks(c cVar) {
        synchronized (this.f39204b) {
            this.f39204b.remove(cVar);
        }
    }

    public void unregisterFragmentLifecycleCallbacks(d dVar) {
        synchronized (this.f39206d) {
            this.f39206d.remove(dVar);
        }
    }

    public void unregisterFragmentViewCallbacks(e eVar) {
        synchronized (this.f39207e) {
            this.f39207e.remove(eVar);
        }
    }

    public static boolean hasOpenActivity(String str) {
        if (str != null) {
            ArrayList arrayList = f39202f;
            if (!arrayList.isEmpty()) {
                int size = arrayList.size();
                for (int i12 = 0; i12 < size; i12++) {
                    if (str.equals(((Activity) arrayList.get(i12)).getClass().getName())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
