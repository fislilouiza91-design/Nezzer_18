package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptySet;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.load.java.structure.LightClassOriginKind;
import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nLazyJavaPackageScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyJavaPackageScope.kt\norg/jetbrains/kotlin/load/java/lazy/descriptors/LazyJavaPackageScope\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,188:1\n1634#2,3:189\n1625#2:192\n1869#2:193\n1870#2:195\n1626#2:196\n774#2:197\n865#2,2:198\n1#3:194\n1#3:200\n*S KotlinDebug\n*F\n+ 1 LazyJavaPackageScope.kt\norg/jetbrains/kotlin/load/java/lazy/descriptors/LazyJavaPackageScope\n*L\n159#1:189,3\n161#1:192\n161#1:193\n161#1:195\n161#1:196\n184#1:197\n184#1:198,2\n161#1:194\n*E\n"})
public final class z extends p0 {

    @NotNull
    public final cw1.t n;

    @NotNull
    public final w o;

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.storage.j<Set<String>> p;

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.storage.h<a, kotlin.reflect.jvm.internal.impl.descriptors.d> q;

    public static final class a {

        @NotNull
        public final kotlin.reflect.jvm.internal.impl.name.f a;

        @Nullable
        public final cw1.g b;

        public a(@NotNull kotlin.reflect.jvm.internal.impl.name.f name, @Nullable cw1.g gVar) {
            kotlin.jvm.internal.i.f(name, "name");
            this.a = name;
            this.b = gVar;
        }

        public final boolean equals(@Nullable Object obj) {
            if (obj instanceof a) {
                return kotlin.jvm.internal.i.a(this.a, ((a) obj).a);
            }
            return false;
        }

        public final int hashCode() {
            return this.a.hashCode();
        }
    }

    public static abstract class b {

        public static final class a extends b {

            @NotNull
            public final kotlin.reflect.jvm.internal.impl.descriptors.d a;

            public a(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.d dVar) {
                this.a = dVar;
            }
        }

        /* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.z$b$b, reason: collision with other inner class name */
        public static final class C0096b extends b {

            @NotNull
            public static final C0096b a = new C0096b();
        }

        public static final class c extends b {

            @NotNull
            public static final c a = new c();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(@NotNull zv1.k kVar, @NotNull cw1.t tVar, @NotNull w ownerDescriptor) {
        super(null, kVar);
        kotlin.jvm.internal.i.f(ownerDescriptor, "ownerDescriptor");
        this.n = tVar;
        this.o = ownerDescriptor;
        LockBasedStorageManager lockBasedStorageManager = kVar.a.a;
        x xVar = new x(this, kVar);
        lockBasedStorageManager.getClass();
        this.p = new LockBasedStorageManager.f(lockBasedStorageManager, xVar);
        this.q = lockBasedStorageManager.f(new y(this, kVar));
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.h0, nw1.k, nw1.j
    @NotNull
    public final Collection b(@NotNull kotlin.reflect.jvm.internal.impl.name.f name, @NotNull NoLookupLocation location) {
        kotlin.jvm.internal.i.f(name, "name");
        kotlin.jvm.internal.i.f(location, "location");
        return EmptyList.INSTANCE;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.h0, nw1.k, nw1.m
    @NotNull
    public final Collection<kotlin.reflect.jvm.internal.impl.descriptors.i> d(@NotNull nw1.d kindFilter, @NotNull kv1.l<? super kotlin.reflect.jvm.internal.impl.name.f, Boolean> lVar) {
        kotlin.jvm.internal.i.f(kindFilter, "kindFilter");
        if (!kindFilter.a(nw1.d.l | nw1.d.e)) {
            return EmptyList.INSTANCE;
        }
        Collection<kotlin.reflect.jvm.internal.impl.descriptors.i> collectionInvoke = this.d.invoke();
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionInvoke) {
            kotlin.reflect.jvm.internal.impl.descriptors.i iVar = (kotlin.reflect.jvm.internal.impl.descriptors.i) obj;
            if (iVar instanceof kotlin.reflect.jvm.internal.impl.descriptors.d) {
                kotlin.reflect.jvm.internal.impl.name.f name = ((kotlin.reflect.jvm.internal.impl.descriptors.d) iVar).getName();
                kotlin.jvm.internal.i.e(name, "getName(...)");
                if (lVar.invoke(name).booleanValue()) {
                    arrayList.add(obj);
                }
            }
        }
        return arrayList;
    }

    @Override // nw1.k, nw1.m
    public final kotlin.reflect.jvm.internal.impl.descriptors.f e(kotlin.reflect.jvm.internal.impl.name.f name, xv1.b location) {
        kotlin.jvm.internal.i.f(name, "name");
        kotlin.jvm.internal.i.f(location, "location");
        return v(name, null);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.h0
    @NotNull
    public final Set h(@NotNull nw1.d kindFilter, @Nullable nw1.i iVar) {
        kv1.l lVar;
        kotlin.jvm.internal.i.f(kindFilter, "kindFilter");
        if (!kindFilter.a(nw1.d.e)) {
            return EmptySet.INSTANCE;
        }
        Set<String> setInvoke = this.p.invoke();
        if (setInvoke != null) {
            lVar = iVar;
            HashSet hashSet = new HashSet();
            Iterator<T> it = setInvoke.iterator();
            while (it.hasNext()) {
                hashSet.add(kotlin.reflect.jvm.internal.impl.name.f.i((String) it.next()));
            }
            return hashSet;
        }
        if (iVar == null) {
            lVar = xw1.d.a;
        }
        EmptyList<cw1.g> emptyListV = this.n.v(lVar);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (cw1.g gVar : emptyListV) {
            gVar.getClass();
            kotlin.reflect.jvm.internal.impl.name.f name = LightClassOriginKind.SOURCE == null ? null : gVar.getName();
            if (name != null) {
                linkedHashSet.add(name);
            }
        }
        return linkedHashSet;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.h0
    @NotNull
    public final Set i(@NotNull nw1.d kindFilter, @Nullable nw1.i iVar) {
        kotlin.jvm.internal.i.f(kindFilter, "kindFilter");
        return EmptySet.INSTANCE;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.h0
    @NotNull
    public final kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.b k() {
        return kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.b.a.a;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.h0
    public final void m(@NotNull LinkedHashSet linkedHashSet, @NotNull kotlin.reflect.jvm.internal.impl.name.f name) {
        kotlin.jvm.internal.i.f(name, "name");
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.h0
    @NotNull
    public final Set o(@NotNull nw1.d kindFilter) {
        kotlin.jvm.internal.i.f(kindFilter, "kindFilter");
        return EmptySet.INSTANCE;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.h0
    public final kotlin.reflect.jvm.internal.impl.descriptors.i q() {
        return this.o;
    }

    public final kotlin.reflect.jvm.internal.impl.descriptors.d v(kotlin.reflect.jvm.internal.impl.name.f name, cw1.g gVar) {
        kotlin.reflect.jvm.internal.impl.name.f fVar = kotlin.reflect.jvm.internal.impl.name.h.a;
        kotlin.jvm.internal.i.f(name, "name");
        String strB = name.b();
        kotlin.jvm.internal.i.e(strB, "asString(...)");
        if (strB.length() <= 0 || name.b) {
            return null;
        }
        Set<String> setInvoke = this.p.invoke();
        if (gVar == null && setInvoke != null && !setInvoke.contains(name.b())) {
            return null;
        }
        return this.q.invoke(new a(name, gVar));
    }

    public final gw1.c w() {
        this.b.a.d.c().c.getClass();
        return gw1.c.g;
    }
}
