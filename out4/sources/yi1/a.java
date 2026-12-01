package yi1;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import androidx.annotation.NonNull;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a {
    public static Boolean a;
    public static Context b;
    public static C0145a c;

    /* JADX INFO: renamed from: yi1.a$a, reason: collision with other inner class name */
    public static class C0145a {
        public static Method b;
        public final PackageManager a;

        public C0145a(PackageManager packageManager) {
            this.a = packageManager;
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
        if (a != null && applicationContext.equals(b)) {
            return a.booleanValue();
        }
        Boolean bool = null;
        a = null;
        int i = Build.VERSION.SDK_INT;
        if (i >= 26) {
            if (c == null || !applicationContext.equals(b)) {
                c = new C0145a(applicationContext.getPackageManager());
            }
            C0145a c0145a = c;
            c0145a.getClass();
            if (i >= 26) {
                if (C0145a.b == null) {
                    try {
                        C0145a.b = PackageManager.class.getDeclaredMethod("isInstantApp", new Class[0]);
                    } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
                    }
                }
                bool = (Boolean) C0145a.b.invoke(c0145a.a, new Object[0]);
            }
        }
        b = applicationContext;
        if (bool != null) {
            a = bool;
        } else {
            try {
                applicationContext.getClassLoader().loadClass("com.google.android.instantapps.supervisor.InstantAppsRuntime");
                a = Boolean.TRUE;
            } catch (ClassNotFoundException unused2) {
                a = Boolean.FALSE;
            }
        }
        return a.booleanValue();
    }
}
