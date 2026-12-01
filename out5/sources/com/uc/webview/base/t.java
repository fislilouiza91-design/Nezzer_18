package com.uc.webview.base;

import android.webkit.WebSettings;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class t {
    public static volatile ClassLoader a = t.class.getClassLoader();

    public static Method a(Class cls, String str, Class... clsArr) {
        Method declaredMethod;
        Method method = null;
        if (cls == null) {
            return null;
        }
        if (clsArr != null) {
            try {
                try {
                    declaredMethod = cls.getMethod(str, clsArr);
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            } catch (Throwable unused) {
                declaredMethod = cls.getDeclaredMethod(str, clsArr);
            }
            method = declaredMethod;
        } else {
            for (Method method2 : cls.getMethods()) {
                if (method2.getName().equals(str)) {
                    method = method2;
                    break;
                }
            }
            if (method == null) {
                for (Method method3 : cls.getDeclaredMethods()) {
                    if (method3.getName().equals(str)) {
                        method = method3;
                        break;
                    }
                }
            }
        }
        if (method != null) {
            method.setAccessible(true);
        }
        return method;
    }

    public static void a(WebSettings webSettings, String str, Class[] clsArr, Object[] objArr) {
        try {
            a((Object) webSettings, str, clsArr, objArr);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static Object a(Object obj, String str) {
        try {
            return a(obj, str, (Class[]) null, new Object[0]);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static Object a(Object obj, String str, Class[] clsArr, Object[] objArr) {
        if (obj == null) {
            return null;
        }
        return a(obj, obj.getClass(), str, clsArr, objArr);
    }

    public static Object a(Object obj, Class cls, String str, Class[] clsArr, Object[] objArr) throws NoSuchMethodException {
        Method method;
        try {
            method = cls.getDeclaredMethod(str, clsArr);
        } catch (Throwable unused) {
            method = cls.getMethod(str, clsArr);
        }
        return a(obj, method, objArr);
    }

    public static Object a(Object obj, Method method, Object[] objArr) throws Exception {
        method.setAccessible(true);
        try {
            return method.invoke(obj, objArr);
        } catch (InvocationTargetException e) {
            Throwable targetException = e.getTargetException();
            if (!(targetException instanceof Exception)) {
                if (targetException instanceof Error) {
                    throw ((Error) targetException);
                }
                throw new RuntimeException(targetException);
            }
            throw ((Exception) targetException);
        }
    }

    public static Object a(String str, String str2, Class[] clsArr, Object[] objArr) {
        return a(null, Class.forName(str, true, a), str2, clsArr, objArr);
    }
}
