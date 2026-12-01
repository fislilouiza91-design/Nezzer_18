package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nReflectJavaClassifierType.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReflectJavaClassifierType.kt\norg/jetbrains/kotlin/descriptors/runtime/structure/ReflectJavaClassifierType\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,64:1\n1#2:65\n1563#3:66\n1634#3,3:67\n*S KotlinDebug\n*F\n+ 1 ReflectJavaClassifierType.kt\norg/jetbrains/kotlin/descriptors/runtime/structure/ReflectJavaClassifierType\n*L\n50#1:66\n50#1:67,3\n*E\n"})
public final class q extends b0 implements cw1.j {

    @NotNull
    public final Type a;

    @NotNull
    public final s b;

    public q(@NotNull Type reflectType) {
        s oVar;
        kotlin.jvm.internal.i.f(reflectType, "reflectType");
        this.a = reflectType;
        if (reflectType instanceof Class) {
            oVar = new o((Class) reflectType);
        } else if (reflectType instanceof TypeVariable) {
            oVar = new c0((TypeVariable) reflectType);
        } else {
            if (!(reflectType instanceof ParameterizedType)) {
                throw new IllegalStateException("Not a classifier type (" + reflectType.getClass() + "): " + reflectType);
            }
            Type rawType = ((ParameterizedType) reflectType).getRawType();
            kotlin.jvm.internal.i.d(rawType, "null cannot be cast to non-null type java.lang.Class<*>");
            oVar = new o((Class) rawType);
        }
        this.b = oVar;
    }

    @Override // cw1.j
    @NotNull
    public final String A() {
        throw new UnsupportedOperationException("Type not found: " + this.a);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.b0
    @NotNull
    public final Type F() {
        return this.a;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [cw1.i, kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.s] */
    @Override // cw1.j
    @NotNull
    public final cw1.i a() {
        return this.b;
    }

    @Override // cw1.d
    @NotNull
    public final Collection<cw1.a> getAnnotations() {
        return EmptyList.INSTANCE;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.b0, cw1.d
    @Nullable
    public final cw1.a i(@NotNull kotlin.reflect.jvm.internal.impl.name.c fqName) {
        kotlin.jvm.internal.i.f(fqName, "fqName");
        return null;
    }

    @Override // cw1.j
    public final boolean n() {
        Type type = this.a;
        if (type instanceof Class) {
            TypeVariable[] typeParameters = ((Class) type).getTypeParameters();
            kotlin.jvm.internal.i.e(typeParameters, "getTypeParameters(...)");
            if (!(typeParameters.length == 0)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0039  */
    /* JADX WARN: Code duplicated, block: B:21:0x005c  */
    @Override // cw1.j
    @NotNull
    public final ArrayList s() {
        cw1.l lVar;
        cw1.l zVar;
        List<Type> listC = f.c(this.a);
        ArrayList arrayList = new ArrayList(kotlin.collections.s.m(listC));
        for (Type type : listC) {
            kotlin.jvm.internal.i.f(type, "type");
            boolean z = type instanceof Class;
            if (z) {
                Class cls = (Class) type;
                if (cls.isPrimitive()) {
                    zVar = new z(cls);
                } else {
                    if (!(type instanceof GenericArrayType) || (z && ((Class) type).isArray())) {
                        lVar = new l(type);
                    } else {
                        lVar = type instanceof WildcardType ? new e0((WildcardType) type) : new q(type);
                    }
                    zVar = lVar;
                }
            } else {
                if (type instanceof GenericArrayType) {
                    lVar = new l(type);
                } else {
                    lVar = new l(type);
                }
                zVar = lVar;
            }
            arrayList.add(zVar);
        }
        return arrayList;
    }

    @Override // cw1.j
    @NotNull
    public final String z() {
        return this.a.toString();
    }
}
