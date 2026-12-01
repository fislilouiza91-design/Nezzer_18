package com.alibaba.surgeon.a;

import android.taobao.windvane.extra.uc.v;
import android.text.TextUtils;
import com.braintreepayments.api.g0;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AAPI {
    private static Field findField(Class cls, String str, Class cls2) {
        if (cls == null) {
            return null;
        }
        while (cls != null) {
            for (Field field : cls.getDeclaredFields()) {
                if (field.getName().equals(str) && field.getType().equals(cls2)) {
                    return field;
                }
            }
            cls = cls.getSuperclass();
        }
        return null;
    }

    private static Method findMethod(Class<?> cls, String str, Class[] clsArr, Class cls2) {
        if (cls == null) {
            return null;
        }
        while (cls != null) {
            for (Method method : cls.getDeclaredMethods()) {
                if (method.getName().equals(str) && method.getReturnType().equals(cls2) && Arrays.equals(method.getParameterTypes(), clsArr)) {
                    return method;
                }
            }
            cls = cls.getSuperclass();
        }
        return null;
    }

    public static Object getField(Object obj, Class cls, String str, Class cls2) {
        try {
            Field fieldFindField = findField(cls, str, cls2);
            if (fieldFindField == null) {
                throw new RuntimeException(new NoSuchElementException(str));
            }
            fieldFindField.setAccessible(true);
            return fieldFindField.get(obj);
        } catch (IllegalAccessException e12) {
            throw new RuntimeException(e12);
        }
    }

    public static Object getResourceId(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return null;
        }
        return Integer.valueOf(g0.f41132b.getResources().getIdentifier(str, str2, g0.f41132b.getPackageName()));
    }

    public static Object invokeProtectedMethod(Object obj, Object[] objArr, String str, Class[] clsArr, Class cls) throws Throwable {
        Method methodFindMethod = findMethod(obj.getClass(), str, clsArr, cls);
        if (methodFindMethod == null) {
            throw new RuntimeException(new NoSuchMethodException(str));
        }
        methodFindMethod.setAccessible(true);
        return methodFindMethod.invoke(obj, objArr);
    }

    public static Object invokeProtectedStaticMethod(Class cls, Object[] objArr, String str, Class[] clsArr, Class cls2) throws Throwable {
        Method methodFindMethod = findMethod(cls, str, clsArr, cls2);
        if (methodFindMethod != null) {
            methodFindMethod.setAccessible(true);
            return methodFindMethod.invoke(null, objArr);
        }
        StringBuilder sbB = v.b(str, " in class ");
        sbB.append(cls.getName());
        throw new NoSuchMethodException(sbB.toString());
    }

    public static <T> T newForClass(Object[] objArr, Class[] clsArr, Class<T> cls) throws Throwable {
        Constructor<T> declaredConstructor = cls.getDeclaredConstructor(clsArr);
        declaredConstructor.setAccessible(true);
        return cls.cast(declaredConstructor.newInstance(objArr));
    }

    public static void setField(Object obj, Object obj2, Class cls, String str, Class cls2) {
        try {
            Field fieldFindField = findField(cls, str, cls2);
            if (fieldFindField == null) {
                throw new RuntimeException(new NoSuchElementException(str));
            }
            fieldFindField.setAccessible(true);
            fieldFindField.set(obj, obj2);
        } catch (IllegalAccessException e12) {
            throw new RuntimeException(e12);
        }
    }
}
