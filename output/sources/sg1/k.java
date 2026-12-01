package sg1;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f68153a = 0;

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
            } catch (Throwable th2) {
                dh1.a.a(k.class, th2);
            }
        }
        return null;
    }

    @JvmStatic
    @Nullable
    public static final Method b(@NotNull Class<?> cls, @NotNull String str, @NotNull Class<?>... args) {
        if (!dh1.a.b(k.class)) {
            try {
                kotlin.jvm.internal.i.f(args, "args");
                try {
                    return cls.getDeclaredMethod(str, (Class[]) Arrays.copyOf(args, args.length));
                } catch (NoSuchMethodException unused) {
                }
            } catch (Throwable th2) {
                dh1.a.a(k.class, th2);
                return null;
            }
        }
        return null;
    }

    @JvmStatic
    @Nullable
    public static final Method c(@NotNull Class<?> clazz, @NotNull String str, @NotNull Class<?>... clsArr) {
        if (!dh1.a.b(k.class)) {
            try {
                kotlin.jvm.internal.i.f(clazz, "clazz");
                try {
                    return clazz.getMethod(str, (Class[]) Arrays.copyOf(clsArr, clsArr.length));
                } catch (NoSuchMethodException unused) {
                }
            } catch (Throwable th2) {
                dh1.a.a(k.class, th2);
                return null;
            }
        }
        return null;
    }

    @JvmStatic
    @Nullable
    public static final Object d(@NotNull Class clazz, @Nullable Object obj, @NotNull Method method, @NotNull Object... args) {
        if (dh1.a.b(k.class)) {
            return null;
        }
        try {
            kotlin.jvm.internal.i.f(clazz, "clazz");
            kotlin.jvm.internal.i.f(method, "method");
            kotlin.jvm.internal.i.f(args, "args");
            if (obj != null) {
                obj = clazz.cast(obj);
            }
            try {
                return method.invoke(obj, Arrays.copyOf(args, args.length));
            } catch (IllegalAccessException | InvocationTargetException unused) {
                return null;
            }
        } catch (Throwable th2) {
            dh1.a.a(k.class, th2);
            return null;
        }
    }
}
