package mtopsdk.mtop.util;

import android.os.Build;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;
import mtopsdk.common.util.TBSdkLog;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Method f62267a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Method f62268b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Method f62269c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Method f62270d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Method f62271e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final boolean f62272f;

    static {
        String str = Build.MODEL;
        if (str == null || !str.startsWith("SM-")) {
            return;
        }
        int i12 = Build.VERSION.SDK_INT;
        if (i12 == 21 || i12 == 22) {
            f62272f = true;
            try {
                Method declaredMethod = Field.class.getDeclaredMethod("getDexFieldIndex", new Class[0]);
                f62267a = declaredMethod;
                declaredMethod.setAccessible(true);
                Method declaredMethod2 = Field.class.getDeclaredMethod("getDeclaringClass", new Class[0]);
                f62268b = declaredMethod2;
                declaredMethod2.setAccessible(true);
                Class cls = (Class) declaredMethod2.invoke(b.class.getDeclaredFields()[0], new Object[0]);
                Method declaredMethod3 = Class.class.getDeclaredMethod("getDex", new Class[0]);
                f62269c = declaredMethod3;
                declaredMethod3.setAccessible(true);
                Class<?> cls2 = declaredMethod3.invoke(cls, new Object[0]).getClass();
                Method declaredMethod4 = cls2.getDeclaredMethod("nameIndexFromFieldIndex", Integer.TYPE);
                f62270d = declaredMethod4;
                declaredMethod4.setAccessible(true);
                Method declaredMethod5 = cls2.getDeclaredMethod("strings", new Class[0]);
                f62271e = declaredMethod5;
                declaredMethod5.setAccessible(true);
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }
    }

    public static String a(Field field) {
        Method method;
        Method method2;
        Method method3;
        Method method4;
        String str = null;
        if (field == null) {
            return null;
        }
        if (!f62272f) {
            return field.getName();
        }
        Method method5 = f62267a;
        if (method5 == null || (method = f62268b) == null || (method2 = f62269c) == null || (method3 = f62270d) == null || (method4 = f62271e) == null) {
            return field.getName();
        }
        try {
            Integer num = (Integer) method5.invoke(field, new Object[0]);
            if (num.intValue() < 0) {
                return field.getName();
            }
            Object objInvoke = method2.invoke((Class) method.invoke(field, new Object[0]), new Object[0]);
            Integer num2 = (Integer) method3.invoke(objInvoke, num);
            if (num2.intValue() < 0) {
                return field.getName();
            }
            str = (String) ((List) method4.invoke(objInvoke, new Object[0])).get(num2.intValue());
            return (str == null || str.length() == 0) ? field.getName() : str;
        } catch (Throwable th2) {
            th2.printStackTrace();
            TBSdkLog.d("", null, "Laz_getFieldName : " + field.getName() + " exp:" + th2.getCause());
        }
    }
}
