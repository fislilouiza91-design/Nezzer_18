package nw1;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Set;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.y0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nInnerClassesScopeWrapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InnerClassesScopeWrapper.kt\norg/jetbrains/kotlin/resolve/scopes/InnerClassesScopeWrapper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,55:1\n808#2,11:56\n*S KotlinDebug\n*F\n+ 1 InnerClassesScopeWrapper.kt\norg/jetbrains/kotlin/resolve/scopes/InnerClassesScopeWrapper\n*L\n35#1:56,11\n*E\n"})
public final class g extends k {

    @NotNull
    public final j b;

    public g(@NotNull j workerScope) {
        kotlin.jvm.internal.i.f(workerScope, "workerScope");
        this.b = workerScope;
    }

    @Override // nw1.k, nw1.j
    @NotNull
    public final Set<kotlin.reflect.jvm.internal.impl.name.f> a() {
        return this.b.a();
    }

    @Override // nw1.k, nw1.j
    @NotNull
    public final Set<kotlin.reflect.jvm.internal.impl.name.f> c() {
        return this.b.c();
    }

    @Override // nw1.k, nw1.m
    public final Collection d(d kindFilter, kv1.l lVar) {
        Collection collection;
        kotlin.jvm.internal.i.f(kindFilter, "kindFilter");
        int i = d.l & kindFilter.b;
        d dVar = i == 0 ? null : new d(i, kindFilter.a);
        if (dVar == null) {
            collection = EmptyList.INSTANCE;
        } else {
            Collection<kotlin.reflect.jvm.internal.impl.descriptors.i> collectionD = this.b.d(dVar, lVar);
            ArrayList arrayList = new ArrayList();
            for (Object obj : collectionD) {
                if (obj instanceof kotlin.reflect.jvm.internal.impl.descriptors.g) {
                    arrayList.add(obj);
                }
            }
            collection = arrayList;
        }
        return collection;
    }

    @Override // nw1.k, nw1.m
    @Nullable
    public final kotlin.reflect.jvm.internal.impl.descriptors.f e(@NotNull kotlin.reflect.jvm.internal.impl.name.f name, @NotNull xv1.b location) {
        kotlin.jvm.internal.i.f(name, "name");
        kotlin.jvm.internal.i.f(location, "location");
        kotlin.reflect.jvm.internal.impl.descriptors.f fVarE = this.b.e(name, location);
        if (fVarE != null) {
            kotlin.reflect.jvm.internal.impl.descriptors.d dVar = fVarE instanceof kotlin.reflect.jvm.internal.impl.descriptors.d ? (kotlin.reflect.jvm.internal.impl.descriptors.d) fVarE : null;
            if (dVar != null) {
                return dVar;
            }
            if (fVarE instanceof y0) {
                return (y0) fVarE;
            }
        }
        return null;
    }

    @Override // nw1.k, nw1.j
    @Nullable
    public final Set<kotlin.reflect.jvm.internal.impl.name.f> f() {
        return this.b.f();
    }

    @NotNull
    public final String toString() {
        return "Classes from " + this.b;
    }
}
