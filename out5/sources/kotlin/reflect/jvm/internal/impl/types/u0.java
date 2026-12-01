package kotlin.reflect.jvm.internal.impl.types;

import kotlin.LazyThreadSafetyMode;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class u0 extends j1 {

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.descriptors.z0 a;

    @NotNull
    public final Object b;

    public u0(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.z0 typeParameter) {
        kotlin.jvm.internal.i.f(typeParameter, "typeParameter");
        this.a = typeParameter;
        this.b = kotlin.f.a(LazyThreadSafetyMode.PUBLICATION, new t0(this));
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.i1
    public final boolean a() {
        return true;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.i1
    @NotNull
    public final Variance b() {
        return Variance.OUT_VARIANCE;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.i1
    @NotNull
    public final i1 c(@NotNull kotlin.reflect.jvm.internal.impl.types.checker.f kotlinTypeRefiner) {
        kotlin.jvm.internal.i.f(kotlinTypeRefiner, "kotlinTypeRefiner");
        return this;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.e] */
    @Override // kotlin.reflect.jvm.internal.impl.types.i1
    @NotNull
    public final e0 getType() {
        return (e0) this.b.getValue();
    }
}
