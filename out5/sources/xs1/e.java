package xs1;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class e {
    public static volatile HandlerThread a;
    public static volatile HandlerThread b;
    public static volatile HandlerThread c;
    public static Handler d;
    public static Handler e;
    public static Handler f;
    public static Handler g;
    public static final HashMap<Object, Object[]> h = new HashMap<>();

    public static Handler a(int i) {
        if (i == 0) {
            if (a == null) {
                b();
            }
            return d;
        }
        if (i == 1) {
            if (b == null) {
                g();
            }
            return e;
        }
        if (i == 2) {
            if (f == null) {
                f = new Handler(Looper.getMainLooper());
            }
            return f;
        }
        if (i != 3) {
            throw new RuntimeException(androidx.appcompat.view.menu.c.a(i, "unknown thread type: "));
        }
        if (g == null) {
            synchronized (e.class) {
                if (c == null) {
                    HandlerThread handlerThread = new HandlerThread("CrashSDKAnrHandler", 0);
                    c = handlerThread;
                    handlerThread.start();
                    g = new Handler(c.getLooper());
                }
            }
        }
        return g;
    }

    public static synchronized void b() {
        if (a == null) {
            HandlerThread handlerThread = new HandlerThread("CrashSDKBkgdHandler", 10);
            a = handlerThread;
            handlerThread.start();
            d = new Handler(a.getLooper());
        }
    }

    public static void c(int i, d dVar) {
        f(i, dVar, 0L);
    }

    public static void d(int i, Object[] objArr) {
        if (i != 10) {
            return;
        }
        Runnable runnable = (Runnable) objArr[0];
        HashMap<Object, Object[]> map = h;
        synchronized (map) {
            try {
                if (map.get(runnable) != null) {
                    map.remove(runnable);
                }
            } catch (Throwable th) {
                throw th;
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
        HashMap<Object, Object[]> map = h;
        synchronized (map) {
            objArr = map.get(dVar);
        }
        if (objArr == null) {
            return;
        }
        int iIntValue = ((Integer) objArr[1]).intValue();
        if (iIntValue == 0) {
            handler = d;
        } else if (iIntValue != 1) {
            handler = iIntValue != 2 ? null : f;
        } else {
            handler = e;
        }
        if (handler != null) {
            handler.removeCallbacks((Runnable) objArr[0]);
        }
        synchronized (map) {
            try {
                if (map.get(dVar) != null) {
                    map.remove(dVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static boolean f(int i, d dVar, long j) {
        Handler handlerA;
        if (dVar == null || (handlerA = a(i)) == null) {
            return false;
        }
        d dVar2 = new d(10, new Object[]{dVar});
        HashMap<Object, Object[]> map = h;
        synchronized (map) {
            map.put(dVar, new Object[]{dVar2, Integer.valueOf(i)});
        }
        return handlerA.postDelayed(dVar2, j);
    }

    public static synchronized void g() {
        if (b == null) {
            HandlerThread handlerThread = new HandlerThread("CrashSDKNormalHandler", 0);
            b = handlerThread;
            handlerThread.start();
            e = new Handler(b.getLooper());
        }
    }

    public static boolean h(d dVar) {
        Object[] objArr;
        if (dVar == null) {
            return false;
        }
        HashMap<Object, Object[]> map = h;
        synchronized (map) {
            objArr = map.get(dVar);
        }
        return objArr != null;
    }
}
