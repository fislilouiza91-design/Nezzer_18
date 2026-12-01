package tv1;

import java.util.List;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nLazyPackageViewDescriptorImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyPackageViewDescriptorImpl.kt\norg/jetbrains/kotlin/descriptors/impl/LazyPackageViewDescriptorImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,71:1\n1563#2:72\n1634#2,3:73\n*S KotlinDebug\n*F\n+ 1 LazyPackageViewDescriptorImpl.kt\norg/jetbrains/kotlin/descriptors/impl/LazyPackageViewDescriptorImpl\n*L\n49#1:72\n49#1:73,3\n*E\n"})
public final class b0 extends o implements kotlin.reflect.jvm.internal.impl.descriptors.j0 {
    public static final /* synthetic */ kotlin.reflect.l<Object>[] h;

    @NotNull
    public final h0 c;

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.name.c d;

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.storage.i e;

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.storage.i f;

    @NotNull
    public final nw1.h g;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(b0.class, "fragments", "getFragments()Ljava/util/List;", 0);
        kotlin.jvm.internal.m mVar = kotlin.jvm.internal.l.a;
        h = new kotlin.reflect.l[]{mVar.property1(propertyReference1Impl), androidx.core.app.q.c(b0.class, "empty", "getEmpty()Z", 0, mVar)};
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public b0(@NotNull h0 module, @NotNull kotlin.reflect.jvm.internal.impl.name.c fqName, @NotNull LockBasedStorageManager storageManager) {
        kotlin.jvm.internal.i.f(module, "module");
        kotlin.jvm.internal.i.f(fqName, "fqName");
        kotlin.jvm.internal.i.f(storageManager, "storageManager");
        rv1.g.a.C0153a c0153a = rv1.g.a.a;
        kotlin.reflect.jvm.internal.impl.name.d dVar = fqName.a;
        super(c0153a, dVar.c() ? kotlin.reflect.jvm.internal.impl.name.d.e : dVar.f());
        this.c = module;
        this.d = fqName;
        this.e = new LockBasedStorageManager.h(storageManager, new kotlin.reflect.jvm.internal.n0(this, 1));
        this.f = new LockBasedStorageManager.h(storageManager, new kotlin.reflect.jvm.internal.o0(this, 1));
        this.g = new nw1.h(storageManager, new kotlin.reflect.jvm.internal.p0(this, 1));
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.j0
    @NotNull
    public final kotlin.reflect.jvm.internal.impl.name.c c() {
        return this.d;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.i
    public final kotlin.reflect.jvm.internal.impl.descriptors.i d() {
        kotlin.reflect.jvm.internal.impl.name.c cVar = this.d;
        if (cVar.a.c()) {
            return null;
        }
        return this.c.c0(cVar.b());
    }

    public final boolean equals(@Nullable Object obj) {
        kotlin.reflect.jvm.internal.impl.descriptors.j0 j0Var = obj instanceof kotlin.reflect.jvm.internal.impl.descriptors.j0 ? (kotlin.reflect.jvm.internal.impl.descriptors.j0) obj : null;
        if (j0Var == null) {
            return false;
        }
        if (kotlin.jvm.internal.i.a(this.d, j0Var.c())) {
            return kotlin.jvm.internal.i.a(this.c, j0Var.getModule());
        }
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.j0
    public final h0 getModule() {
        return this.c;
    }

    public final int hashCode() {
        return this.d.hashCode() + (this.c.hashCode() * 31);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.j0
    public final boolean isEmpty() {
        return ((Boolean) kotlin.reflect.jvm.internal.impl.storage.m.a(this.f, h[1])).booleanValue();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.j0
    @NotNull
    public final nw1.j l() {
        return this.g;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.j0
    @NotNull
    public final List<kotlin.reflect.jvm.internal.impl.descriptors.d0> q() {
        return (List) kotlin.reflect.jvm.internal.impl.storage.m.a(this.e, h[0]);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.i
    public final <R, D> R v(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.k<R, D> kVar, D d) {
        return (R) kVar.l(this, d);
    }
}
