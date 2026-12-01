package vq1;

import android.content.Context;
import java.lang.reflect.Constructor;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile b f71686a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f71687b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile Context f71688c;

    public static b a() {
        if (!f71687b) {
            return null;
        }
        if (f71686a != null) {
            return f71686a;
        }
        synchronized (e.class) {
            if (f71686a != null) {
                return f71686a;
            }
            try {
                Constructor<?> declaredConstructor = Class.forName("com.network.diagnosis.NetworkDiagnosisCenter").getDeclaredConstructor(new Class[0]);
                declaredConstructor.setAccessible(true);
                f71686a = (b) declaredConstructor.newInstance(new Object[0]);
                b bVar = f71686a;
                b();
                bVar.initialize();
            } catch (Throwable unused) {
                f71687b = false;
            }
            return f71686a;
        }
    }

    public static Context b() {
        if (f71688c != null) {
            return f71688c;
        }
        synchronized (e.class) {
            if (f71688c != null) {
                return f71688c;
            }
            try {
                Class<?> cls = Class.forName("android.app.ActivityThread");
                Object objInvoke = cls.getMethod("currentActivityThread", new Class[0]).invoke(cls, new Object[0]);
                f71688c = (Context) objInvoke.getClass().getMethod("getApplication", new Class[0]).invoke(objInvoke, new Object[0]);
            } catch (Exception e12) {
                e12.printStackTrace();
            }
            return f71688c;
        }
    }
}
