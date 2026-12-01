package o1;

import android.annotation.SuppressLint;
import android.graphics.Typeface;
import android.util.SparseArray;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@RequiresApi(26)
@SuppressLint({"SoonBlockedPrivateApi"})
@RestrictTo({RestrictTo.Scope.LIBRARY})
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Field f14951a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Method f14952b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Constructor<Typeface> f14953c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @GuardedBy("sWeightCacheLock")
    public static final androidx.collection.e<SparseArray<Typeface>> f14954d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Object f14955e;

    static {
        Field declaredField;
        Constructor<Typeface> declaredConstructor;
        Method declaredMethod;
        try {
            declaredField = Typeface.class.getDeclaredField("native_instance");
            Class cls = Long.TYPE;
            declaredMethod = Typeface.class.getDeclaredMethod("nativeCreateFromTypefaceWithExactStyle", cls, Integer.TYPE, Boolean.TYPE);
            declaredMethod.setAccessible(true);
            declaredConstructor = Typeface.class.getDeclaredConstructor(cls);
            declaredConstructor.setAccessible(true);
        } catch (NoSuchFieldException | NoSuchMethodException unused) {
            declaredField = null;
            declaredConstructor = null;
            declaredMethod = null;
        }
        f14951a = declaredField;
        f14952b = declaredMethod;
        f14953c = declaredConstructor;
        f14954d = new androidx.collection.e<>(3);
        f14955e = new Object();
    }

    @Nullable
    public static Typeface a(@NonNull Typeface typeface) throws IllegalAccessException, InstantiationException, InvocationTargetException {
        Field field = f14951a;
        Typeface typefaceNewInstance = null;
        if (field == null) {
            return null;
        }
        synchronized (f14955e) {
            try {
                try {
                    long j10 = field.getLong(typeface);
                    androidx.collection.e<SparseArray<Typeface>> eVar = f14954d;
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
                    try {
                        Long l10 = (Long) f14952b.invoke(null, Long.valueOf(j10), 600, Boolean.FALSE);
                        l10.getClass();
                        try {
                            typefaceNewInstance = f14953c.newInstance(l10);
                        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
                        }
                        sparseArray.put(1200, typefaceNewInstance);
                        return typefaceNewInstance;
                    } catch (IllegalAccessException e10) {
                        throw new RuntimeException(e10);
                    } catch (InvocationTargetException e11) {
                        throw new RuntimeException(e11);
                    }
                } catch (IllegalAccessException e12) {
                    throw new RuntimeException(e12);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
