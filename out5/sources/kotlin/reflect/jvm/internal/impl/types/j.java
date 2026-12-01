package kotlin.reflect.jvm.internal.impl.types;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class j extends a1<j> {

    @NotNull
    public final rv1.g a;

    public j(@NotNull rv1.g annotations) {
        kotlin.jvm.internal.i.f(annotations, "annotations");
        this.a = annotations;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.a1
    public final j a(a1 a1Var) {
        j jVar = (j) a1Var;
        return jVar == null ? this : new j(rv1.i.a(this.a, jVar.a));
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.a1
    @NotNull
    public final kotlin.reflect.d<? extends j> b() {
        return kotlin.jvm.internal.l.a.getOrCreateKotlinClass(j.class);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.a1
    public final j c(a1 a1Var) {
        if (kotlin.jvm.internal.i.a((j) a1Var, this)) {
            return this;
        }
        return null;
    }

    public final boolean equals(@Nullable Object obj) {
        if (obj instanceof j) {
            return kotlin.jvm.internal.i.a(((j) obj).a, this.a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
