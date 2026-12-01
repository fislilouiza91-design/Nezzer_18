package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.Collection;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nReflectJavaWildcardType.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReflectJavaWildcardType.kt\norg/jetbrains/kotlin/descriptors/runtime/structure/ReflectJavaWildcardType\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,45:1\n1#2:46\n*E\n"})
public final class e0 extends b0 implements cw1.a0 {

    @NotNull
    public final WildcardType a;

    @NotNull
    public final EmptyList b = EmptyList.INSTANCE;

    public e0(@NotNull WildcardType wildcardType) {
        this.a = wildcardType;
    }

    @Override // cw1.a0
    public final boolean D() {
        Type[] upperBounds = this.a.getUpperBounds();
        kotlin.jvm.internal.i.e(upperBounds, "getUpperBounds(...)");
        return !kotlin.jvm.internal.i.a(kotlin.collections.o.n(upperBounds), Object.class);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.b0
    public final Type F() {
        return this.a;
    }

    @Override // cw1.a0
    public final b0 g() {
        WildcardType wildcardType = this.a;
        Type[] upperBounds = wildcardType.getUpperBounds();
        Type[] lowerBounds = wildcardType.getLowerBounds();
        if (upperBounds.length > 1 || lowerBounds.length > 1) {
            throw new UnsupportedOperationException("Wildcard types with many bounds are not yet supported: " + wildcardType);
        }
        if (lowerBounds.length == 1) {
            Object objW = kotlin.collections.o.w(lowerBounds);
            kotlin.jvm.internal.i.e(objW, "single(...)");
            Type type = (Type) objW;
            boolean z = type instanceof Class;
            if (z) {
                Class cls = (Class) type;
                if (cls.isPrimitive()) {
                    return new z(cls);
                }
            }
            if ((type instanceof GenericArrayType) || (z && ((Class) type).isArray())) {
                return new l(type);
            }
            return type instanceof WildcardType ? new e0((WildcardType) type) : new q(type);
        }
        if (upperBounds.length != 1) {
            return null;
        }
        Type type2 = (Type) kotlin.collections.o.w(upperBounds);
        if (kotlin.jvm.internal.i.a(type2, Object.class)) {
            return null;
        }
        kotlin.jvm.internal.i.c(type2);
        boolean z2 = type2 instanceof Class;
        if (z2) {
            Class cls2 = (Class) type2;
            if (cls2.isPrimitive()) {
                return new z(cls2);
            }
        }
        if ((type2 instanceof GenericArrayType) || (z2 && ((Class) type2).isArray())) {
            return new l(type2);
        }
        return type2 instanceof WildcardType ? new e0((WildcardType) type2) : new q(type2);
    }

    @Override // cw1.d
    @NotNull
    public final Collection<cw1.a> getAnnotations() {
        return this.b;
    }
}
