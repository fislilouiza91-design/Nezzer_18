package kotlin.reflect.jvm.internal;

import java.lang.reflect.Type;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class j0 implements kv1.a {
    public final kotlin.reflect.jvm.internal.impl.types.e0 a;
    public final KClassImpl.a b;
    public final KClassImpl c;

    public j0(kotlin.reflect.jvm.internal.impl.types.e0 e0Var, KClassImpl.a aVar, KClassImpl kClassImpl) {
        this.a = e0Var;
        this.b = aVar;
        this.c = kClassImpl;
    }

    @Override // kv1.a
    public final Object invoke() {
        kotlin.reflect.jvm.internal.impl.descriptors.f fVarB = this.a.F0().b();
        if (!(fVarB instanceof kotlin.reflect.jvm.internal.impl.descriptors.d)) {
            throw new KotlinReflectionInternalError("Supertype not a class: " + fVarB);
        }
        Class<?> clsK = z2.k((kotlin.reflect.jvm.internal.impl.descriptors.d) fVarB);
        KClassImpl.a aVar = this.b;
        if (clsK == null) {
            throw new KotlinReflectionInternalError("Unsupported superclass of " + aVar + ": " + fVarB);
        }
        KClassImpl kClassImpl = this.c;
        if (kotlin.jvm.internal.i.a(kClassImpl.getJClass().getSuperclass(), clsK)) {
            Type genericSuperclass = kClassImpl.getJClass().getGenericSuperclass();
            kotlin.jvm.internal.i.c(genericSuperclass);
            return genericSuperclass;
        }
        Class<?>[] interfaces = kClassImpl.getJClass().getInterfaces();
        kotlin.jvm.internal.i.e(interfaces, "getInterfaces(...)");
        int iQ = kotlin.collections.o.q(interfaces, clsK);
        if (iQ >= 0) {
            Type type = kClassImpl.getJClass().getGenericInterfaces()[iQ];
            kotlin.jvm.internal.i.c(type);
            return type;
        }
        throw new KotlinReflectionInternalError("No superclass of " + aVar + " in Java reflection for " + fVarB);
    }
}
