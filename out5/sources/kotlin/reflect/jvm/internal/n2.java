package kotlin.reflect.jvm.internal;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class n2 implements kv1.a {
    public final o2 a;
    public final int b;
    public final Object c;

    public n2(o2 o2Var, int i, kotlin.e eVar) {
        this.a = o2Var;
        this.b = i;
        this.c = eVar;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, kotlin.e] */
    @Override // kv1.a
    public final Object invoke() {
        o2 o2Var = this.a;
        Type typeD = o2Var.d();
        if (typeD instanceof Class) {
            Class cls = (Class) typeD;
            Class<?> componentType = cls.isArray() ? cls.getComponentType() : Object.class;
            kotlin.jvm.internal.i.c(componentType);
            return componentType;
        }
        boolean z = typeD instanceof GenericArrayType;
        int i = this.b;
        if (z) {
            if (i == 0) {
                Type genericComponentType = ((GenericArrayType) typeD).getGenericComponentType();
                kotlin.jvm.internal.i.c(genericComponentType);
                return genericComponentType;
            }
            throw new KotlinReflectionInternalError("Array type has been queried for a non-0th argument: " + o2Var);
        }
        if (!(typeD instanceof ParameterizedType)) {
            throw new KotlinReflectionInternalError("Non-generic type has been queried for arguments: " + o2Var);
        }
        Type type = (Type) ((List) this.c.getValue()).get(i);
        if (!(type instanceof WildcardType)) {
            return type;
        }
        WildcardType wildcardType = (WildcardType) type;
        Type[] lowerBounds = wildcardType.getLowerBounds();
        kotlin.jvm.internal.i.e(lowerBounds, "getLowerBounds(...)");
        Type type2 = (Type) kotlin.collections.o.n(lowerBounds);
        if (type2 == null) {
            Type[] upperBounds = wildcardType.getUpperBounds();
            kotlin.jvm.internal.i.e(upperBounds, "getUpperBounds(...)");
            type2 = (Type) kotlin.collections.o.m(upperBounds);
        }
        kotlin.jvm.internal.i.c(type2);
        return type2;
    }
}
