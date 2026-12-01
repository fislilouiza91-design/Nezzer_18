package mtopsdk.mtop.util;

import android.os.Build;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;
import mtopsdk.common.util.TBSdkLog;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b {
    public static final Method a;
    public static final Method b;
    public static final Method c;
    public static final Method d;
    public static final Method e;
    public static final boolean f;

    static {
        String str = Build.MODEL;
        if (str == null || !str.startsWith("SM-")) {
            return;
        }
        int i = Build.VERSION.SDK_INT;
        if (i == 21 || i == 22) {
            f = true;
            try {
                Method declaredMethod = Field.class.getDeclaredMethod("getDexFieldIndex", new Class[0]);
                a = declaredMethod;
                declaredMethod.setAccessible(true);
                Method declaredMethod2 = Field.class.getDeclaredMethod("getDeclaringClass", new Class[0]);
                b = declaredMethod2;
                declaredMethod2.setAccessible(true);
                Class cls = (Class) declaredMethod2.invoke(b.class.getDeclaredFields()[0], new Object[0]);
                Method declaredMethod3 = Class.class.getDeclaredMethod("getDex", new Class[0]);
                c = declaredMethod3;
                declaredMethod3.setAccessible(true);
                Class<?> cls2 = declaredMethod3.invoke(cls, new Object[0]).getClass();
                Method declaredMethod4 = cls2.getDeclaredMethod("nameIndexFromFieldIndex", Integer.TYPE);
                d = declaredMethod4;
                declaredMethod4.setAccessible(true);
                Method declaredMethod5 = cls2.getDeclaredMethod("strings", new Class[0]);
                e = declaredMethod5;
                declaredMethod5.setAccessible(true);
            } catch (Throwable th) {
                th.printStackTrace();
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
        if (!f) {
            return field.getName();
        }
        Method method5 = a;
        if (method5 == null || (method = b) == null || (method2 = c) == null || (method3 = d) == null || (method4 = e) == null) {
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
        } catch (Throwable th) {
            th.printStackTrace();
            TBSdkLog.d("", null, "Laz_getFieldName : " + field.getName() + " exp:" + th.getCause());
        }
    }
}
