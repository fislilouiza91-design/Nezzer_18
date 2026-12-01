package sg1;

import androidx.annotation.RestrictTo;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class j {

    @Nullable
    public static j g;

    @NotNull
    public static final AtomicBoolean h = new AtomicBoolean(false);

    @NotNull
    public final Class<?> a;

    @NotNull
    public final Class<?> b;

    @NotNull
    public final Method c;

    @NotNull
    public final Method d;

    @NotNull
    public final Method e;

    @NotNull
    public final Method f;

    public j(@NotNull Class<?> cls, @NotNull Class<?> cls2, @NotNull Method method, @NotNull Method method2, @NotNull Method method3, @NotNull Method method4) {
        this.a = cls;
        this.b = cls2;
        this.c = method;
        this.d = method2;
        this.e = method3;
        this.f = method4;
    }

    @Nullable
    public final Object a(@Nullable ArrayList arrayList) {
        Object objD;
        Object objD2;
        Class<?> cls = this.b;
        if (!dh1.a.b(this)) {
            try {
                int i = k.a;
                Object objD3 = k.d(this.a, null, this.c, new Object[0]);
                if (objD3 != null && (objD = k.d(cls, objD3, this.d, "inapp")) != null && (objD2 = k.d(cls, objD, this.e, arrayList)) != null) {
                    return k.d(cls, objD2, this.f, new Object[0]);
                }
            } catch (Throwable th) {
                dh1.a.a(this, th);
                return null;
            }
        }
        return null;
    }
}
