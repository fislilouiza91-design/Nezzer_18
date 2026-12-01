package kotlin.reflect.jvm.internal;

import kotlin.LazyThreadSafetyMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class v1<V> extends e2<V> implements kotlin.reflect.m<V> {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @NotNull
    public final Object f59675n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NotNull
    public final Object f59676o;

    public static final class a<R> extends e2.b<R> implements kotlin.reflect.m.a<R> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        @NotNull
        public final v1<R> f59677j;

        /* JADX WARN: Multi-variable type inference failed */
        public a(@NotNull v1<? extends R> property) {
            kotlin.jvm.internal.i.f(property, "property");
            this.f59677j = property;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, kotlin.e] */
        @Override // kv1.a
        public final R invoke() {
            return ((a) this.f59677j.f59675n.getValue()).call(new Object[0]);
        }

        @Override // kotlin.reflect.jvm.internal.e2.a
        public final e2 n() {
            return this.f59677j;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v1(@NotNull KDeclarationContainerImpl kDeclarationContainerImpl, @NotNull tv1.m0 descriptor) {
        super(kDeclarationContainerImpl, descriptor);
        kotlin.jvm.internal.i.f(descriptor, "descriptor");
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        this.f59675n = kotlin.f.a(lazyThreadSafetyMode, new t1(this));
        this.f59676o = kotlin.f.a(lazyThreadSafetyMode, new u1(this));
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.e] */
    @Override // kotlin.reflect.m
    @Nullable
    public final Object getDelegate() {
        return this.f59676o.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.e] */
    @Override // kotlin.reflect.l
    public final kotlin.reflect.l.a getGetter() {
        return (a) this.f59675n.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.e] */
    @Override // kv1.a
    public final V invoke() {
        return (V) ((a) this.f59675n.getValue()).call(new Object[0]);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.e] */
    @Override // kotlin.reflect.jvm.internal.e2
    public final e2.b p() {
        return (a) this.f59675n.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.e] */
    @Override // kotlin.reflect.l
    public final kotlin.reflect.m.a getGetter() {
        return (a) this.f59675n.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v1(@NotNull KDeclarationContainerImpl container, @NotNull String name, @NotNull String signature, @Nullable Object obj) {
        super(container, name, signature, obj);
        kotlin.jvm.internal.i.f(container, "container");
        kotlin.jvm.internal.i.f(name, "name");
        kotlin.jvm.internal.i.f(signature, "signature");
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        this.f59675n = kotlin.f.a(lazyThreadSafetyMode, new t1(this));
        this.f59676o = kotlin.f.a(lazyThreadSafetyMode, new u1(this));
    }
}
