package com.alibaba.aliexpress.featuremanager;

import com.taobao.analysis.v3.Constants;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f9806a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Class f9807b;

    public u(Object obj, Class cls) {
        this.f9806a = obj;
        this.f9807b = obj != null ? obj.getClass() : cls;
    }

    public static u d(Object obj) {
        obj.getClass();
        return new u(obj, obj.getClass());
    }

    public final Field a(String str) throws RuntimeException {
        Field field;
        Class cls = this.f9807b;
        Class superclass = cls;
        while (true) {
            try {
                Method declaredMethod = Class.class.getDeclaredMethod("getDeclaredField", String.class);
                declaredMethod.setAccessible(true);
                field = (Field) declaredMethod.invoke(superclass, str);
                break;
            } catch (Exception unused) {
                superclass = superclass.getSuperclass();
                if (superclass == Object.class) {
                    field = null;
                    break;
                }
            }
        }
        if (field != null) {
            return field;
        }
        throw new RuntimeException(new NoSuchFieldException(cls.getName() + Constants.Symbol.COLON + str));
    }

    public final u b(String str) throws RuntimeException {
        try {
            Field fieldA = a(str);
            fieldA.setAccessible(true);
            return new u(Modifier.isStatic(fieldA.getModifiers()) ? fieldA.get(null) : fieldA.get(this.f9806a), fieldA.getType());
        } catch (Exception e12) {
            throw new RuntimeException(e12);
        }
    }

    public final u c(String str, Object... objArr) throws RuntimeException {
        boolean z12;
        int length = objArr.length;
        ArrayList<Method> arrayList = new ArrayList();
        Class cls = this.f9807b;
        Class superclass = cls;
        do {
            for (Method method : superclass.getDeclaredMethods()) {
                if (method != null && method.getName().equals(str) && method.getParameterTypes().length == length) {
                    arrayList.add(method);
                }
            }
            superclass = superclass.getSuperclass();
        } while (superclass != Object.class);
        for (Method method2 : arrayList) {
            Class<?>[] parameterTypes = method2.getParameterTypes();
            if (parameterTypes.length == length) {
                int i12 = 0;
                while (true) {
                    if (i12 >= parameterTypes.length) {
                        z12 = true;
                        break;
                    }
                    Object obj = objArr[i12];
                    Class<?> cls2 = parameterTypes[i12];
                    if (!((obj == null || (obj.getClass() == Boolean.class && cls2 == Boolean.TYPE) || ((obj.getClass() == Byte.class && cls2 == Byte.TYPE) || ((obj.getClass() == Character.class && cls2 == Character.TYPE) || ((obj.getClass() == Short.class && cls2 == Short.TYPE) || ((obj.getClass() == Integer.class && cls2 == Integer.TYPE) || ((obj.getClass() == Float.class && cls2 == Float.TYPE) || ((obj.getClass() == Long.class && cls2 == Long.TYPE) || (obj.getClass() == Double.class && cls2 == Double.TYPE)))))))) ? true : cls2.isInstance(obj))) {
                        z12 = false;
                        break;
                    }
                    i12++;
                }
                if (z12) {
                    method2.setAccessible(true);
                    try {
                        Class<?> returnType = method2.getReturnType();
                        Object obj2 = Modifier.isStatic(method2.getModifiers()) ? null : this.f9806a;
                        if (method2.getReturnType() != Void.TYPE) {
                            return new u(method2.invoke(obj2, objArr), returnType);
                        }
                        method2.invoke(obj2, objArr);
                        return null;
                    } catch (Exception e12) {
                        throw new RuntimeException(e12);
                    }
                }
            }
        }
        throw new RuntimeException(new NoSuchMethodException(cls.getName() + Constants.Symbol.COLON + str));
    }
}
