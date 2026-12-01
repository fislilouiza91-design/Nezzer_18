package zv1;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Deprecated;
import kotlin.InitializedLazyImpl;
import kotlin.collections.EmptyList;
import kotlin.collections.q;
import kotlin.reflect.jvm.internal.impl.descriptors.i0;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.y;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.w;
import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class j implements i0 {

    @NotNull
    public final k a;

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.storage.a<kotlin.reflect.jvm.internal.impl.name.c, w> b;

    public j(@NotNull d dVar) {
        this.a = new k(dVar, o.a.a, new InitializedLazyImpl(null));
        this.b = dVar.a.d();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.e0
    @Deprecated(message = "for usages use #packageFragments(FqName) at final point, for impl use #collectPackageFragments(FqName, MutableCollection<PackageFragmentDescriptor>)")
    @NotNull
    public final List<w> a(@NotNull kotlin.reflect.jvm.internal.impl.name.c fqName) {
        kotlin.jvm.internal.i.f(fqName, "fqName");
        return q.b(d(fqName));
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.i0
    public final void b(@NotNull kotlin.reflect.jvm.internal.impl.name.c fqName, @NotNull ArrayList arrayList) {
        kotlin.jvm.internal.i.f(fqName, "fqName");
        arrayList.add(d(fqName));
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.i0
    public final boolean c(@NotNull kotlin.reflect.jvm.internal.impl.name.c fqName) {
        kotlin.jvm.internal.i.f(fqName, "fqName");
        this.a.a.b.getClass();
        new y(fqName);
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final w d(kotlin.reflect.jvm.internal.impl.name.c fqName) throws Throwable {
        this.a.a.b.getClass();
        kotlin.jvm.internal.i.f(fqName, "fqName");
        i iVar = new i(this, new y(fqName));
        LockBasedStorageManager.b bVar = (LockBasedStorageManager.b) this.b;
        bVar.getClass();
        V vInvoke = bVar.invoke(new LockBasedStorageManager.e(fqName, iVar));
        if (vInvoke != 0) {
            return (w) vInvoke;
        }
        LockBasedStorageManager.b.a(3);
        throw null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.e0
    public final Collection m(kotlin.reflect.jvm.internal.impl.name.c fqName, kv1.l lVar) {
        kotlin.jvm.internal.i.f(fqName, "fqName");
        List<kotlin.reflect.jvm.internal.impl.name.c> listInvoke = d(fqName).l.invoke();
        if (listInvoke == null) {
            listInvoke = EmptyList.INSTANCE;
        }
        return listInvoke;
    }

    @NotNull
    public final String toString() {
        return "LazyJavaPackageFragmentProvider of module " + this.a.a.o;
    }
}
