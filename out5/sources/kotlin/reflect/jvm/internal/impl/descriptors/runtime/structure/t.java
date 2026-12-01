package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class t extends h implements cw1.m {

    @NotNull
    public final Enum<?> b;

    public t(@Nullable kotlin.reflect.jvm.internal.impl.name.f fVar, @NotNull Enum<?> r2) {
        super(fVar);
        this.b = r2;
    }

    @Override // cw1.m
    @Nullable
    public final kotlin.reflect.jvm.internal.impl.name.b d() {
        Class<?> enclosingClass = this.b.getClass();
        if (!enclosingClass.isEnum()) {
            enclosingClass = enclosingClass.getEnclosingClass();
        }
        kotlin.jvm.internal.i.c(enclosingClass);
        return f.a(enclosingClass);
    }

    @Override // cw1.m
    @Nullable
    public final kotlin.reflect.jvm.internal.impl.name.f e() {
        return kotlin.reflect.jvm.internal.impl.name.f.i(this.b.name());
    }
}
