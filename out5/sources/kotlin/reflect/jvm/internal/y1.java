package kotlin.reflect.jvm.internal;

import java.lang.reflect.Member;
import kotlin.LazyThreadSafetyMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class y1<T, V> extends e2<V> implements kotlin.reflect.n<T, V> {

    @NotNull
    public final Object n;

    @NotNull
    public final Object o;

    public static final class a<T, V> extends e2.b<V> implements kotlin.reflect.n.a<T, V> {

        @NotNull
        public final y1<T, V> j;

        /* JADX WARN: Multi-variable type inference failed */
        public a(@NotNull y1<T, ? extends V> property) {
            kotlin.jvm.internal.i.f(property, "property");
            this.j = property;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, kotlin.e] */
        @Override // kv1.l
        public final V invoke(T t) {
            return ((a) this.j.n.getValue()).call(t);
        }

        @Override // kotlin.reflect.jvm.internal.e2.a
        public final e2 n() {
            return this.j;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y1(@NotNull KDeclarationContainerImpl container, @NotNull String name, @NotNull String signature, @Nullable Object obj) {
        super(container, name, signature, obj);
        kotlin.jvm.internal.i.f(container, "container");
        kotlin.jvm.internal.i.f(name, "name");
        kotlin.jvm.internal.i.f(signature, "signature");
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        this.n = kotlin.f.a(lazyThreadSafetyMode, new w1(this));
        this.o = kotlin.f.a(lazyThreadSafetyMode, new x1(this));
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.e] */
    @Override // kotlin.reflect.n
    @Nullable
    public final Object getDelegate(T t) {
        return n((Member) this.o.getValue(), t, null);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.e] */
    @Override // kotlin.reflect.l
    public final kotlin.reflect.l.a getGetter() {
        return (a) this.n.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.e] */
    @Override // kv1.l
    public final V invoke(T t) {
        return ((a) this.n.getValue()).call(t);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.e] */
    @Override // kotlin.reflect.jvm.internal.e2
    public final e2.b p() {
        return (a) this.n.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.e] */
    @Override // kotlin.reflect.l
    public final kotlin.reflect.n.a getGetter() {
        return (a) this.n.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y1(@NotNull KDeclarationContainerImpl kDeclarationContainerImpl, @NotNull tv1.m0 descriptor) {
        super(kDeclarationContainerImpl, descriptor);
        kotlin.jvm.internal.i.f(descriptor, "descriptor");
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        this.n = kotlin.f.a(lazyThreadSafetyMode, new w1(this));
        this.o = kotlin.f.a(lazyThreadSafetyMode, new x1(this));
    }
}
