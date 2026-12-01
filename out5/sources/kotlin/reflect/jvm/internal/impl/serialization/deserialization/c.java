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

    @NotNull
    public final LockBasedStorageManager a;

    @NotNull
    public final vv1.g b;

    @NotNull
    public final tv1.h0 c;
    public m d;

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.storage.h<kotlin.reflect.jvm.internal.impl.name.c, kotlin.reflect.jvm.internal.impl.descriptors.d0> e;

    public c(@NotNull LockBasedStorageManager lockBasedStorageManager, @NotNull vv1.g gVar, @NotNull tv1.h0 h0Var) {
        this.a = lockBasedStorageManager;
        this.b = gVar;
        this.c = h0Var;
        this.e = lockBasedStorageManager.f(new b(this));
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.e0
    @Deprecated(message = "for usages use #packageFragments(FqName) at final point, for impl use #collectPackageFragments(FqName, MutableCollection<PackageFragmentDescriptor>)")
    @NotNull
    public final List<kotlin.reflect.jvm.internal.impl.descriptors.d0> a(@NotNull kotlin.reflect.jvm.internal.impl.name.c fqName) {
        kotlin.jvm.internal.i.f(fqName, "fqName");
        return kotlin.collections.r.h(this.e.invoke(fqName));
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.i0
    public final void b(@NotNull kotlin.reflect.jvm.internal.impl.name.c fqName, @NotNull ArrayList arrayList) {
        kotlin.jvm.internal.i.f(fqName, "fqName");
        xw1.a.a(arrayList, this.e.invoke(fqName));
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.i0
    public final boolean c(@NotNull kotlin.reflect.jvm.internal.impl.name.c fqName) throws IOException {
        InputStream inputStreamA;
        kotlin.reflect.jvm.internal.impl.descriptors.l lVarA;
        kotlin.jvm.internal.i.f(fqName, "fqName");
        kotlin.reflect.jvm.internal.impl.storage.h<kotlin.reflect.jvm.internal.impl.name.c, kotlin.reflect.jvm.internal.impl.descriptors.d0> hVar = this.e;
        if (((LockBasedStorageManager.j) hVar).c(fqName)) {
            lVarA = (kotlin.reflect.jvm.internal.impl.descriptors.d0) hVar.invoke(fqName);
        } else {
            kotlin.reflect.jvm.internal.impl.builtins.jvm.s sVar = (kotlin.reflect.jvm.internal.impl.builtins.jvm.s) this;
            vv1.g gVar = sVar.b;
            if (fqName.c(qv1.n.k)) {
                kotlin.reflect.jvm.internal.impl.serialization.deserialization.builtins.a.m.getClass();
                String strA = kotlin.reflect.jvm.internal.impl.serialization.deserialization.builtins.a.a(fqName);
                gVar.b.getClass();
                inputStreamA = kotlin.reflect.jvm.internal.impl.serialization.deserialization.builtins.d.a(strA);
            } else {
                inputStreamA = null;
            }
            lVarA = inputStreamA != null ? kotlin.reflect.jvm.internal.impl.serialization.deserialization.builtins.c.a.a(fqName, sVar.a, sVar.c, inputStreamA) : null;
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
