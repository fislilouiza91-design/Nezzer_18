package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.f1;
import kotlin.reflect.jvm.internal.impl.descriptors.t0;
import kotlin.reflect.jvm.internal.impl.descriptors.z0;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaMethodDescriptor;
import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import kotlin.reflect.jvm.internal.impl.types.TypeUsage;
import kotlin.reflect.jvm.internal.impl.types.s1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tv1.x0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nLazyJavaScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyJavaScope.kt\norg/jetbrains/kotlin/load/java/lazy/descriptors/LazyJavaScope\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,408:1\n1491#2:409\n1516#2,3:410\n1519#2,3:420\n1563#2:423\n1634#2,3:424\n1563#2:427\n1634#2,3:428\n384#3,7:413\n*S KotlinDebug\n*F\n+ 1 LazyJavaScope.kt\norg/jetbrains/kotlin/load/java/lazy/descriptors/LazyJavaScope\n*L\n129#1:409\n129#1:410,3\n129#1:420,3\n165#1:423\n165#1:424,3\n212#1:427\n212#1:428,3\n129#1:413,7\n*E\n"})
public abstract class h0 extends nw1.k {
    public static final /* synthetic */ kotlin.reflect.l<Object>[] m;

    @NotNull
    public final zv1.k b;

    @Nullable
    public final v c;

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.storage.i<Collection<kotlin.reflect.jvm.internal.impl.descriptors.i>> d;

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.storage.i<kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.b> e;

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.storage.g<kotlin.reflect.jvm.internal.impl.name.f, Collection<t0>> f;

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.storage.h<kotlin.reflect.jvm.internal.impl.name.f, kotlin.reflect.jvm.internal.impl.descriptors.n0> g;

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.storage.g<kotlin.reflect.jvm.internal.impl.name.f, Collection<t0>> h;

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.storage.i i;

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.storage.i j;

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.storage.i k;

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.storage.g<kotlin.reflect.jvm.internal.impl.name.f, List<kotlin.reflect.jvm.internal.impl.descriptors.n0>> l;

    public static final class a {

        @NotNull
        public final kotlin.reflect.jvm.internal.impl.types.e0 a;

        @NotNull
        public final List<f1> b;

        @NotNull
        public final ArrayList c;

        @NotNull
        public final List<String> d;

        public a(@NotNull kotlin.reflect.jvm.internal.impl.types.e0 e0Var, @NotNull List valueParameters, @NotNull ArrayList arrayList, @NotNull List errors) {
            kotlin.jvm.internal.i.f(valueParameters, "valueParameters");
            kotlin.jvm.internal.i.f(errors, "errors");
            this.a = e0Var;
            this.b = valueParameters;
            this.c = arrayList;
            this.d = errors;
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.a.equals(aVar.a) && kotlin.jvm.internal.i.a(this.b, aVar.b) && this.c.equals(aVar.c) && kotlin.jvm.internal.i.a(this.d, aVar.d);
        }

        public final int hashCode() {
            return this.d.hashCode() + ((((this.c.hashCode() + android.taobao.windvane.embed.a.b(this.a.hashCode() * 961, 31, this.b)) * 31) + 1237) * 31);
        }

        @NotNull
        public final String toString() {
            StringBuilder sb = new StringBuilder("MethodSignatureData(returnType=");
            sb.append(this.a);
            sb.append(", receiverType=null, valueParameters=");
            sb.append(this.b);
            sb.append(", typeParameters=");
            sb.append(this.c);
            sb.append(", hasStableParameterNames=false, errors=");
            return d20.c.a(sb, this.d, ')');
        }
    }

    public static final class b {

        @NotNull
        public final List<f1> a;
        public final boolean b;

        /* JADX WARN: Multi-variable type inference failed */
        public b(@NotNull List<? extends f1> descriptors, boolean z) {
            kotlin.jvm.internal.i.f(descriptors, "descriptors");
            this.a = descriptors;
            this.b = z;
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(h0.class, "functionNamesLazy", "getFunctionNamesLazy()Ljava/util/Set;", 0);
        kotlin.jvm.internal.m mVar = kotlin.jvm.internal.l.a;
        m = new kotlin.reflect.l[]{mVar.property1(propertyReference1Impl), androidx.core.app.q.c(h0.class, "propertyNamesLazy", "getPropertyNamesLazy()Ljava/util/Set;", 0, mVar), androidx.core.app.q.c(h0.class, "classNamesLazy", "getClassNamesLazy()Ljava/util/Set;", 0, mVar)};
    }

    public h0(@Nullable v vVar, @NotNull zv1.k c) {
        kotlin.jvm.internal.i.f(c, "c");
        this.b = c;
        this.c = vVar;
        LockBasedStorageManager lockBasedStorageManager = c.a.a;
        this.d = lockBasedStorageManager.g(new kotlin.reflect.jvm.internal.z(this, 1), EmptyList.INSTANCE);
        kotlin.reflect.jvm.internal.b0 b0Var = new kotlin.reflect.jvm.internal.b0(this, 1);
        lockBasedStorageManager.getClass();
        this.e = new LockBasedStorageManager.h(lockBasedStorageManager, b0Var);
        this.f = lockBasedStorageManager.e(new c0(this, 0));
        this.g = lockBasedStorageManager.f(new d0(this));
        this.h = lockBasedStorageManager.e(new e0(this));
        kotlin.reflect.jvm.internal.f0 f0Var = new kotlin.reflect.jvm.internal.f0(this, 1);
        lockBasedStorageManager.getClass();
        this.i = new LockBasedStorageManager.h(lockBasedStorageManager, f0Var);
        kotlin.reflect.jvm.internal.g0 g0Var = new kotlin.reflect.jvm.internal.g0(this, 1);
        lockBasedStorageManager.getClass();
        this.j = new LockBasedStorageManager.h(lockBasedStorageManager, g0Var);
        kotlin.reflect.jvm.internal.h0 h0Var = new kotlin.reflect.jvm.internal.h0(this, 1);
        lockBasedStorageManager.getClass();
        this.k = new LockBasedStorageManager.h(lockBasedStorageManager, h0Var);
        this.l = lockBasedStorageManager.e(new f0(this, 0));
    }

    @NotNull
    public static kotlin.reflect.jvm.internal.impl.types.e0 l(@NotNull cw1.q method, @NotNull zv1.k kVar) {
        kotlin.jvm.internal.i.f(method, "method");
        aw1.a aVarA = aw1.b.a(TypeUsage.COMMON, method.f().a.isAnnotation(), null, 6);
        return kVar.d.d(method.y(), aVarA);
    }

    @NotNull
    public static b u(@NotNull zv1.k kVar, @NotNull tv1.z zVar, @NotNull List jValueParameters) {
        Pair pair;
        kotlin.reflect.jvm.internal.impl.name.f name;
        kotlin.jvm.internal.i.f(jValueParameters, "jValueParameters");
        kotlin.collections.b0 b0VarN0 = kotlin.collections.y.n0(jValueParameters);
        ArrayList arrayList = new ArrayList(kotlin.collections.s.m(b0VarN0));
        Iterator it = b0VarN0.iterator();
        boolean z = false;
        boolean z2 = false;
        while (true) {
            kotlin.collections.c0 c0Var = (kotlin.collections.c0) it;
            if (!c0Var.a.hasNext()) {
                return new b(kotlin.collections.y.i0(arrayList), z2);
            }
            kotlin.collections.a0 a0Var = (kotlin.collections.a0) c0Var.next();
            int i = a0Var.a;
            cw1.z zVar2 = (cw1.z) a0Var.b;
            zv1.g gVarA = zv1.h.a(kVar, zVar2);
            aw1.a aVarA = aw1.b.a(TypeUsage.COMMON, z, null, 7);
            boolean zIsVararg = zVar2.isVararg();
            zv1.d dVar = kVar.a;
            aw1.d dVar2 = kVar.d;
            tv1.h0 h0Var = dVar.o;
            if (zIsVararg) {
                cw1.w type = zVar2.getType();
                cw1.f fVar = type instanceof cw1.f ? (cw1.f) type : null;
                if (fVar == null) {
                    throw new AssertionError("Vararg parameter should be an array: " + zVar2);
                }
                s1 s1VarC = dVar2.c(fVar, aVarA, true);
                pair = new Pair(s1VarC, h0Var.d.f(s1VarC));
            } else {
                pair = new Pair(dVar2.d(zVar2.getType(), aVarA), null);
            }
            kotlin.reflect.jvm.internal.impl.types.e0 e0Var = (kotlin.reflect.jvm.internal.impl.types.e0) pair.component1();
            kotlin.reflect.jvm.internal.impl.types.e0 e0Var2 = (kotlin.reflect.jvm.internal.impl.types.e0) pair.component2();
            if (kotlin.jvm.internal.i.a(zVar.getName().b(), "equals") && jValueParameters.size() == 1 && h0Var.d.o().equals(e0Var)) {
                name = kotlin.reflect.jvm.internal.impl.name.f.i("other");
            } else {
                name = zVar2.getName();
                if (name == null) {
                    z2 = true;
                }
                if (name == null) {
                    name = kotlin.reflect.jvm.internal.impl.name.f.i("p" + i);
                }
            }
            arrayList.add(new x0(zVar, null, i, gVarA, name, e0Var, false, false, false, e0Var2, dVar.j.a(zVar2)));
            z = false;
        }
    }

    @Override // nw1.k, nw1.j
    @NotNull
    public final Set<kotlin.reflect.jvm.internal.impl.name.f> a() {
        return (Set) kotlin.reflect.jvm.internal.impl.storage.m.a(this.i, m[0]);
    }

    @Override // nw1.k, nw1.j
    @NotNull
    public Collection b(@NotNull kotlin.reflect.jvm.internal.impl.name.f name, @NotNull NoLookupLocation location) {
        kotlin.jvm.internal.i.f(name, "name");
        kotlin.jvm.internal.i.f(location, "location");
        return !c().contains(name) ? EmptyList.INSTANCE : (Collection) ((LockBasedStorageManager.k) this.l).invoke(name);
    }

    @Override // nw1.k, nw1.j
    @NotNull
    public final Set<kotlin.reflect.jvm.internal.impl.name.f> c() {
        return (Set) kotlin.reflect.jvm.internal.impl.storage.m.a(this.j, m[1]);
    }

    @Override // nw1.k, nw1.m
    @NotNull
    public Collection<kotlin.reflect.jvm.internal.impl.descriptors.i> d(@NotNull nw1.d kindFilter, @NotNull kv1.l<? super kotlin.reflect.jvm.internal.impl.name.f, Boolean> lVar) {
        kotlin.jvm.internal.i.f(kindFilter, "kindFilter");
        return this.d.invoke();
    }

    @Override // nw1.k, nw1.j
    @NotNull
    public final Set<kotlin.reflect.jvm.internal.impl.name.f> f() {
        return (Set) kotlin.reflect.jvm.internal.impl.storage.m.a(this.k, m[2]);
    }

    @Override // nw1.k, nw1.j
    @NotNull
    public Collection<t0> g(@NotNull kotlin.reflect.jvm.internal.impl.name.f name, @NotNull xv1.b location) {
        kotlin.jvm.internal.i.f(name, "name");
        kotlin.jvm.internal.i.f(location, "location");
        return !a().contains(name) ? EmptyList.INSTANCE : (Collection) ((LockBasedStorageManager.k) this.h).invoke(name);
    }

    @NotNull
    public abstract Set h(@NotNull nw1.d dVar, @Nullable nw1.i iVar);

    @NotNull
    public abstract Set i(@NotNull nw1.d dVar, @Nullable nw1.i iVar);

    public void j(@NotNull ArrayList arrayList, @NotNull kotlin.reflect.jvm.internal.impl.name.f name) {
        kotlin.jvm.internal.i.f(name, "name");
    }

    @NotNull
    public abstract kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.b k();

    public abstract void m(@NotNull LinkedHashSet linkedHashSet, @NotNull kotlin.reflect.jvm.internal.impl.name.f fVar);

    public abstract void n(@NotNull ArrayList arrayList, @NotNull kotlin.reflect.jvm.internal.impl.name.f fVar);

    @NotNull
    public abstract Set o(@NotNull nw1.d dVar);

    @Nullable
    public abstract kotlin.reflect.jvm.internal.impl.descriptors.q0 p();

    @NotNull
    public abstract kotlin.reflect.jvm.internal.impl.descriptors.i q();

    public boolean r(@NotNull JavaMethodDescriptor javaMethodDescriptor) {
        return true;
    }

    @NotNull
    public abstract a s(@NotNull cw1.q qVar, @NotNull ArrayList arrayList, @NotNull kotlin.reflect.jvm.internal.impl.types.e0 e0Var, @NotNull List list);

    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Object, kotlin.e] */
    @NotNull
    public final JavaMethodDescriptor t(@NotNull cw1.q method) {
        Modality modality;
        kotlin.jvm.internal.i.f(method, "method");
        zv1.k kVar = this.b;
        JavaMethodDescriptor javaMethodDescriptorR0 = JavaMethodDescriptor.R0(q(), zv1.h.a(kVar, method), method.getName(), kVar.a.j.a(method), this.e.invoke().e(method.getName()) != null && ((ArrayList) method.e()).isEmpty());
        kotlin.jvm.internal.i.f(kVar, "<this>");
        zv1.k kVar2 = new zv1.k(kVar.a, new zv1.m(kVar, javaMethodDescriptorR0, method, 0), kVar.c);
        ArrayList typeParameters = method.getTypeParameters();
        ArrayList arrayList = new ArrayList(kotlin.collections.s.m(typeParameters));
        Iterator it = typeParameters.iterator();
        while (it.hasNext()) {
            z0 z0VarA = kVar2.b.a((cw1.x) it.next());
            kotlin.jvm.internal.i.c(z0VarA);
            arrayList.add(z0VarA);
        }
        b bVarU = u(kVar2, javaMethodDescriptorR0, method.e());
        a aVarS = s(method, arrayList, l(method, kVar2), bVarU.a);
        kotlin.reflect.jvm.internal.impl.descriptors.q0 q0VarP = p();
        EmptyList emptyList = EmptyList.INSTANCE;
        Modality.a aVar = Modality.Companion;
        boolean zIsAbstract = method.isAbstract();
        boolean zIsFinal = method.isFinal();
        aVar.getClass();
        if (zIsAbstract) {
            modality = Modality.ABSTRACT;
        } else {
            modality = !zIsFinal ? Modality.OPEN : Modality.FINAL;
        }
        Modality modality2 = modality;
        javaMethodDescriptorR0.Q0(null, q0VarP, emptyList, aVarS.c, aVarS.b, aVarS.a, modality2, kotlin.reflect.jvm.internal.impl.load.java.j0.a(method.getVisibility()), kotlin.collections.i0.e());
        javaMethodDescriptorR0.S0(false, bVarU.b);
        List<String> list = aVarS.d;
        if (list.isEmpty()) {
            return javaMethodDescriptorR0;
        }
        kVar2.a.e.getClass();
        if (list != null) {
            throw new UnsupportedOperationException("Should not be called");
        }
        yv1.n.a.a(6);
        throw null;
    }

    @NotNull
    public String toString() {
        return "Lazy scope for " + q();
    }
}
