package wg1;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewTreeObserver;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class f implements ViewTreeObserver.OnGlobalLayoutListener {

    @NotNull
    public static final HashMap d = new HashMap();

    @NotNull
    public final WeakReference<Activity> a;

    @NotNull
    public final Handler b = new Handler(Looper.getMainLooper());

    @NotNull
    public final AtomicBoolean c = new AtomicBoolean(false);

    public static final class a {
        @JvmStatic
        public static void a(@NotNull Activity activity) {
            int iHashCode = activity.hashCode();
            HashMap map = f.d;
            HashMap map2 = null;
            if (!dh1.a.b(f.class)) {
                try {
                    map2 = f.d;
                } catch (Throwable th) {
                    dh1.a.a(f.class, th);
                }
            }
            Integer numValueOf = Integer.valueOf(iHashCode);
            Object fVar = map2.get(numValueOf);
            if (fVar == null) {
                fVar = new f(activity);
                map2.put(numValueOf, fVar);
            }
            f fVar2 = (f) fVar;
            if (dh1.a.b(f.class)) {
                return;
            }
            try {
                if (dh1.a.b(fVar2)) {
                    return;
                }
                try {
                    if (fVar2.c.getAndSet(true)) {
                        return;
                    }
                    int i = com.facebook.appevents.internal.f.a;
                    View viewB = com.facebook.appevents.internal.f.b(fVar2.a.get());
                    if (viewB == null) {
                        return;
                    }
                    ViewTreeObserver viewTreeObserver = viewB.getViewTreeObserver();
                    if (viewTreeObserver.isAlive()) {
                        viewTreeObserver.addOnGlobalLayoutListener(fVar2);
                        fVar2.a();
                        return;
                    }
                    return;
                } catch (Throwable th2) {
                    dh1.a.a(fVar2, th2);
                    return;
                }
                dh1.a.a(f.class, th);
            } catch (Throwable th3) {
                dh1.a.a(f.class, th3);
            }
        }

        @JvmStatic
        public static void b(@NotNull Activity activity) {
            int iHashCode = activity.hashCode();
            HashMap map = f.d;
            HashMap map2 = null;
            if (!dh1.a.b(f.class)) {
                try {
                    map2 = f.d;
                } catch (Throwable th) {
                    dh1.a.a(f.class, th);
                }
            }
            f fVar = (f) map2.remove(Integer.valueOf(iHashCode));
            if (fVar == null || dh1.a.b(f.class)) {
                return;
            }
            try {
                if (!dh1.a.b(fVar)) {
                    try {
                        if (fVar.c.getAndSet(false)) {
                            int i = com.facebook.appevents.internal.f.a;
                            View viewB = com.facebook.appevents.internal.f.b(fVar.a.get());
                            if (viewB != null) {
                                ViewTreeObserver viewTreeObserver = viewB.getViewTreeObserver();
                                if (viewTreeObserver.isAlive()) {
                                    viewTreeObserver.removeOnGlobalLayoutListener(fVar);
                                }
                            }
                        }
                    } catch (Throwable th2) {
                        dh1.a.a(fVar, th2);
                    }
                }
            } catch (Throwable th3) {
                dh1.a.a(f.class, th3);
            }
        }
    }

    public f(Activity activity) {
        this.a = new WeakReference<>(activity);
    }

    public final void a() {
        if (dh1.a.b(this)) {
            return;
        }
        try {
            Runnable hVar = new com.alibaba.aliexpresshd.home.ui.h(this, 3);
            if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
                hVar.run();
            } else {
                this.b.post(hVar);
            }
        } catch (Throwable th) {
            dh1.a.a(this, th);
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        if (dh1.a.b(this)) {
            return;
        }
        try {
            a();
        } catch (Throwable th) {
            dh1.a.a(this, th);
        }
    }
}
