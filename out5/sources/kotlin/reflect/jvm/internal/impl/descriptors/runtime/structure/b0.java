package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.lang.reflect.Type;
import java.util.Iterator;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class b0 implements cw1.w {
    @NotNull
    public abstract Type F();

    public final boolean equals(@Nullable Object obj) {
        return (obj instanceof b0) && kotlin.jvm.internal.i.a(F(), ((b0) obj).F());
    }

    public final int hashCode() {
        return F().hashCode();
    }

    @Override // cw1.d
    @Nullable
    public cw1.a i(kotlin.reflect.jvm.internal.impl.name.c fqName) {
        Object next;
        kotlin.jvm.internal.i.f(fqName, "fqName");
        Iterator<T> it = getAnnotations().iterator();
        while (it.hasNext()) {
            next = it.next();
            if (kotlin.jvm.internal.i.a(((cw1.a) next).d().a(), fqName)) {
                return (cw1.a) next;
            }
        }
        next = null;
        return (cw1.a) next;
    }

    @NotNull
    public final String toString() {
        return getClass().getName() + ": " + F();
    }
}
