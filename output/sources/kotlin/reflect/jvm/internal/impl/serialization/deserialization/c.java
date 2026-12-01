package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Deprecated;
import kotlin.collections.EmptySet;
import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class c implements kotlin.reflect.jvm.internal.impl.descriptors.i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final LockBasedStorageManager f59218a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final vv1.g f59219b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final tv1.h0 f59220c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public m f59221d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final kotlin.reflect.jvm.internal.impl.storage.h<kotlin.reflect.jvm.internal.impl.name.c, kotlin.reflect.jvm.internal.impl.descriptors.d0> f59222e;

    public c(@NotNull LockBasedStorageManager lockBasedStorageManager, @NotNull vv1.g gVar, @NotNull tv1.h0 h0Var) {
        this.f59218a = lockBasedStorageManager;
        this.f59219b = gVar;
        this.f59220c = h0Var;
        this.f59222e = lockBasedStorageManager.f(new b(this));
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.e0
    @Deprecated(message = "for usages use #packageFragments(FqName) at final point, for impl use #collectPackageFragments(FqName, MutableCollection<PackageFragmentDescriptor>)")
    @NotNull
    public final List<kotlin.reflect.jvm.internal.impl.descriptors.d0> a(@NotNull kotlin.reflect.jvm.internal.impl.name.c fqName) {
        kotlin.jvm.internal.i.f(fqName, "fqName");
        return kotlin.collections.r.h(this.f59222e.invoke(fqName));
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.i0
    public final void b(@NotNull kotlin.reflect.jvm.internal.impl.name.c fqName, @NotNull ArrayList arrayList) {
        kotlin.jvm.internal.i.f(fqName, "fqName");
        xw1.a.a(arrayList, this.f59222e.invoke(fqName));
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.i0
    public final boolean c(@NotNull kotlin.reflect.jvm.internal.impl.name.c fqName) throws IOException {
        InputStream inputStreamA;
        kotlin.reflect.jvm.internal.impl.descriptors.l lVarA;
        kotlin.jvm.internal.i.f(fqName, "fqName");
        kotlin.reflect.jvm.internal.impl.storage.h<kotlin.reflect.jvm.internal.impl.name.c, kotlin.reflect.jvm.internal.impl.descriptors.d0> hVar = this.f59222e;
        if (((LockBasedStorageManager.j) hVar).c(fqName)) {
            lVarA = (kotlin.reflect.jvm.internal.impl.descriptors.d0) hVar.invoke(fqName);
        } else {
            kotlin.reflect.jvm.internal.impl.builtins.jvm.s sVar = (kotlin.reflect.jvm.internal.impl.builtins.jvm.s) this;
            vv1.g gVar = sVar.f59219b;
            if (fqName.c(qv1.n.f66836k)) {
                kotlin.reflect.jvm.internal.impl.serialization.deserialization.builtins.a.f59216m.getClass();
                String strA = kotlin.reflect.jvm.internal.impl.serialization.deserialization.builtins.a.a(fqName);
                gVar.f71768b.getClass();
                inputStreamA = kotlin.reflect.jvm.internal.impl.serialization.deserialization.builtins.d.a(strA);
            } else {
                inputStreamA = null;
            }
            lVarA = inputStreamA != null ? kotlin.reflect.jvm.internal.impl.serialization.deserialization.builtins.c.a.a(fqName, sVar.f59218a, sVar.f59220c, inputStreamA) : null;
        }
        return lVarA == null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.e0
    @NotNull
    public final Collection<kotlin.reflect.jvm.internal.impl.name.c> m(@NotNull kotlin.reflect.jvm.internal.impl.name.c fqName, @NotNull kv1.l<? super kotlin.reflect.jvm.internal.impl.name.f, Boolean> lVar) {
        kotlin.jvm.internal.i.f(fqName, "fqName");
        return EmptySet.INSTANCE;
    }
}
