package kotlin.reflect.jvm.internal;

import kotlin.LazyThreadSafetyMode;
import kotlin.reflect.full.IllegalCallableAccessException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class f1<V> extends v1<V> implements kotlin.reflect.i<V> {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NotNull
    public final Object f58174p;

    public static final class a<R> extends e2.c<R> implements kotlin.reflect.i.a<R> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        @NotNull
        public final f1<R> f58175j;

        public a(@NotNull f1<R> property) {
            kotlin.jvm.internal.i.f(property, "property");
            this.f58175j = property;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, kotlin.e] */
        @Override // kv1.l
        public final kotlin.l invoke(Object obj) throws IllegalCallableAccessException {
            ((a) this.f58175j.f58174p.getValue()).call(obj);
            return kotlin.l.f58020a;
        }

        @Override // kotlin.reflect.jvm.internal.e2.a
        public final e2 n() {
            return this.f58175j;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f1(@NotNull KDeclarationContainerImpl kDeclarationContainerImpl, @NotNull tv1.m0 descriptor) {
        super(kDeclarationContainerImpl, descriptor);
        kotlin.jvm.internal.i.f(descriptor, "descriptor");
        this.f58174p = kotlin.f.a(LazyThreadSafetyMode.PUBLICATION, new e1(this));
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.e] */
    @Override // kotlin.reflect.h
    public final kotlin.reflect.h.a getSetter() {
        return (a) this.f58174p.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.e] */
    @Override // kotlin.reflect.i, kotlin.reflect.h
    public final kotlin.reflect.i.a getSetter() {
        return (a) this.f58174p.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f1(@NotNull KDeclarationContainerImpl container, @NotNull String name, @NotNull String signature, @Nullable Object obj) {
        super(container, name, signature, obj);
        kotlin.jvm.internal.i.f(container, "container");
        kotlin.jvm.internal.i.f(name, "name");
        kotlin.jvm.internal.i.f(signature, "signature");
        this.f58174p = kotlin.f.a(LazyThreadSafetyMode.PUBLICATION, new e1(this));
    }
}
