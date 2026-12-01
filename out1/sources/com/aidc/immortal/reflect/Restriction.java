package com.aidc.immortal.reflect;

import android.os.Build;
import androidx.annotation.Keep;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Keep
public class Restriction {
    @Keep
    public static Field getDeclaredField(Class<?> cls, String str) throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, InvocationTargetException {
        return Build.VERSION.SDK_INT >= 29 ? cls.getDeclaredField(str) : (Field) Class.class.getMethod("getDeclaredField", String.class).invoke(cls, str);
    }

    @Keep
    public static Method getDeclaredMethod(Class<?> cls, String str, Class<?>... clsArr) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        return Build.VERSION.SDK_INT >= 29 ? cls.getDeclaredMethod(str, clsArr) : (Method) Class.class.getMethod("getDeclaredMethod", String.class, Class[].class).invoke(cls, str, clsArr);
    }

    @Keep
    public static Method getMethod(Class<?> cls, String str, Class<?>... clsArr) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        return Build.VERSION.SDK_INT >= 29 ? cls.getMethod(str, clsArr) : (Method) Class.class.getMethod("getMethod", String.class, Class[].class).invoke(cls, str, clsArr);
    }
}
