package tv1;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class j0 extends p implements kotlin.reflect.jvm.internal.impl.descriptors.d0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final kotlin.reflect.jvm.internal.impl.name.c f69895e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final String f69896f;

    /* JADX WARN: Illegal instructions before constructor call */
    public j0(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.z module, @NotNull kotlin.reflect.jvm.internal.impl.name.c fqName) {
        kotlin.jvm.internal.i.f(module, "module");
        kotlin.jvm.internal.i.f(fqName, "fqName");
        rv1.g.a.C0911a c0911a = rv1.g.a.f67686a;
        kotlin.reflect.jvm.internal.impl.name.d dVar = fqName.f58971a;
        super(module, c0911a, dVar.c() ? kotlin.reflect.jvm.internal.impl.name.d.f58973e : dVar.f(), kotlin.reflect.jvm.internal.impl.descriptors.u0.f58398a);
        this.f69895e = fqName;
        this.f69896f = "package " + fqName + " of " + module;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.d0
    @NotNull
    public final kotlin.reflect.jvm.internal.impl.name.c c() {
        return this.f69895e;
    }

    @Override // tv1.p, kotlin.reflect.jvm.internal.impl.descriptors.l
    @NotNull
    public kotlin.reflect.jvm.internal.impl.descriptors.u0 f() {
        return kotlin.reflect.jvm.internal.impl.descriptors.u0.f58398a;
    }

    @Override // tv1.o
    @NotNull
    public String toString() {
        return this.f69896f;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.i
    public final <R, D> R v(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.k<R, D> kVar, D d12) {
        return (R) kVar.g(this, d12);
    }

    @Override // tv1.p, kotlin.reflect.jvm.internal.impl.descriptors.i
    @NotNull
    public final kotlin.reflect.jvm.internal.impl.descriptors.z d() {
        kotlin.reflect.jvm.internal.impl.descriptors.i iVarD = super.d();
        kotlin.jvm.internal.i.d(iVarD, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ModuleDescriptor");
        return (kotlin.reflect.jvm.internal.impl.descriptors.z) iVarD;
    }
}
