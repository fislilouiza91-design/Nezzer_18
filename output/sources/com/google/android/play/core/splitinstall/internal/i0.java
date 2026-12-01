package com.google.android.play.core.splitinstall.internal;

import java.io.File;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f46273a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f46274b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f46275c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static boolean f46276d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static boolean f46277e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static boolean f46278f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static boolean f46279g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static boolean f46280h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static boolean f46281i = false;

    public static String a(Map map) {
        if (map == null) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer();
        boolean z12 = true;
        for (String str : map.keySet()) {
            String str2 = (String) map.get(str);
            if (str2 != null && str != null) {
                if (z12) {
                    if ("--invalid--".equals(str2)) {
                        stringBuffer.append(str);
                    } else {
                        stringBuffer.append(str + "=" + str2);
                    }
                    z12 = false;
                } else if ("--invalid--".equals(str2)) {
                    stringBuffer.append(",");
                    stringBuffer.append(str);
                } else {
                    stringBuffer.append(",");
                    stringBuffer.append(str + "=" + str2);
                }
            }
        }
        return stringBuffer.toString();
    }

    public static String b(Object obj) {
        if (obj == null) {
            return "";
        }
        if (obj instanceof String) {
            return ((String) obj).toString();
        }
        if (obj instanceof Integer) {
            return "" + ((Integer) obj).intValue();
        }
        if (obj instanceof Long) {
            return "" + ((Long) obj).longValue();
        }
        if (obj instanceof Double) {
            return "" + ((Double) obj).doubleValue();
        }
        if (obj instanceof Float) {
            return "" + ((Float) obj).floatValue();
        }
        if (obj instanceof Short) {
            return "" + ((int) ((Short) obj).shortValue());
        }
        if (obj instanceof Byte) {
            return "" + ((int) ((Byte) obj).byteValue());
        }
        if (obj instanceof Boolean) {
            return ((Boolean) obj).toString();
        }
        return obj instanceof Character ? ((Character) obj).toString() : obj.toString();
    }

    public static String c(String str, String str2) {
        return d(str) ? str2 : str;
    }

    public static boolean d(CharSequence charSequence) {
        int length;
        if (charSequence != null && (length = charSequence.length()) != 0) {
            for (int i12 = 0; i12 < length; i12++) {
                if (!Character.isWhitespace(charSequence.charAt(i12))) {
                    return false;
                }
            }
        }
        return true;
    }

    public static g0 e(Class cls, Object obj, String str) {
        return new g0(obj, h(obj, str), Array.newInstance((Class<?>) cls, 0).getClass());
    }

    public static Object f(Object obj, Object obj2, Class cls, String str, Class cls2) {
        try {
            return cls.cast(i(obj.getClass(), str, cls2).invoke(obj, obj2));
        } catch (Exception e12) {
            throw new zzbl("Failed to invoke method " + str + " on an object of type " + obj.getClass(), e12);
        }
    }

    public static Object g(Object obj, String str, Class cls, List list, File file, Class cls2, List list2) {
        try {
            return Object[].class.cast(i(obj.getClass(), str, cls, File.class, cls2).invoke(obj, list, file, list2));
        } catch (Exception e12) {
            throw new zzbl("Failed to invoke method " + str + " on an object of type " + obj.getClass(), e12);
        }
    }

    public static Field h(Object obj, String str) {
        for (Class<?> superclass = obj.getClass(); superclass != null; superclass = superclass.getSuperclass()) {
            try {
                Field declaredField = superclass.getDeclaredField(str);
                if (!declaredField.isAccessible()) {
                    declaredField.setAccessible(true);
                }
                return declaredField;
            } catch (NoSuchFieldException unused) {
            }
        }
        throw new zzbl(com.facebook.m.c("Failed to find a field named ", str, " on an object of instance ", obj.getClass().getName()));
    }

    public static Method i(Class cls, String str, Class... clsArr) {
        for (Class superclass = cls; superclass != null; superclass = superclass.getSuperclass()) {
            try {
                Method declaredMethod = superclass.getDeclaredMethod(str, clsArr);
                if (!declaredMethod.isAccessible()) {
                    declaredMethod.setAccessible(true);
                }
                return declaredMethod;
            } catch (NoSuchMethodException unused) {
            }
        }
        throw new zzbl(String.format("Could not find a method named %s with parameters %s in type %s", str, Arrays.asList(clsArr), cls));
    }
}
