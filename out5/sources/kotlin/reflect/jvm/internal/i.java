package kotlin.reflect.jvm.internal;

import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nutil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 util.kt\nkotlin/reflect/jvm/internal/CreateKCallableVisitor\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,330:1\n1#2:331\n*E\n"})
public class i implements kotlin.reflect.jvm.internal.impl.descriptors.k<y<?>, kotlin.l> {

    @NotNull
    public final KDeclarationContainerImpl a;

    public i(@NotNull KDeclarationContainerImpl kDeclarationContainerImpl) {
        this.a = kDeclarationContainerImpl;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.k
    public final Object a(tv1.c cVar, Object obj) {
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.k
    public Object b(tv1.k kVar, Object obj) {
        return k(kVar, obj);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.k
    public final Object c(tv1.o0 o0Var, Object obj) {
        return k(o0Var, obj);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.k
    public final Object d(tv1.n0 n0Var, Object obj) {
        return k(n0Var, obj);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.k
    public final Object e(tv1.x0 x0Var, Object obj) {
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.k
    public final Object f(tv1.d0 d0Var, Object obj) {
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.k
    public final Object g(tv1.j0 j0Var, Object obj) {
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.k
    public final Object h(Object obj, tv1.h0 h0Var) {
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.k
    public final Object i(tv1.m0 descriptor, Object obj) {
        kotlin.l data = (kotlin.l) obj;
        kotlin.jvm.internal.i.f(descriptor, "descriptor");
        kotlin.jvm.internal.i.f(data, "data");
        int i = (descriptor.t != null ? 1 : 0) + (descriptor.u != null ? 1 : 0);
        KDeclarationContainerImpl kDeclarationContainerImpl = this.a;
        if (descriptor.f) {
            if (i == 0) {
                return new f1(kDeclarationContainerImpl, descriptor);
            }
            if (i == 1) {
                return new h1(kDeclarationContainerImpl, descriptor);
            }
            if (i == 2) {
                return new j1(kDeclarationContainerImpl, descriptor);
            }
        } else {
            if (i == 0) {
                return new v1(kDeclarationContainerImpl, descriptor);
            }
            if (i == 1) {
                return new y1(kDeclarationContainerImpl, descriptor);
            }
            if (i == 2) {
                return new b2(kDeclarationContainerImpl, descriptor);
            }
        }
        throw new KotlinReflectionInternalError("Unsupported property: " + descriptor);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.k
    public final Object j(tv1.j jVar, Object obj) {
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.k
    public final y<?> k(kotlin.reflect.jvm.internal.impl.descriptors.t tVar, kotlin.l lVar) {
        kotlin.l data = lVar;
        kotlin.jvm.internal.i.f(data, "data");
        return new d1(this.a, tVar);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.k
    public final Object l(tv1.b0 b0Var, Object obj) {
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.k
    public final Object m(tv1.f fVar, Object obj) {
        return null;
    }
}
