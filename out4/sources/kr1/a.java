package kr1;

import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a {
    public static final HashMap a = new HashMap();
    public static final HashMap b = new HashMap();

    public static final <T> T a(Class<T> cls) {
        String name = cls.getName();
        T t = (T) a.get(name);
        if (t != null) {
            return t;
        }
        Class cls2 = (Class) b.get(name);
        if (cls2 == null) {
            return null;
        }
        try {
            return cls2.getConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            return null;
        }
    }

    public static void b(Class... clsArr) {
        for (Class cls : clsArr) {
            Class<?>[] interfaces = cls.getInterfaces();
            HashMap map = b;
            if (interfaces == null || interfaces.length <= 0) {
                map.put(cls.getSuperclass().getName(), cls);
            } else {
                for (Class<?> cls2 : interfaces) {
                    map.put(cls2.getName(), cls);
                }
            }
        }
    }

    public static void c(Object obj) {
        Class<?> cls = obj.getClass();
        Class<?>[] interfaces = cls.getInterfaces();
        HashMap map = a;
        HashMap map2 = b;
        if (interfaces == null || interfaces.length <= 0) {
            map2.put(cls.getSuperclass().getName(), cls);
            map.put(cls.getSuperclass().getName(), obj);
            return;
        }
        for (Class<?> cls2 : interfaces) {
            map2.put(cls2.getName(), cls);
            map.put(cls2.getName(), obj);
        }
    }
}
