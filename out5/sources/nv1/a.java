package nv1;

import aa0.z0;
import kotlin.jvm.internal.i;
import kotlin.reflect.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class a<T> implements d<Object, T> {

    @Nullable
    public Integer a;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // nv1.d
    public final void a(@Nullable Object obj, @NotNull l<?> property, @NotNull T t) {
        i.f(property, "property");
        this.a = (Integer) t;
    }

    @Override // nv1.c
    @NotNull
    public final T b(@Nullable Object obj, @NotNull l<?> property) {
        i.f(property, "property");
        T t = (T) this.a;
        if (t != null) {
            return t;
        }
        throw new IllegalStateException("Property " + property.getName() + " should be initialized before get.");
    }

    @NotNull
    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("NotNullProperty(");
        if (this.a != null) {
            str = "value=" + this.a;
        } else {
            str = "value not initialized yet";
        }
        return z0.b(sb, str, ')');
    }
}
