package org.lsposed.hiddenapibypass;

import android.util.Property;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import dalvik.system.VMRuntime;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.HashSet;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@RequiresApi(28)
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Property<Class, Method[]> f65060a = Property.of(Class.class, Method[].class, "DeclaredMethods");

    public static Object a(@NonNull Class<?> cls, @Nullable Object obj, @NonNull String str, Object... objArr) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        for (Method method : Arrays.asList(f65060a.get(cls))) {
            if (method.getName().equals(str)) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                HashSet hashSet = a.f65059a;
                if (parameterTypes.length != objArr.length) {
                    continue;
                } else {
                    int i12 = 0;
                    while (true) {
                        if (i12 >= parameterTypes.length) {
                            method.setAccessible(true);
                            return method.invoke(obj, objArr);
                        }
                        if (!parameterTypes[i12].isPrimitive()) {
                            Object obj2 = objArr[i12];
                            if (obj2 != null && !parameterTypes[i12].isInstance(obj2)) {
                                break;
                            }
                            i12++;
                        } else {
                            Class<?> cls2 = parameterTypes[i12];
                            if ((cls2 == Integer.TYPE && !(objArr[i12] instanceof Integer)) || ((cls2 == Byte.TYPE && !(objArr[i12] instanceof Byte)) || ((cls2 == Character.TYPE && !(objArr[i12] instanceof Character)) || ((cls2 == Boolean.TYPE && !(objArr[i12] instanceof Boolean)) || ((cls2 == Double.TYPE && !(objArr[i12] instanceof Double)) || ((cls2 == Float.TYPE && !(objArr[i12] instanceof Float)) || ((cls2 == Long.TYPE && !(objArr[i12] instanceof Long)) || (cls2 == Short.TYPE && !(objArr[i12] instanceof Short))))))))) {
                                break;
                            }
                            i12++;
                        }
                    }
                }
            }
        }
        throw new NoSuchMethodException("Cannot find matching method");
    }

    public static boolean b(@NonNull String... strArr) {
        try {
            a(VMRuntime.class, a(VMRuntime.class, null, "getRuntime", new Object[0]), "setHiddenApiExemptions", strArr);
            return true;
        } catch (ReflectiveOperationException unused) {
            return false;
        }
    }
}
