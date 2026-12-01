package pf1;

import androidx.p004lifecycle.r0;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Deprecated
public final class d {
    public static b a(String str) {
        try {
            Class<?> cls = Class.forName(str);
            try {
                Object objNewInstance = cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                if (objNewInstance instanceof b) {
                    return (b) objNewInstance;
                }
                throw new RuntimeException(com.alibaba.fastjson.serializer.a.c(objNewInstance, "Expected instanceof GlideModule, but found: "));
            } catch (IllegalAccessException e12) {
                b(cls, e12);
                throw null;
            } catch (InstantiationException e13) {
                b(cls, e13);
                throw null;
            } catch (NoSuchMethodException e14) {
                b(cls, e14);
                throw null;
            } catch (InvocationTargetException e15) {
                b(cls, e15);
                throw null;
            }
        } catch (ClassNotFoundException e16) {
            throw new IllegalArgumentException("Unable to find GlideModule implementation", e16);
        }
    }

    public static void b(Class cls, ReflectiveOperationException reflectiveOperationException) {
        throw new RuntimeException(r0.a(cls, "Unable to instantiate GlideModule implementation for "), reflectiveOperationException);
    }
}
