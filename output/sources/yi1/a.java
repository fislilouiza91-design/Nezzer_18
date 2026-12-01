package yi1;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import androidx.annotation.NonNull;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Boolean f74271a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Context f74272b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static C1089a f74273c;

    /* JADX INFO: renamed from: yi1.a$a, reason: collision with other inner class name */
    public static class C1089a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static Method f74274b;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final PackageManager f74275a;

        public C1089a(PackageManager packageManager) {
            this.f74275a = packageManager;
        }
    }

    public static boolean a(@NonNull Context context) {
        if (context == null) {
            throw new IllegalArgumentException("Context must be non-null");
        }
        Context applicationContext = context.getApplicationContext();
        if (applicationContext == null) {
            throw new IllegalStateException("Application context is null!");
        }
        if (f74271a != null && applicationContext.equals(f74272b)) {
            return f74271a.booleanValue();
        }
        Boolean bool = null;
        f74271a = null;
        int i12 = Build.VERSION.SDK_INT;
        if (i12 >= 26) {
            if (f74273c == null || !applicationContext.equals(f74272b)) {
                f74273c = new C1089a(applicationContext.getPackageManager());
            }
            C1089a c1089a = f74273c;
            c1089a.getClass();
            if (i12 >= 26) {
                if (C1089a.f74274b == null) {
                    try {
                        C1089a.f74274b = PackageManager.class.getDeclaredMethod("isInstantApp", new Class[0]);
                    } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
                    }
                }
                bool = (Boolean) C1089a.f74274b.invoke(c1089a.f74275a, new Object[0]);
            }
        }
        f74272b = applicationContext;
        if (bool != null) {
            f74271a = bool;
        } else {
            try {
                applicationContext.getClassLoader().loadClass("com.google.android.instantapps.supervisor.InstantAppsRuntime");
                f74271a = Boolean.TRUE;
            } catch (ClassNotFoundException unused2) {
                f74271a = Boolean.FALSE;
            }
        }
        return f74271a.booleanValue();
    }
}
