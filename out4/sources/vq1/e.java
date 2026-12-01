package vq1;

import android.content.Context;
import java.lang.reflect.Constructor;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class e {
    public static volatile b a = null;
    public static boolean b = true;
    public static volatile Context c;

    public static b a() {
        if (!b) {
            return null;
        }
        if (a != null) {
            return a;
        }
        synchronized (e.class) {
            if (a != null) {
                return a;
            }
            try {
                Constructor<?> declaredConstructor = Class.forName("com.network.diagnosis.NetworkDiagnosisCenter").getDeclaredConstructor(new Class[0]);
                declaredConstructor.setAccessible(true);
                a = (b) declaredConstructor.newInstance(new Object[0]);
                b bVar = a;
                b();
                bVar.initialize();
            } catch (Throwable unused) {
                b = false;
            }
            return a;
        }
    }

    public static Context b() {
        if (c != null) {
            return c;
        }
        synchronized (e.class) {
            if (c != null) {
                return c;
            }
            try {
                Class<?> cls = Class.forName("android.app.ActivityThread");
                Object objInvoke = cls.getMethod("currentActivityThread", new Class[0]).invoke(cls, new Object[0]);
                c = (Context) objInvoke.getClass().getMethod("getApplication", new Class[0]).invoke(objInvoke, new Object[0]);
            } catch (Exception e) {
                e.printStackTrace();
            }
            return c;
        }
    }
}
