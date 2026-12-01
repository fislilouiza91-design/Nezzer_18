package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.WildcardType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class p extends h implements cw1.h {

    @NotNull
    public final Class<?> b;

    public p(@Nullable kotlin.reflect.jvm.internal.impl.name.f fVar, @NotNull Class<?> cls) {
        super(fVar);
        this.b = cls;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // cw1.h
    @NotNull
    public final b0 b() {
        Class<?> cls = this.b;
        if (cls.isPrimitive()) {
            return new z(cls);
        }
        if ((cls instanceof GenericArrayType) || cls.isArray()) {
            return new l(cls);
        }
        return cls instanceof WildcardType ? new e0((WildcardType) cls) : new q(cls);
    }
}
