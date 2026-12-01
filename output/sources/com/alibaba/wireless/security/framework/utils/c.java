package com.alibaba.wireless.security.framework.utils;

import com.taobao.ju.track.impl.TrackImpl;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f15135a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f15136b = false;

    public static class a {
        private a() {
        }
    }

    private c(Object obj) {
        this.f15135a = obj;
    }

    public static c a(Object obj) {
        return new c(obj);
    }

    public Class<?> b() {
        return this.f15136b ? (Class) this.f15135a : this.f15135a.getClass();
    }

    public boolean equals(Object obj) {
        if (obj instanceof c) {
            return this.f15135a.equals(((c) obj).a());
        }
        return false;
    }

    public int hashCode() {
        return this.f15135a.hashCode();
    }

    public String toString() {
        return this.f15135a.toString();
    }

    private Method b(String str, Class<?>[] clsArr) throws NoSuchMethodException {
        Class<?> clsB = b();
        for (Method method : clsB.getMethods()) {
            if (a(method, str, clsArr)) {
                return method;
            }
        }
        do {
            for (Method method2 : clsB.getDeclaredMethods()) {
                if (a(method2, str, clsArr)) {
                    return method2;
                }
            }
            clsB = clsB.getSuperclass();
        } while (clsB != null);
        StringBuilder sbA = androidx.appcompat.view.a.a("No similar method ", str, " with params ");
        sbA.append(Arrays.toString(clsArr));
        sbA.append(" could be found on type ");
        sbA.append(b());
        sbA.append(TrackImpl.PARAM_INTERNAL_SPM_SPLIT);
        throw new NoSuchMethodException(sbA.toString());
    }

    public c a(String str, Object... objArr) throws d {
        Class<?>[] clsArrA = a(objArr);
        try {
            try {
                return a(a(str, clsArrA), this.f15135a, objArr);
            } catch (NoSuchMethodException e12) {
                throw new d(e12);
            }
        } catch (NoSuchMethodException unused) {
            return a(b(str, clsArrA), this.f15135a, objArr);
        }
    }

    private static c a(Method method, Object obj, Object... objArr) throws d {
        try {
            a(method);
            if (method.getReturnType() != Void.TYPE) {
                return a(method.invoke(obj, objArr));
            }
            method.invoke(obj, objArr);
            return a(obj);
        } catch (Exception e12) {
            throw new d(e12);
        }
    }

    public static Class<?> a(Class<?> cls) {
        if (cls == null) {
            return null;
        }
        if (!cls.isPrimitive()) {
            return cls;
        }
        if (Boolean.TYPE == cls) {
            return Boolean.class;
        }
        if (Integer.TYPE == cls) {
            return Integer.class;
        }
        if (Long.TYPE == cls) {
            return Long.class;
        }
        if (Short.TYPE == cls) {
            return Short.class;
        }
        if (Byte.TYPE == cls) {
            return Byte.class;
        }
        if (Double.TYPE == cls) {
            return Double.class;
        }
        if (Float.TYPE == cls) {
            return Float.class;
        }
        if (Character.TYPE == cls) {
            return Character.class;
        }
        return Void.TYPE == cls ? Void.class : cls;
    }

    public <T> T a() {
        return (T) this.f15135a;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0024  */
    /* JADX WARN: Code duplicated, block: B:14:0x002a  */
    public static <T extends AccessibleObject> T a(T t7) {
        if (t7 == null) {
            return null;
        }
        if (t7 instanceof Member) {
            Member member = (Member) t7;
            if (!Modifier.isPublic(member.getModifiers()) || !Modifier.isPublic(member.getDeclaringClass().getModifiers())) {
                if (!t7.isAccessible()) {
                    t7.setAccessible(true);
                }
            }
        } else if (!t7.isAccessible()) {
            t7.setAccessible(true);
        }
        return t7;
    }

    private Method a(String str, Class<?>[] clsArr) throws NoSuchMethodException {
        Class<?> clsB = b();
        try {
            return clsB.getMethod(str, clsArr);
        } catch (NoSuchMethodException unused) {
            do {
                try {
                    return clsB.getDeclaredMethod(str, clsArr);
                } catch (NoSuchMethodException unused2) {
                    clsB = clsB.getSuperclass();
                }
            } while (clsB != null);
            throw new NoSuchMethodException();
        }
    }

    private boolean a(Method method, String str, Class<?>[] clsArr) {
        return method.getName().equals(str) && a(method.getParameterTypes(), clsArr);
    }

    private boolean a(Class<?>[] clsArr, Class<?>[] clsArr2) {
        if (clsArr.length != clsArr2.length) {
            return false;
        }
        for (int i12 = 0; i12 < clsArr2.length; i12++) {
            if (clsArr2[i12] != a.class && !a(clsArr[i12]).isAssignableFrom(a(clsArr2[i12]))) {
                return false;
            }
        }
        return true;
    }

    private static Class<?>[] a(Object... objArr) {
        if (objArr == null) {
            return new Class[0];
        }
        Class<?>[] clsArr = new Class[objArr.length];
        for (int i12 = 0; i12 < objArr.length; i12++) {
            Object obj = objArr[i12];
            clsArr[i12] = obj == null ? a.class : obj.getClass();
        }
        return clsArr;
    }
}
