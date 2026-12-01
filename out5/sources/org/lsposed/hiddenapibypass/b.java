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
    public static final Property<Class, Method[]> a = Property.of(Class.class, Method[].class, "DeclaredMethods");

    public static Object a(@NonNull Class<?> cls, @Nullable Object obj, @NonNull String str, Object... objArr) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        for (Method method : Arrays.asList(a.get(cls))) {
            if (method.getName().equals(str)) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                HashSet hashSet = a.a;
                if (parameterTypes.length != objArr.length) {
                    continue;
                } else {
                    int i = 0;
                    while (true) {
                        if (i >= parameterTypes.length) {
                            method.setAccessible(true);
                            return method.invoke(obj, objArr);
                        }
                        if (!parameterTypes[i].isPrimitive()) {
                            Object obj2 = objArr[i];
                            if (obj2 != null && !parameterTypes[i].isInstance(obj2)) {
                                break;
                            }
                            i++;
                        } else {
                            Class<?> cls2 = parameterTypes[i];
                            if ((cls2 == Integer.TYPE && !(objArr[i] instanceof Integer)) || ((cls2 == Byte.TYPE && !(objArr[i] instanceof Byte)) || ((cls2 == Character.TYPE && !(objArr[i] instanceof Character)) || ((cls2 == Boolean.TYPE && !(objArr[i] instanceof Boolean)) || ((cls2 == Double.TYPE && !(objArr[i] instanceof Double)) || ((cls2 == Float.TYPE && !(objArr[i] instanceof Float)) || ((cls2 == Long.TYPE && !(objArr[i] instanceof Long)) || (cls2 == Short.TYPE && !(objArr[i] instanceof Short))))))))) {
                                break;
                            }
                            i++;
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
