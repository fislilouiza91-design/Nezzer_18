package o1;

import android.annotation.SuppressLint;
import android.graphics.Typeface;
import android.util.SparseArray;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import com.alibaba.fastjson.parser.JSONToken;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@RequiresApi(JSONToken.SET)
@SuppressLint({"SoonBlockedPrivateApi"})
@RestrictTo({RestrictTo.Scope.LIBRARY})
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Field f14945a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Method f14946b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Method f14947c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Constructor<Typeface> f14948d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @GuardedBy("sWeightCacheLock")
    public static final androidx.collection.e<SparseArray<Typeface>> f14949e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Object f14950f;

    static {
        Field declaredField;
        Method declaredMethod;
        Constructor<Typeface> declaredConstructor;
        Method declaredMethod2;
        try {
            declaredField = Typeface.class.getDeclaredField("native_instance");
            Class cls = Long.TYPE;
            Class cls2 = Integer.TYPE;
            declaredMethod2 = Typeface.class.getDeclaredMethod("nativeCreateFromTypeface", cls, cls2);
            declaredMethod2.setAccessible(true);
            declaredMethod = Typeface.class.getDeclaredMethod("nativeCreateWeightAlias", cls, cls2);
            declaredMethod.setAccessible(true);
            declaredConstructor = Typeface.class.getDeclaredConstructor(cls);
            declaredConstructor.setAccessible(true);
        } catch (NoSuchFieldException | NoSuchMethodException unused) {
            declaredField = null;
            declaredMethod = null;
            declaredConstructor = null;
            declaredMethod2 = null;
        }
        f14945a = declaredField;
        f14946b = declaredMethod2;
        f14947c = declaredMethod;
        f14948d = declaredConstructor;
        f14949e = new androidx.collection.e<>(3);
        f14950f = new Object();
    }

    @Nullable
    public static Typeface a(long j10) {
        try {
            return f14948d.newInstance(Long.valueOf(j10));
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            return null;
        }
    }

    @Nullable
    public static Typeface b(@NonNull Typeface typeface) {
        Typeface typefaceA;
        Field field = f14945a;
        if (field == null) {
            return null;
        }
        synchronized (f14950f) {
            try {
                try {
                    long j10 = field.getLong(typeface);
                    androidx.collection.e<SparseArray<Typeface>> eVar = f14949e;
                    SparseArray<Typeface> sparseArray = eVar.get(j10);
                    if (sparseArray == null) {
                        sparseArray = new SparseArray<>(4);
                        eVar.put(j10, sparseArray);
                    } else {
                        Typeface typeface2 = sparseArray.get(1200);
                        if (typeface2 != null) {
                            return typeface2;
                        }
                    }
                    if (typeface.isItalic()) {
                        typefaceA = a(c(j10));
                    } else {
                        try {
                            try {
                                typefaceA = a(((Long) f14947c.invoke(null, Long.valueOf(j10), 600)).longValue());
                            } catch (InvocationTargetException e10) {
                                throw new RuntimeException(e10);
                            }
                        } catch (IllegalAccessException e11) {
                            throw new RuntimeException(e11);
                        }
                    }
                    sparseArray.put(1200, typefaceA);
                    return typefaceA;
                } catch (IllegalAccessException e12) {
                    throw new RuntimeException(e12);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @SuppressLint({"BanUncheckedReflection"})
    public static long c(long j10) {
        try {
            Long l10 = (Long) f14946b.invoke(null, Long.valueOf(j10), 0);
            l10.getClass();
            return ((Long) f14947c.invoke(null, l10, 600)).longValue();
        } catch (IllegalAccessException e10) {
            throw new RuntimeException(e10);
        } catch (InvocationTargetException e11) {
            throw new RuntimeException(e11);
        }
    }
}
