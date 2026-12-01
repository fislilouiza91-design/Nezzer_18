package com.taobao.accs.utl;

import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class ReflectUtils {
    private static final String TAG = "ReflectUtils";
    private static Method sForNameMethod;
    private static Method sGetFieldMethod;

    static {
        try {
            sForNameMethod = Class.class.getDeclaredMethod("forName", String.class);
            sGetFieldMethod = Class.class.getDeclaredMethod("getDeclaredField", String.class);
        } catch (NoSuchMethodException unused) {
        }
    }

    public static Class<?> getHideClass(String str) throws IllegalAccessException, InvocationTargetException {
        Method method = sForNameMethod;
        if (method != null) {
            return (Class) method.invoke(null, str);
        }
        throw new NullPointerException("sForNameMethod is null");
    }

    public static Field getHideField(Class<?> cls, String str) throws IllegalAccessException, InvocationTargetException {
        Method method = sGetFieldMethod;
        if (method != null) {
            return (Field) method.invoke(cls, str);
        }
        throw new NullPointerException("sGetFieldMethod is null");
    }
}
