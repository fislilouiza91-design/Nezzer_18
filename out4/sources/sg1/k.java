package sg1;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class k {
    public static final /* synthetic */ int a = 0;

    static {
        new k();
    }

    @JvmStatic
    @Nullable
    public static final Class<?> a(@NotNull String str) {
        if (!dh1.a.b(k.class)) {
            try {
                return Class.forName(str);
            } catch (ClassNotFoundException unused) {
            } catch (Throwable th) {
                dh1.a.a(k.class, th);
            }
        }
        return null;
    }

    @JvmStatic
    @Nullable
    public static final Method b(@NotNull Class<?> cls, @NotNull String str, @NotNull Class<?>... clsArr) {
        if (!dh1.a.b(k.class)) {
            try {
                kotlin.jvm.internal.i.f(clsArr, "args");
                try {
                    return cls.getDeclaredMethod(str, (Class[]) Arrays.copyOf(clsArr, clsArr.length));
                } catch (NoSuchMethodException unused) {
                }
            } catch (Throwable th) {
                dh1.a.a(k.class, th);
                return null;
            }
        }
        return null;
    }

    @JvmStatic
    @Nullable
    public static final Method c(@NotNull Class<?> cls, @NotNull String str, @NotNull Class<?>... clsArr) {
        if (!dh1.a.b(k.class)) {
            try {
                kotlin.jvm.internal.i.f(cls, "clazz");
                try {
                    return cls.getMethod(str, (Class[]) Arrays.copyOf(clsArr, clsArr.length));
                } catch (NoSuchMethodException unused) {
                }
            } catch (Throwable th) {
                dh1.a.a(k.class, th);
                return null;
            }
        }
        return null;
    }

    @JvmStatic
    @Nullable
    public static final Object d(@NotNull Class cls, @Nullable Object obj, @NotNull Method method, @NotNull Object... objArr) {
        if (dh1.a.b(k.class)) {
            return null;
        }
        try {
            kotlin.jvm.internal.i.f(cls, "clazz");
            kotlin.jvm.internal.i.f(method, "method");
            kotlin.jvm.internal.i.f(objArr, "args");
            if (obj != null) {
                obj = cls.cast(obj);
            }
            try {
                return method.invoke(obj, Arrays.copyOf(objArr, objArr.length));
            } catch (IllegalAccessException | InvocationTargetException unused) {
                return null;
            }
        } catch (Throwable th) {
            dh1.a.a(k.class, th);
            return null;
        }
    }
}
