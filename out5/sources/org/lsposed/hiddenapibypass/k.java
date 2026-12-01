package org.lsposed.hiddenapibypass;

import ah.q;
import ah.u;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import dalvik.system.VMRuntime;
import java.lang.invoke.MethodHandle;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashSet;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@RequiresApi(28)
public final class k {
    public static final Unsafe a;
    public static final long b;
    public static final long c;
    public static final long d;
    public static final long e;
    public static final HashSet f = new HashSet();

    static {
        try {
            Unsafe unsafe = (Unsafe) Unsafe.class.getDeclaredMethod("getUnsafe", new Class[0]).invoke(null, new Object[0]);
            a = unsafe;
            b = unsafe.objectFieldOffset(e.class.getDeclaredField("artMethod"));
            unsafe.objectFieldOffset(e.class.getDeclaredField("declaringClass"));
            long jObjectFieldOffset = unsafe.objectFieldOffset(h.class.getDeclaredField("artFieldOrMethod"));
            unsafe.objectFieldOffset(i.class.getDeclaredField("info"));
            long jObjectFieldOffset2 = unsafe.objectFieldOffset(d.class.getDeclaredField("methods"));
            c = jObjectFieldOffset2;
            long jObjectFieldOffset3 = unsafe.objectFieldOffset(d.class.getDeclaredField("iFields"));
            unsafe.objectFieldOffset(d.class.getDeclaredField("sFields"));
            unsafe.objectFieldOffset(f.class.getDeclaredField("member"));
            Method declaredMethod = j.class.getDeclaredMethod("a", new Class[0]);
            Method declaredMethod2 = j.class.getDeclaredMethod("b", new Class[0]);
            declaredMethod.setAccessible(true);
            declaredMethod2.setAccessible(true);
            MethodHandle methodHandleB = com.aliexpress.android.aeflash.health.tools.c.b(q.c(), declaredMethod);
            MethodHandle methodHandleB2 = com.aliexpress.android.aeflash.health.tools.c.b(q.c(), declaredMethod2);
            long j = unsafe.getLong(methodHandleB, jObjectFieldOffset);
            long j2 = unsafe.getLong(methodHandleB2, jObjectFieldOffset);
            long j3 = unsafe.getLong(j.class, jObjectFieldOffset2);
            long j4 = j2 - j;
            d = j4;
            e = (j - j3) - j4;
            Field declaredField = j.class.getDeclaredField("i");
            Field declaredField2 = j.class.getDeclaredField("j");
            declaredField.setAccessible(true);
            declaredField2.setAccessible(true);
            MethodHandle methodHandleA = u.a(q.c(), declaredField);
            MethodHandle methodHandleA2 = u.a(q.c(), declaredField2);
            unsafe.getLong(methodHandleA, jObjectFieldOffset);
            unsafe.getLong(methodHandleA2, jObjectFieldOffset);
            unsafe.getLong(j.class, jObjectFieldOffset3);
        } catch (ReflectiveOperationException e2) {
            throw new ExceptionInInitializerError(e2);
        }
    }

    public static Object a(@NonNull Class cls, @Nullable Object obj, @NonNull String str, Object... objArr) throws NoSuchMethodException {
        if (obj != null && !cls.isInstance(obj)) {
            throw new IllegalArgumentException("this object is not an instance of the given class");
        }
        Method declaredMethod = g.class.getDeclaredMethod("invoke", Object[].class);
        declaredMethod.setAccessible(true);
        Unsafe unsafe = a;
        long j = unsafe.getLong(cls, c);
        if (j == 0) {
            throw new NoSuchMethodException("Cannot find matching method");
        }
        int i = unsafe.getInt(j);
        for (int i2 = 0; i2 < i; i2++) {
            a.putLong(declaredMethod, b, e + (((long) i2) * d) + j);
            if (str.equals(declaredMethod.getName())) {
                Class<?>[] parameterTypes = declaredMethod.getParameterTypes();
                if (parameterTypes.length == objArr.length) {
                    for (int i3 = 0; i3 < parameterTypes.length; i3++) {
                        if (parameterTypes[i3].isPrimitive()) {
                            Class<?> cls2 = parameterTypes[i3];
                            if ((cls2 != Integer.TYPE || (objArr[i3] instanceof Integer)) && ((cls2 != Byte.TYPE || (objArr[i3] instanceof Byte)) && ((cls2 != Character.TYPE || (objArr[i3] instanceof Character)) && ((cls2 != Boolean.TYPE || (objArr[i3] instanceof Boolean)) && ((cls2 != Double.TYPE || (objArr[i3] instanceof Double)) && ((cls2 != Float.TYPE || (objArr[i3] instanceof Float)) && ((cls2 != Long.TYPE || (objArr[i3] instanceof Long)) && (cls2 != Short.TYPE || (objArr[i3] instanceof Short))))))))) {
                            }
                        } else {
                            Object obj2 = objArr[i3];
                            if (obj2 == null || parameterTypes[i3].isInstance(obj2)) {
                            }
                        }
                    }
                    return declaredMethod.invoke(obj, objArr);
                }
                continue;
            }
        }
        throw new NoSuchMethodException("Cannot find matching method");
    }

    public static boolean b(@NonNull String... strArr) {
        try {
            a(VMRuntime.class, a(VMRuntime.class, null, "getRuntime", new Object[0]), "setHiddenApiExemptions", strArr);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }
}
