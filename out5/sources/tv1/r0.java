package tv1;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptySet;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class r0 extends nw1.k {

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.descriptors.z b;

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.name.c c;

    public r0(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.z moduleDescriptor, @NotNull kotlin.reflect.jvm.internal.impl.name.c fqName) {
        kotlin.jvm.internal.i.f(moduleDescriptor, "moduleDescriptor");
        kotlin.jvm.internal.i.f(fqName, "fqName");
        this.b = moduleDescriptor;
        this.c = fqName;
    }

    @Override // nw1.k, nw1.m
    @NotNull
    public final Collection<kotlin.reflect.jvm.internal.impl.descriptors.i> d(@NotNull nw1.d kindFilter, @NotNull kv1.l<? super kotlin.reflect.jvm.internal.impl.name.f, Boolean> lVar) {
        kotlin.jvm.internal.i.f(kindFilter, "kindFilter");
        if (!kindFilter.a(nw1.d.h)) {
            return EmptyList.INSTANCE;
        }
        kotlin.reflect.jvm.internal.impl.name.c cVar = this.c;
        if (cVar.a.c()) {
            if (kindFilter.a.contains(nw1.c.b.a)) {
                return EmptyList.INSTANCE;
            }
        }
        kotlin.reflect.jvm.internal.impl.descriptors.z zVar = this.b;
        Collection<kotlin.reflect.jvm.internal.impl.name.c> collectionM = zVar.m(cVar, lVar);
        ArrayList arrayList = new ArrayList(collectionM.size());
        Iterator<kotlin.reflect.jvm.internal.impl.name.c> it = collectionM.iterator();
        while (it.hasNext()) {
            kotlin.reflect.jvm.internal.impl.name.f fVarF = it.next().a.f();
            if (lVar.invoke(fVarF).booleanValue()) {
                kotlin.reflect.jvm.internal.impl.descriptors.j0 j0Var = null;
                if (!fVarF.b) {
                    kotlin.reflect.jvm.internal.impl.descriptors.j0 j0VarC0 = zVar.c0(cVar.a(fVarF));
                    if (!j0VarC0.isEmpty()) {
                        j0Var = j0VarC0;
                    }
                }
                xw1.a.a(arrayList, j0Var);
            }
        }
        return arrayList;
    }

    @Override // nw1.k, nw1.j
    @NotNull
    public final Set<kotlin.reflect.jvm.internal.impl.name.f> f() {
        return EmptySet.INSTANCE;
    }

    @NotNull
    public final String toString() {
        return "subpackages of " + this.c + " from " + this.b;
    }
}
