package xs1;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile HandlerThread f73356a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile HandlerThread f73357b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile HandlerThread f73358c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static Handler f73359d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static Handler f73360e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static Handler f73361f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static Handler f73362g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final HashMap<Object, Object[]> f73363h = new HashMap<>();

    public static Handler a(int i12) {
        if (i12 == 0) {
            if (f73356a == null) {
                b();
            }
            return f73359d;
        }
        if (i12 == 1) {
            if (f73357b == null) {
                g();
            }
            return f73360e;
        }
        if (i12 == 2) {
            if (f73361f == null) {
                f73361f = new Handler(Looper.getMainLooper());
            }
            return f73361f;
        }
        if (i12 != 3) {
            throw new RuntimeException(androidx.appcompat.view.menu.c.a(i12, "unknown thread type: "));
        }
        if (f73362g == null) {
            synchronized (e.class) {
                if (f73358c == null) {
                    HandlerThread handlerThread = new HandlerThread("CrashSDKAnrHandler", 0);
                    f73358c = handlerThread;
                    handlerThread.start();
                    f73362g = new Handler(f73358c.getLooper());
                }
            }
        }
        return f73362g;
    }

    public static synchronized void b() {
        if (f73356a == null) {
            HandlerThread handlerThread = new HandlerThread("CrashSDKBkgdHandler", 10);
            f73356a = handlerThread;
            handlerThread.start();
            f73359d = new Handler(f73356a.getLooper());
        }
    }

    public static void c(int i12, d dVar) {
        f(i12, dVar, 0L);
    }

    public static void d(int i12, Object[] objArr) {
        if (i12 != 10) {
            return;
        }
        Runnable runnable = (Runnable) objArr[0];
        HashMap<Object, Object[]> map = f73363h;
        synchronized (map) {
            try {
                if (map.get(runnable) != null) {
                    map.remove(runnable);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        runnable.run();
    }

    public static void e(d dVar) {
        Object[] objArr;
        Handler handler;
        if (dVar == null) {
            return;
        }
        HashMap<Object, Object[]> map = f73363h;
        synchronized (map) {
            objArr = map.get(dVar);
        }
        if (objArr == null) {
            return;
        }
        int iIntValue = ((Integer) objArr[1]).intValue();
        if (iIntValue == 0) {
            handler = f73359d;
        } else if (iIntValue != 1) {
            handler = iIntValue != 2 ? null : f73361f;
        } else {
            handler = f73360e;
        }
        if (handler != null) {
            handler.removeCallbacks((Runnable) objArr[0]);
        }
        synchronized (map) {
            try {
                if (map.get(dVar) != null) {
                    map.remove(dVar);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static boolean f(int i12, d dVar, long j12) {
        Handler handlerA;
        if (dVar == null || (handlerA = a(i12)) == null) {
            return false;
        }
        d dVar2 = new d(10, new Object[]{dVar});
        HashMap<Object, Object[]> map = f73363h;
        synchronized (map) {
            map.put(dVar, new Object[]{dVar2, Integer.valueOf(i12)});
        }
        return handlerA.postDelayed(dVar2, j12);
    }

    public static synchronized void g() {
        if (f73357b == null) {
            HandlerThread handlerThread = new HandlerThread("CrashSDKNormalHandler", 0);
            f73357b = handlerThread;
            handlerThread.start();
            f73360e = new Handler(f73357b.getLooper());
        }
    }

    public static boolean h(d dVar) {
        Object[] objArr;
        if (dVar == null) {
            return false;
        }
        HashMap<Object, Object[]> map = f73363h;
        synchronized (map) {
            objArr = map.get(dVar);
        }
        return objArr != null;
    }
}
