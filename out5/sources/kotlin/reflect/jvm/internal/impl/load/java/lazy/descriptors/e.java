package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import java.util.Collection;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptySet;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.t0;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nJvmPackageScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JvmPackageScope.kt\norg/jetbrains/kotlin/load/java/lazy/descriptors/JvmPackageScope\n+ 2 scopeUtils.kt\norg/jetbrains/kotlin/util/collectionUtils/ScopeUtilsKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,109:1\n92#2,14:110\n60#2,5:124\n60#2,5:129\n60#2,5:134\n10557#3,5:139\n10557#3,5:144\n1617#4,9:149\n1869#4:158\n1870#4:160\n1626#4:161\n1#5:159\n37#6:162\n36#6,3:163\n*S KotlinDebug\n*F\n+ 1 JvmPackageScope.kt\norg/jetbrains/kotlin/load/java/lazy/descriptors/JvmPackageScope\n*L\n58#1:110,14\n63#1:124,5\n68#1:129,5\n74#1:134,5\n76#1:139,5\n80#1:144,5\n46#1:149,9\n46#1:158\n46#1:160\n46#1:161\n46#1:159\n49#1:162\n49#1:163,3\n*E\n"})
public final class e implements nw1.j {
    public static final /* synthetic */ kotlin.reflect.l<Object>[] f = {kotlin.jvm.internal.l.a.property1(new PropertyReference1Impl(e.class, "kotlinScopes", "getKotlinScopes()[Lorg/jetbrains/kotlin/resolve/scopes/MemberScope;", 0))};

    @NotNull
    public final zv1.k b;

    @NotNull
    public final w c;

    @NotNull
    public final z d;

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.storage.i e;

    public e(@NotNull zv1.k kVar, @NotNull cw1.t tVar, @NotNull w packageFragment) {
        kotlin.jvm.internal.i.f(packageFragment, "packageFragment");
        this.b = kVar;
        this.c = packageFragment;
        this.d = new z(kVar, tVar, packageFragment);
        LockBasedStorageManager lockBasedStorageManager = kVar.a.a;
        d dVar = new d(this);
        lockBasedStorageManager.getClass();
        this.e = new LockBasedStorageManager.h(lockBasedStorageManager, dVar);
    }

    @Override // nw1.j
    @NotNull
    public final Set<kotlin.reflect.jvm.internal.impl.name.f> a() {
        nw1.j[] jVarArrH = h();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (nw1.j jVar : jVarArrH) {
            kotlin.collections.v.q(linkedHashSet, jVar.a());
        }
        linkedHashSet.addAll(this.d.a());
        return linkedHashSet;
    }

    @Override // nw1.j
    @NotNull
    public final Collection b(@NotNull kotlin.reflect.jvm.internal.impl.name.f name, @NotNull NoLookupLocation location) {
        kotlin.jvm.internal.i.f(name, "name");
        kotlin.jvm.internal.i.f(location, "location");
        i(name, location);
        nw1.j[] jVarArrH = h();
        Collection collectionB = this.d.b(name, location);
        for (nw1.j jVar : jVarArrH) {
            collectionB = ww1.a.a(collectionB, jVar.b(name, location));
        }
        return collectionB == null ? EmptySet.INSTANCE : collectionB;
    }

    @Override // nw1.j
    @NotNull
    public final Set<kotlin.reflect.jvm.internal.impl.name.f> c() {
        nw1.j[] jVarArrH = h();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (nw1.j jVar : jVarArrH) {
            kotlin.collections.v.q(linkedHashSet, jVar.c());
        }
        linkedHashSet.addAll(this.d.c());
        return linkedHashSet;
    }

    @Override // nw1.m
    @NotNull
    public final Collection<kotlin.reflect.jvm.internal.impl.descriptors.i> d(@NotNull nw1.d kindFilter, @NotNull kv1.l<? super kotlin.reflect.jvm.internal.impl.name.f, Boolean> lVar) {
        kotlin.jvm.internal.i.f(kindFilter, "kindFilter");
        nw1.j[] jVarArrH = h();
        Collection<kotlin.reflect.jvm.internal.impl.descriptors.i> collectionD = this.d.d(kindFilter, lVar);
        for (nw1.j jVar : jVarArrH) {
            collectionD = ww1.a.a(collectionD, jVar.d(kindFilter, lVar));
        }
        return collectionD == null ? EmptySet.INSTANCE : collectionD;
    }

    @Override // nw1.m
    @Nullable
    public final kotlin.reflect.jvm.internal.impl.descriptors.f e(@NotNull kotlin.reflect.jvm.internal.impl.name.f name, @NotNull xv1.b location) {
        kotlin.jvm.internal.i.f(name, "name");
        kotlin.jvm.internal.i.f(location, "location");
        i(name, location);
        z zVar = this.d;
        zVar.getClass();
        kotlin.reflect.jvm.internal.impl.descriptors.f fVar = null;
        kotlin.reflect.jvm.internal.impl.descriptors.d dVarV = zVar.v(name, null);
        if (dVarV != null) {
            return dVarV;
        }
        for (nw1.j jVar : h()) {
            kotlin.reflect.jvm.internal.impl.descriptors.f fVarE = jVar.e(name, location);
            if (fVarE != null) {
                if (!(fVarE instanceof kotlin.reflect.jvm.internal.impl.descriptors.g) || !((kotlin.reflect.jvm.internal.impl.descriptors.x) fVarE).b0()) {
                    return fVarE;
                }
                if (fVar == null) {
                    fVar = fVarE;
                }
            }
        }
        return fVar;
    }

    @Override // nw1.j
    @Nullable
    public final Set<kotlin.reflect.jvm.internal.impl.name.f> f() {
        nw1.j[] jVarArrH = h();
        kotlin.jvm.internal.i.f(jVarArrH, "<this>");
        HashSet hashSetA = nw1.l.a(jVarArrH.length == 0 ? EmptyList.INSTANCE : new kotlin.collections.n(jVarArrH));
        if (hashSetA == null) {
            return null;
        }
        hashSetA.addAll(this.d.f());
        return hashSetA;
    }

    @Override // nw1.j
    @NotNull
    public final Collection<t0> g(@NotNull kotlin.reflect.jvm.internal.impl.name.f name, @NotNull xv1.b location) {
        kotlin.jvm.internal.i.f(name, "name");
        kotlin.jvm.internal.i.f(location, "location");
        i(name, location);
        nw1.j[] jVarArrH = h();
        Collection<t0> collectionG = this.d.g(name, location);
        for (nw1.j jVar : jVarArrH) {
            collectionG = ww1.a.a(collectionG, jVar.g(name, location));
        }
        return collectionG == null ? EmptySet.INSTANCE : collectionG;
    }

    public final nw1.j[] h() {
        return (nw1.j[]) kotlin.reflect.jvm.internal.impl.storage.m.a(this.e, f[0]);
    }

    public final void i(@NotNull kotlin.reflect.jvm.internal.impl.name.f name, @NotNull xv1.b location) {
        kotlin.jvm.internal.i.f(name, "name");
        kotlin.jvm.internal.i.f(location, "location");
        zv1.d dVar = this.b.a;
        wv1.a.b(dVar.n, location, this.c, name);
    }

    @NotNull
    public final String toString() {
        return "scope for " + this.c;
    }
}
