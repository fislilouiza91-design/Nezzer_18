package com.taobao.android.tcrash.utils;

import com.taobao.analysis.v3.Constants;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class ObjectInvoker {
    private final Class mClass;
    private final Object mObject;

    private ObjectInvoker(Object obj, Class cls) {
        this.mObject = obj;
        this.mClass = obj != null ? obj.getClass() : cls;
    }

    public static ObjectInvoker create(Class cls, Object... objArr) {
        try {
            Constructor constructor = getConstructor(cls, objArr);
            constructor.setAccessible(true);
            return new ObjectInvoker(constructor.newInstance(objArr), cls);
        } catch (Exception e12) {
            throw new RuntimeException(e12);
        }
    }

    private Field field(String str) throws RuntimeException {
        Field field;
        Class superclass = this.mClass;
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
        throw new RuntimeException(new NoSuchFieldException(this.mClass.getName() + Constants.Symbol.COLON + str));
    }

    private static Constructor getConstructor(Class cls, Object... objArr) {
        int length = objArr != null ? objArr.length : 0;
        for (Constructor constructor : getConstructors(cls, length)) {
            Class<?>[] parameterTypes = constructor.getParameterTypes();
            if (parameterTypes.length == length) {
                for (int i12 = 0; i12 < parameterTypes.length; i12++) {
                    if (isClassObject(objArr[i12], parameterTypes[i12])) {
                    }
                }
                return constructor;
            }
        }
        throw new RuntimeException(new NoSuchMethodException("<init>"));
    }

    private static List<Constructor> getConstructors(Class cls, int i12) {
        ArrayList arrayList = new ArrayList();
        for (Constructor<?> constructor : cls.getDeclaredConstructors()) {
            if (constructor.getParameterTypes().length == i12) {
                arrayList.add(constructor);
            }
        }
        return arrayList;
    }

    private static boolean isClassObject(Object obj, Class cls) {
        if (obj == null) {
            return true;
        }
        if (obj.getClass() == Boolean.class && cls == Boolean.TYPE) {
            return true;
        }
        if (obj.getClass() == Byte.class && cls == Byte.TYPE) {
            return true;
        }
        if (obj.getClass() == Character.class && cls == Character.TYPE) {
            return true;
        }
        if (obj.getClass() == Short.class && cls == Short.TYPE) {
            return true;
        }
        if (obj.getClass() == Integer.class && cls == Integer.TYPE) {
            return true;
        }
        if (obj.getClass() == Float.class && cls == Float.TYPE) {
            return true;
        }
        if (obj.getClass() == Long.class && cls == Long.TYPE) {
            return true;
        }
        if (obj.getClass() == Double.class && cls == Double.TYPE) {
            return true;
        }
        return cls.isInstance(obj);
    }

    private Method method(String str, Object... objArr) {
        int length = objArr != null ? objArr.length : 0;
        for (Method method : methodsByName(str, length)) {
            Class<?>[] parameterTypes = method.getParameterTypes();
            if (parameterTypes.length == length) {
                for (int i12 = 0; i12 < parameterTypes.length; i12++) {
                    if (isClassObject(objArr[i12], parameterTypes[i12])) {
                    }
                }
                return method;
            }
        }
        throw new RuntimeException(new NoSuchMethodException(this.mClass.getName() + Constants.Symbol.COLON + str));
    }

    private List<Method> methodsByName(String str, int i12) {
        ArrayList arrayList = new ArrayList();
        Class superclass = this.mClass;
        do {
            for (Method method : superclass.getDeclaredMethods()) {
                if (method != null && method.getName().equals(str) && method.getParameterTypes().length == i12) {
                    arrayList.add(method);
                }
            }
            superclass = superclass.getSuperclass();
        } while (superclass != Object.class);
        return arrayList;
    }

    public static ObjectInvoker wrap(Object obj) {
        obj.getClass();
        return new ObjectInvoker(obj, obj.getClass());
    }

    public ObjectInvoker get(String str) throws RuntimeException {
        try {
            return get(field(str));
        } catch (Exception e12) {
            throw new RuntimeException(e12);
        }
    }

    public ObjectInvoker invoke(String str, Object... objArr) throws RuntimeException {
        Method method = method(str, objArr);
        method.setAccessible(true);
        try {
            Class<?> returnType = method.getReturnType();
            Object obj = Modifier.isStatic(method.getModifiers()) ? null : this.mObject;
            if (method.getReturnType() != Void.TYPE) {
                return new ObjectInvoker(method.invoke(obj, objArr), returnType);
            }
            method.invoke(obj, objArr);
            return null;
        } catch (Exception e12) {
            throw new RuntimeException(e12);
        }
    }

    public ObjectInvoker set(String str, Object obj) throws RuntimeException {
        return set(field(str), obj);
    }

    public <T> T toObject() {
        return (T) this.mObject;
    }

    private ObjectInvoker set(Field field, Object obj) throws RuntimeException {
        try {
            field.setAccessible(true);
            if (Modifier.isStatic(field.getModifiers())) {
                field.set(null, obj);
                return this;
            }
            field.set(this.mObject, obj);
            return this;
        } catch (Exception e12) {
            throw new RuntimeException(e12);
        }
    }

    private ObjectInvoker get(Field field) throws Exception {
        field.setAccessible(true);
        return new ObjectInvoker(field.get(Modifier.isStatic(field.getModifiers()) ? null : this.mObject), field.getType());
    }
}
