package nw1;

import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptySet;
import kotlin.collections.v;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.t0;
import kotlin.reflect.jvm.internal.impl.descriptors.x;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nChainedMemberScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChainedMemberScope.kt\norg/jetbrains/kotlin/resolve/scopes/ChainedMemberScope\n+ 2 scopeUtils.kt\norg/jetbrains/kotlin/util/collectionUtils/ScopeUtilsKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,91:1\n92#2,14:92\n47#2,11:106\n47#2,11:117\n47#2,11:128\n10557#3,5:139\n10557#3,5:144\n13472#3,2:149\n*S KotlinDebug\n*F\n+ 1 ChainedMemberScope.kt\norg/jetbrains/kotlin/resolve/scopes/ChainedMemberScope\n*L\n35#1:92,14\n38#1:106,11\n41#1:117,11\n44#1:128,11\n46#1:139,5\n47#1:144,5\n51#1:149,2\n*E\n"})
public final class b implements j {

    @NotNull
    public final String b;

    @NotNull
    public final j[] c;

    @SourceDebugExtension({"SMAP\nChainedMemberScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChainedMemberScope.kt\norg/jetbrains/kotlin/resolve/scopes/ChainedMemberScope$Companion\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,91:1\n37#2:92\n36#2,3:93\n*S KotlinDebug\n*F\n+ 1 ChainedMemberScope.kt\norg/jetbrains/kotlin/resolve/scopes/ChainedMemberScope$Companion\n*L\n87#1:92\n87#1:93,3\n*E\n"})
    public static final class a {
        @NotNull
        public static j a(@NotNull String debugName, @NotNull Iterable scopes) {
            kotlin.jvm.internal.i.f(debugName, "debugName");
            kotlin.jvm.internal.i.f(scopes, "scopes");
            xw1.f fVar = new xw1.f();
            Iterator it = scopes.iterator();
            while (it.hasNext()) {
                j jVar = (j) it.next();
                if (jVar != j.b.b) {
                    if (jVar instanceof b) {
                        v.r(fVar, ((b) jVar).c);
                    } else {
                        fVar.add(jVar);
                    }
                }
            }
            int i = fVar.a;
            if (i != 0) {
                return i != 1 ? new b(debugName, (j[]) fVar.toArray(new j[0])) : (j) fVar.get(0);
            }
            return j.b.b;
        }
    }

    public b(String str, j[] jVarArr) {
        this.b = str;
        this.c = jVarArr;
    }

    @Override // nw1.j
    @NotNull
    public final Set<kotlin.reflect.jvm.internal.impl.name.f> a() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (j jVar : this.c) {
            v.q(linkedHashSet, jVar.a());
        }
        return linkedHashSet;
    }

    @Override // nw1.j
    @NotNull
    public final Collection b(@NotNull kotlin.reflect.jvm.internal.impl.name.f name, @NotNull NoLookupLocation location) {
        kotlin.jvm.internal.i.f(name, "name");
        kotlin.jvm.internal.i.f(location, "location");
        j[] jVarArr = this.c;
        int length = jVarArr.length;
        if (length == 0) {
            return EmptyList.INSTANCE;
        }
        if (length == 1) {
            return jVarArr[0].b(name, location);
        }
        Collection collectionA = null;
        for (j jVar : jVarArr) {
            collectionA = ww1.a.a(collectionA, jVar.b(name, location));
        }
        return collectionA == null ? EmptySet.INSTANCE : collectionA;
    }

    @Override // nw1.j
    @NotNull
    public final Set<kotlin.reflect.jvm.internal.impl.name.f> c() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (j jVar : this.c) {
            v.q(linkedHashSet, jVar.c());
        }
        return linkedHashSet;
    }

    @Override // nw1.m
    @NotNull
    public final Collection<kotlin.reflect.jvm.internal.impl.descriptors.i> d(@NotNull d kindFilter, @NotNull kv1.l<? super kotlin.reflect.jvm.internal.impl.name.f, Boolean> lVar) {
        kotlin.jvm.internal.i.f(kindFilter, "kindFilter");
        j[] jVarArr = this.c;
        int length = jVarArr.length;
        if (length == 0) {
            return EmptyList.INSTANCE;
        }
        if (length == 1) {
            return jVarArr[0].d(kindFilter, lVar);
        }
        Collection<kotlin.reflect.jvm.internal.impl.descriptors.i> collectionA = null;
        for (j jVar : jVarArr) {
            collectionA = ww1.a.a(collectionA, jVar.d(kindFilter, lVar));
        }
        return collectionA == null ? EmptySet.INSTANCE : collectionA;
    }

    @Override // nw1.m
    @Nullable
    public final kotlin.reflect.jvm.internal.impl.descriptors.f e(@NotNull kotlin.reflect.jvm.internal.impl.name.f name, @NotNull xv1.b location) {
        kotlin.jvm.internal.i.f(name, "name");
        kotlin.jvm.internal.i.f(location, "location");
        kotlin.reflect.jvm.internal.impl.descriptors.f fVar = null;
        for (j jVar : this.c) {
            kotlin.reflect.jvm.internal.impl.descriptors.f fVarE = jVar.e(name, location);
            if (fVarE != null) {
                if (!(fVarE instanceof kotlin.reflect.jvm.internal.impl.descriptors.g) || !((x) fVarE).b0()) {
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
        j[] jVarArr = this.c;
        kotlin.jvm.internal.i.f(jVarArr, "<this>");
        return l.a(jVarArr.length == 0 ? EmptyList.INSTANCE : new kotlin.collections.n(jVarArr));
    }

    @Override // nw1.j
    @NotNull
    public final Collection<t0> g(@NotNull kotlin.reflect.jvm.internal.impl.name.f name, @NotNull xv1.b location) {
        kotlin.jvm.internal.i.f(name, "name");
        kotlin.jvm.internal.i.f(location, "location");
        j[] jVarArr = this.c;
        int length = jVarArr.length;
        if (length == 0) {
            return EmptyList.INSTANCE;
        }
        if (length == 1) {
            return jVarArr[0].g(name, location);
        }
        Collection<t0> collectionA = null;
        for (j jVar : jVarArr) {
            collectionA = ww1.a.a(collectionA, jVar.g(name, location));
        }
        return collectionA == null ? EmptySet.INSTANCE : collectionA;
    }

    @NotNull
    public final String toString() {
        return this.b;
    }
}
