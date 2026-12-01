package kotlin.reflect.jvm.internal;

import kotlin.LazyThreadSafetyMode;
import kotlin.reflect.full.IllegalCallableAccessException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class h1<T, V> extends y1<T, V> implements kotlin.reflect.j<T, V> {

    @NotNull
    public final Object p;

    public static final class a<T, V> extends e2.c<V> implements kotlin.reflect.j.a<T, V> {

        @NotNull
        public final h1<T, V> j;

        public a(@NotNull h1<T, V> property) {
            kotlin.jvm.internal.i.f(property, "property");
            this.j = property;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, kotlin.e] */
        @Override // kv1.p
        public final kotlin.l invoke(Object obj, Object obj2) throws IllegalCallableAccessException {
            ((a) this.j.p.getValue()).call(obj, obj2);
            return kotlin.l.a;
        }

        @Override // kotlin.reflect.jvm.internal.e2.a
        public final e2 n() {
            return this.j;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h1(@NotNull KDeclarationContainerImpl container, @NotNull String name, @NotNull String signature, @Nullable Object obj) {
        super(container, name, signature, obj);
        kotlin.jvm.internal.i.f(container, "container");
        kotlin.jvm.internal.i.f(name, "name");
        kotlin.jvm.internal.i.f(signature, "signature");
        this.p = kotlin.f.a(LazyThreadSafetyMode.PUBLICATION, new g1(this));
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.e] */
    @Override // kotlin.reflect.h
    public final kotlin.reflect.h.a getSetter() {
        return (a) this.p.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.e] */
    @Override // kotlin.reflect.j, kotlin.reflect.h
    public final kotlin.reflect.j.a getSetter() {
        return (a) this.p.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h1(@NotNull KDeclarationContainerImpl kDeclarationContainerImpl, @NotNull tv1.m0 descriptor) {
        super(kDeclarationContainerImpl, descriptor);
        kotlin.jvm.internal.i.f(descriptor, "descriptor");
        this.p = kotlin.f.a(LazyThreadSafetyMode.PUBLICATION, new g1(this));
    }
}
