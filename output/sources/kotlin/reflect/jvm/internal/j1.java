package kotlin.reflect.jvm.internal;

import kotlin.LazyThreadSafetyMode;
import kotlin.reflect.full.IllegalCallableAccessException;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class j1<D, E, V> extends b2<D, E, V> implements kotlin.reflect.k<D, E, V> {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NotNull
    public final Object f59577p;

    public static final class a<D, E, V> extends e2.c<V> implements kotlin.reflect.k.a<D, E, V> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        @NotNull
        public final j1<D, E, V> f59578j;

        public a(@NotNull j1<D, E, V> property) {
            kotlin.jvm.internal.i.f(property, "property");
            this.f59578j = property;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, kotlin.e] */
        @Override // kv1.q
        public final kotlin.l invoke(Object obj, Object obj2, Object obj3) throws IllegalCallableAccessException {
            ((a) this.f59578j.f59577p.getValue()).call(obj, obj2, obj3);
            return kotlin.l.f58020a;
        }

        @Override // kotlin.reflect.jvm.internal.e2.a
        public final e2 n() {
            return this.f59578j;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j1(@NotNull KDeclarationContainerImpl container, @NotNull String name, @NotNull String signature) {
        super(container, name, signature);
        kotlin.jvm.internal.i.f(container, "container");
        kotlin.jvm.internal.i.f(name, "name");
        kotlin.jvm.internal.i.f(signature, "signature");
        this.f59577p = kotlin.f.a(LazyThreadSafetyMode.PUBLICATION, new i1(this));
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.e] */
    @Override // kotlin.reflect.h
    public final kotlin.reflect.h.a getSetter() {
        return (a) this.f59577p.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.e] */
    @Override // kotlin.reflect.k, kotlin.reflect.h
    public final kotlin.reflect.k.a getSetter() {
        return (a) this.f59577p.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j1(@NotNull KDeclarationContainerImpl kDeclarationContainerImpl, @NotNull tv1.m0 descriptor) {
        super(kDeclarationContainerImpl, descriptor);
        kotlin.jvm.internal.i.f(descriptor, "descriptor");
        this.f59577p = kotlin.f.a(LazyThreadSafetyMode.PUBLICATION, new i1(this));
    }
}
