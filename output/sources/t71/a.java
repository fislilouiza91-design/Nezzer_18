package t71;

import android.app.ActivityManager;
import android.app.ActivityManagerProxy;
import android.app.Instrumentation;
import android.app.InstrumentationProxy;
import android.os.Build;
import com.aliexpress.turtle.base.pojo.LperfStatStrategy;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static LperfStatStrategy f69017a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f69018b = false;

    public static Method a(Class cls, Class[] clsArr) throws Exception {
        try {
            try {
                return cls.getDeclaredMethod("basicInit", clsArr);
            } catch (NoSuchMethodException unused) {
                if (cls.getSuperclass() == null) {
                    return null;
                }
                return a(cls.getSuperclass(), clsArr);
            }
        } catch (NoSuchMethodException unused2) {
            return cls.getMethod("basicInit", clsArr);
        }
    }

    public static void b() {
        Object obj;
        try {
            Class<?> cls = Class.forName("android.app.ActivityManagerNative");
            if (Build.VERSION.SDK_INT >= 26) {
                Field declaredField = ActivityManager.class.getDeclaredField("IActivityManagerSingleton");
                declaredField.setAccessible(true);
                obj = declaredField.get(null);
            } else {
                Field declaredField2 = cls.getDeclaredField("gDefault");
                declaredField2.setAccessible(true);
                obj = declaredField2.get(null);
            }
            Class<?> cls2 = Class.forName("android.util.Singleton");
            try {
                Method declaredMethod = cls2.getDeclaredMethod("get", new Class[0]);
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(obj, new Object[0]);
            } catch (Exception unused) {
            }
            Field declaredField3 = cls2.getDeclaredField("mInstance");
            declaredField3.setAccessible(true);
            Object obj2 = declaredField3.get(obj);
            if (obj2 != null) {
                Object objNewProxyInstance = Proxy.newProxyInstance(a.class.getClassLoader(), new Class[]{Class.forName("android.app.IActivityManager")}, new ActivityManagerProxy(obj2));
                if (obj2 == objNewProxyInstance) {
                    return;
                }
                declaredField3.setAccessible(true);
                declaredField3.set(obj, objNewProxyInstance);
            }
        } catch (Throwable unused2) {
        }
    }

    public static void c() {
        try {
            Class<?> cls = Class.forName("android.app.ActivityThread");
            Method declaredMethod = cls.getDeclaredMethod("currentActivityThread", new Class[0]);
            declaredMethod.setAccessible(true);
            Object objInvoke = declaredMethod.invoke(cls, new Object[0]);
            Field declaredField = cls.getDeclaredField("mInstrumentation");
            declaredField.setAccessible(true);
            Instrumentation instrumentation = (Instrumentation) declaredField.get(objInvoke);
            if (instrumentation == null || objInvoke == null) {
                return;
            }
            InstrumentationProxy instrumentationProxy = new InstrumentationProxy(instrumentation);
            int i12 = Build.VERSION.SDK_INT;
            if (i12 >= 28) {
                if (i12 < 28 || i12 > 30) {
                    throw new RuntimeException("api level " + i12 + " not support, need to check the new version code and support it");
                }
                try {
                    Method methodA = a(InstrumentationProxy.class, new Class[]{cls});
                    methodA.setAccessible(true);
                    methodA.invoke(instrumentationProxy, objInvoke);
                } catch (Throwable th2) {
                    th2.printStackTrace();
                    throw new RuntimeException("api level " + Build.VERSION.SDK_INT + " not support, Instrumentation.basicInit(ActivityThread) invoke failed");
                }
            }
            declaredField.set(objInvoke, instrumentationProxy);
            f69018b = true;
        } catch (Throwable th3) {
            th3.printStackTrace();
        }
    }

    public static boolean d() {
        LperfStatStrategy lperfStatStrategy = f69017a;
        return lperfStatStrategy != null && lperfStatStrategy.isEnabled() && f69017a.isSdkVersionEnabled(Build.VERSION.SDK_INT) && f69018b;
    }
}
