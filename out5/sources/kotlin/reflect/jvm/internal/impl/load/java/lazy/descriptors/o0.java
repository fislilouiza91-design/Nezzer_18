package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.EmptySet;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nLazyJavaStaticClassScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyJavaStaticClassScope.kt\norg/jetbrains/kotlin/load/java/lazy/descriptors/LazyJavaStaticClassScope\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,171:1\n1491#2:172\n1516#2,3:173\n1519#2,3:183\n1563#2:192\n1634#2,3:193\n384#3,7:176\n77#4:186\n97#4,5:187\n*S KotlinDebug\n*F\n+ 1 LazyJavaStaticClassScope.kt\norg/jetbrains/kotlin/load/java/lazy/descriptors/LazyJavaStaticClassScope\n*L\n112#1:172\n112#1:173,3\n112#1:183,3\n168#1:192\n168#1:193,3\n112#1:176,7\n114#1:186\n114#1:187,5\n*E\n"})
public final class o0 extends p0 {
    public static final /* synthetic */ int p = 0;

    @NotNull
    public final cw1.g n;

    @NotNull
    public final m o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(@NotNull zv1.k kVar, @NotNull cw1.g jClass, @NotNull m mVar) {
        super(null, kVar);
        kotlin.jvm.internal.i.f(jClass, "jClass");
        this.n = jClass;
        this.o = mVar;
    }

    public static kotlin.reflect.jvm.internal.impl.descriptors.n0 v(kotlin.reflect.jvm.internal.impl.descriptors.n0 n0Var) {
        if (n0Var.getKind().isReal()) {
            return n0Var;
        }
        Collection<? extends CallableMemberDescriptor> collectionK = n0Var.k();
        kotlin.jvm.internal.i.e(collectionK, "getOverriddenDescriptors(...)");
        Collection<? extends CallableMemberDescriptor> collection = collectionK;
        ArrayList arrayList = new ArrayList(kotlin.collections.s.m(collection));
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            kotlin.reflect.jvm.internal.impl.descriptors.n0 n0Var2 = (kotlin.reflect.jvm.internal.impl.descriptors.n0) it.next();
            kotlin.jvm.internal.i.c(n0Var2);
            arrayList.add(v(n0Var2));
        }
        return (kotlin.reflect.jvm.internal.impl.descriptors.n0) kotlin.collections.y.Z(kotlin.collections.y.B(arrayList));
    }

    @Override // nw1.k, nw1.m
    @Nullable
    public final kotlin.reflect.jvm.internal.impl.descriptors.f e(@NotNull kotlin.reflect.jvm.internal.impl.name.f name, @NotNull xv1.b location) {
        kotlin.jvm.internal.i.f(name, "name");
        kotlin.jvm.internal.i.f(location, "location");
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.h0
    @NotNull
    public final Set h(@NotNull nw1.d kindFilter, @Nullable nw1.i iVar) {
        kotlin.jvm.internal.i.f(kindFilter, "kindFilter");
        return EmptySet.INSTANCE;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.h0
    @NotNull
    public final Set i(@NotNull nw1.d kindFilter, @Nullable nw1.i iVar) {
        kotlin.jvm.internal.i.f(kindFilter, "kindFilter");
        Set setL0 = kotlin.collections.y.l0(this.e.invoke().a());
        m mVar = this.o;
        o0 o0VarB = kotlin.reflect.jvm.internal.impl.load.java.descriptors.g.b(mVar);
        Set<kotlin.reflect.jvm.internal.impl.name.f> setA = o0VarB != null ? o0VarB.a() : null;
        if (setA == null) {
            setA = EmptySet.INSTANCE;
        }
        setL0.addAll(setA);
        if (this.n.p()) {
            setL0.addAll(kotlin.collections.r.g(qv1.n.c, qv1.n.a));
        }
        zv1.k kVar = this.b;
        setL0.addAll(kVar.a.x.e(mVar, kVar));
        return setL0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.h0
    public final void j(@NotNull ArrayList arrayList, @NotNull kotlin.reflect.jvm.internal.impl.name.f name) {
        kotlin.jvm.internal.i.f(name, "name");
        zv1.k kVar = this.b;
        zv1.d dVar = kVar.a;
        dVar.x.c(this.o, name, arrayList, kVar);
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.h0
    public final b k() {
        return new a(this.n, i0.a);
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.h0
    public final void m(@NotNull LinkedHashSet linkedHashSet, @NotNull kotlin.reflect.jvm.internal.impl.name.f name) {
        kotlin.jvm.internal.i.f(name, "name");
        m mVar = this.o;
        o0 o0VarB = kotlin.reflect.jvm.internal.impl.load.java.descriptors.g.b(mVar);
        Collection collectionM0 = o0VarB == null ? EmptySet.INSTANCE : kotlin.collections.y.m0(o0VarB.g(name, NoLookupLocation.WHEN_GET_SUPER_MEMBERS));
        zv1.d dVar = this.b.a;
        linkedHashSet.addAll(yv1.b.e(name, collectionM0, linkedHashSet, this.o, dVar.f, dVar.u.e));
        if (this.n.p()) {
            if (name.equals(qv1.n.c)) {
                linkedHashSet.add(iw1.g.f(mVar));
            } else if (name.equals(qv1.n.a)) {
                linkedHashSet.add(iw1.g.g(mVar));
            }
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.p0, kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.h0
    public final void n(@NotNull ArrayList arrayList, @NotNull kotlin.reflect.jvm.internal.impl.name.f name) {
        kotlin.jvm.internal.i.f(name, "name");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        k0 k0Var = new k0(name);
        m mVar = this.o;
        xw1.b.b(kotlin.collections.q.b(mVar), l0.a, new n0(mVar, linkedHashSet, k0Var));
        boolean zIsEmpty = arrayList.isEmpty();
        zv1.k kVar = this.b;
        if (zIsEmpty) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj : linkedHashSet) {
                kotlin.reflect.jvm.internal.impl.descriptors.n0 n0VarV = v((kotlin.reflect.jvm.internal.impl.descriptors.n0) obj);
                Object arrayList2 = linkedHashMap.get(n0VarV);
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                    linkedHashMap.put(n0VarV, arrayList2);
                }
                ((List) arrayList2).add(obj);
            }
            ArrayList arrayList3 = new ArrayList();
            Iterator it = linkedHashMap.entrySet().iterator();
            while (it.hasNext()) {
                Collection collection = (Collection) ((Map.Entry) it.next()).getValue();
                zv1.d dVar = kVar.a;
                kotlin.collections.v.q(arrayList3, yv1.b.e(name, collection, arrayList, this.o, dVar.f, dVar.u.e));
            }
            arrayList.addAll(arrayList3);
        } else {
            zv1.d dVar2 = kVar.a;
            arrayList.addAll(yv1.b.e(name, linkedHashSet, arrayList, this.o, dVar2.f, dVar2.u.e));
        }
        if (this.n.p() && name.equals(qv1.n.b)) {
            xw1.a.a(arrayList, iw1.g.e(mVar));
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.h0
    @NotNull
    public final Set o(@NotNull nw1.d kindFilter) {
        kotlin.jvm.internal.i.f(kindFilter, "kindFilter");
        Set setL0 = kotlin.collections.y.l0(this.e.invoke().c());
        j0 j0Var = j0.a;
        m mVar = this.o;
        xw1.b.b(kotlin.collections.q.b(mVar), l0.a, new n0(mVar, setL0, j0Var));
        if (this.n.p()) {
            setL0.add(qv1.n.b);
        }
        return setL0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.h0
    public final kotlin.reflect.jvm.internal.impl.descriptors.i q() {
        return this.o;
    }
}
