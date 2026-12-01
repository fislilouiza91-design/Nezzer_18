package o1;

import android.content.Context;
import android.graphics.Typeface;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@RequiresApi(28)
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public final class i extends h {
    @Override // o1.h, o1.f, o1.k
    @NonNull
    public final Typeface e(@NonNull Context context, @NonNull Typeface typeface) {
        return Typeface.create(typeface, 600, false);
    }

    @Override // o1.h
    public final Typeface l(Object obj) {
        try {
            Object objNewInstance = Array.newInstance(this.f14934g, 1);
            Array.set(objNewInstance, 0, obj);
            return (Typeface) this.f14940m.invoke(null, objNewInstance, "sans-serif", -1, -1);
        } catch (IllegalAccessException | InvocationTargetException e10) {
            throw new RuntimeException(e10);
        }
    }

    @Override // o1.h
    public final Method p(Class<?> cls) throws NoSuchMethodException {
        Class cls2 = Integer.TYPE;
        Method declaredMethod = Typeface.class.getDeclaredMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass(), String.class, cls2, cls2);
        declaredMethod.setAccessible(true);
        return declaredMethod;
    }
}
