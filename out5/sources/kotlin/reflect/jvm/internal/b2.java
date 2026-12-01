package kotlin.reflect.jvm.internal;

import java.lang.reflect.Member;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.CallableReference;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class b2<D, E, V> extends e2<V> implements kotlin.reflect.o<D, E, V> {

    @NotNull
    public final Object n;

    @NotNull
    public final Object o;

    public static final class a<D, E, V> extends e2.b<V> implements kotlin.reflect.o.a<D, E, V> {

        @NotNull
        public final b2<D, E, V> j;

        /* JADX WARN: Multi-variable type inference failed */
        public a(@NotNull b2<D, E, ? extends V> property) {
            kotlin.jvm.internal.i.f(property, "property");
            this.j = property;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, kotlin.e] */
        @Override // kv1.p
        public final V invoke(D d, E e) {
            return ((a) this.j.n.getValue()).call(d, e);
        }

        @Override // kotlin.reflect.jvm.internal.e2.a
        public final e2 n() {
            return this.j;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b2(@NotNull KDeclarationContainerImpl container, @NotNull String name, @NotNull String signature) {
        super(container, name, signature, CallableReference.NO_RECEIVER);
        kotlin.jvm.internal.i.f(container, "container");
        kotlin.jvm.internal.i.f(name, "name");
        kotlin.jvm.internal.i.f(signature, "signature");
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        this.n = kotlin.f.a(lazyThreadSafetyMode, new z1(this));
        this.o = kotlin.f.a(lazyThreadSafetyMode, new a2(this));
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.e] */
    @Override // kotlin.reflect.o
    @Nullable
    public final Object getDelegate(D d, E e) {
        return n((Member) this.o.getValue(), d, e);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.e] */
    @Override // kotlin.reflect.l
    public final kotlin.reflect.l.a getGetter() {
        return (a) this.n.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.e] */
    @Override // kv1.p
    public final V invoke(D d, E e) {
        return ((a) this.n.getValue()).call(d, e);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.e] */
    @Override // kotlin.reflect.jvm.internal.e2
    public final e2.b p() {
        return (a) this.n.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.e] */
    @Override // kotlin.reflect.l
    public final kotlin.reflect.o.a getGetter() {
        return (a) this.n.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b2(@NotNull KDeclarationContainerImpl kDeclarationContainerImpl, @NotNull tv1.m0 descriptor) {
        super(kDeclarationContainerImpl, descriptor);
        kotlin.jvm.internal.i.f(descriptor, "descriptor");
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        this.n = kotlin.f.a(lazyThreadSafetyMode, new z1(this));
        this.o = kotlin.f.a(lazyThreadSafetyMode, new a2(this));
    }
}
