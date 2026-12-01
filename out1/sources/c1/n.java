package c1;

import android.taobao.windvane.util.log.ILog$LogLevelEnum;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashMap f4589a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static d1.a f4590b;

    static {
        d1.a aVar = new d1.a();
        if (e.a()) {
            h();
        } else {
            f4590b = aVar;
        }
        for (ILog$LogLevelEnum iLog$LogLevelEnum : ILog$LogLevelEnum.values()) {
            f4589a.put(iLog$LogLevelEnum.getLogLevelName(), Integer.valueOf(iLog$LogLevelEnum.getLogLevel()));
        }
        f4590b = new d1.a();
    }

    public static void a() {
        if (e()) {
            d1.a aVar = f4590b;
            ILog$LogLevelEnum.DEBUG.getLogLevel();
            aVar.getClass();
        }
    }

    public static void b(Object... objArr) {
        if (e()) {
            d1.a aVar = f4590b;
            ILog$LogLevelEnum.DEBUG.getLogLevel();
            aVar.getClass();
            if (f4590b != null) {
                d("onConsoleMessage: %s at %s: %s", objArr);
            }
        }
    }

    public static void c(String str, Object... objArr) {
        if (!g() || f4590b == null) {
            return;
        }
        d(str, objArr);
    }

    public static void d(String str, Object[] objArr) {
        if (objArr.length == 0) {
            return;
        }
        String.format(str, objArr);
    }

    public static boolean e() {
        return f4590b != null;
    }

    public static void f() {
        if (e()) {
            d1.a aVar = f4590b;
            ILog$LogLevelEnum.INFO.getLogLevel();
            aVar.getClass();
        }
    }

    public static boolean g() {
        if (!e()) {
            return false;
        }
        d1.a aVar = f4590b;
        ILog$LogLevelEnum.ERROR.getLogLevel();
        aVar.getClass();
        return true;
    }

    public static boolean h() {
        if (!e()) {
            return false;
        }
        d1.a aVar = f4590b;
        ILog$LogLevelEnum.WARNING.getLogLevel();
        aVar.getClass();
        return true;
    }

    public static void i() {
        if (e()) {
            d1.a aVar = f4590b;
            ILog$LogLevelEnum.VERBOSE.getLogLevel();
            aVar.getClass();
        }
    }

    public static void j(String str, Object... objArr) {
        if (!h() || f4590b == null) {
            return;
        }
        d(str, objArr);
    }
}
