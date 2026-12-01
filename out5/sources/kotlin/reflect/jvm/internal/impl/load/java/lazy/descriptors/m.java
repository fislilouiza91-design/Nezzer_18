package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import dw1.b1;
import dw1.j1;
import dw1.l1;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.d1;
import kotlin.reflect.jvm.internal.impl.descriptors.i1;
import kotlin.reflect.jvm.internal.impl.descriptors.s0;
import kotlin.reflect.jvm.internal.impl.descriptors.x0;
import kotlin.reflect.jvm.internal.impl.descriptors.z0;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.load.java.AnnotationQualifierApplicabilityType;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import kotlin.reflect.jvm.internal.impl.types.TypeUsage;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.c1;
import kotlin.reflect.jvm.internal.impl.types.e1;
import kotlin.reflect.jvm.internal.impl.types.k1;
import org.android.agoo.common.AgooConstants;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nLazyJavaClassDescriptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyJavaClassDescriptor.kt\norg/jetbrains/kotlin/load/java/lazy/descriptors/LazyJavaClassDescriptor\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,322:1\n1761#2,3:323\n1761#2,3:326\n1056#2:334\n1563#2:336\n1634#2,3:337\n1152#3:329\n1321#3:330\n1322#3:332\n1153#3:333\n1#4:331\n1#4:335\n*S KotlinDebug\n*F\n+ 1 LazyJavaClassDescriptor.kt\norg/jetbrains/kotlin/load/java/lazy/descriptors/LazyJavaClassDescriptor\n*L\n185#1:323,3\n188#1:326,3\n202#1:334\n151#1:336\n151#1:337,3\n200#1:329\n200#1:330\n200#1:332\n200#1:333\n200#1:331\n*E\n"})
public final class m extends tv1.l implements kotlin.reflect.jvm.internal.impl.load.java.descriptors.c {

    @NotNull
    public final zv1.k g;

    @NotNull
    public final cw1.g h;

    @Nullable
    public final kotlin.reflect.jvm.internal.impl.descriptors.d i;

    @NotNull
    public final zv1.k j;

    @NotNull
    public final kotlin.e k;

    @NotNull
    public final ClassKind l;

    @NotNull
    public final Modality m;

    @NotNull
    public final i1 n;
    public final boolean o;

    @NotNull
    public final a p;

    @NotNull
    public final v q;

    @NotNull
    public final s0<v> r;

    @NotNull
    public final nw1.g s;

    @NotNull
    public final o0 t;

    @NotNull
    public final zv1.g u;

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.storage.i<List<z0>> v;

    @SourceDebugExtension({"SMAP\nLazyJavaClassDescriptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyJavaClassDescriptor.kt\norg/jetbrains/kotlin/load/java/lazy/descriptors/LazyJavaClassDescriptor$LazyJavaClassTypeConstructor\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,322:1\n1563#2:323\n1634#2,3:324\n1563#2:327\n1634#2,3:328\n1563#2:331\n1634#2,3:332\n*S KotlinDebug\n*F\n+ 1 LazyJavaClassDescriptor.kt\norg/jetbrains/kotlin/load/java/lazy/descriptors/LazyJavaClassDescriptor$LazyJavaClassTypeConstructor\n*L\n254#1:323\n254#1:324,3\n280#1:327\n280#1:328,3\n285#1:331\n285#1:332,3\n*E\n"})
    public final class a extends kotlin.reflect.jvm.internal.impl.types.b {

        @NotNull
        public final kotlin.reflect.jvm.internal.impl.storage.i<List<z0>> c;

        public a() {
            super(m.this.j.a.a);
            LockBasedStorageManager lockBasedStorageManager = m.this.j.a.a;
            l lVar = new l(m.this);
            lockBasedStorageManager.getClass();
            this.c = new LockBasedStorageManager.h(lockBasedStorageManager, lVar);
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.b, kotlin.reflect.jvm.internal.impl.types.e1
        public final kotlin.reflect.jvm.internal.impl.descriptors.f b() {
            return m.this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.e1
        public final boolean c() {
            return true;
        }

        /* JADX WARN: Code duplicated, block: B:28:0x007e  */
        /* JADX WARN: Code duplicated, block: B:4:0x0029  */
        /* JADX WARN: Code duplicated, block: B:55:0x0151  */
        /* JADX WARN: Code duplicated, block: B:58:0x018a  */
        /* JADX WARN: Code duplicated, block: B:61:0x0197  */
        /* JADX WARN: Code duplicated, block: B:64:0x01a0  */
        /* JADX WARN: Code duplicated, block: B:65:0x01a5  */
        /* JADX WARN: Code duplicated, block: B:74:0x01bb  */
        /* JADX WARN: Code duplicated, block: B:75:0x01ce  */
        /* JADX WARN: Code duplicated, block: B:78:0x01db  */
        /* JADX WARN: Code duplicated, block: B:81:0x01f0 A[LOOP:1: B:79:0x01ea->B:81:0x01f0, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:84:0x020b  */
        /* JADX WARN: Code duplicated, block: B:86:0x0211  */
        /* JADX WARN: Code duplicated, block: B:89:0x0218  */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.reflect.jvm.internal.impl.types.h
        @NotNull
        public final Collection<kotlin.reflect.jvm.internal.impl.types.e0> e() {
            String str;
            kotlin.reflect.jvm.internal.impl.name.c cVar;
            kotlin.reflect.jvm.internal.impl.name.c cVar2;
            ArrayList arrayList;
            kotlin.reflect.jvm.internal.impl.types.n0 n0VarB;
            kotlin.reflect.jvm.internal.impl.descriptors.d dVar;
            kotlin.reflect.jvm.internal.impl.types.e0 e0VarJ;
            List listB;
            ArrayList arrayList2;
            kotlin.reflect.jvm.internal.impl.types.e0 e0VarD;
            kotlin.reflect.jvm.internal.impl.types.e0 e0VarA;
            e1 e1VarF0;
            e1 e1VarF1;
            m mVar = m.this;
            Collection<cw1.j> supertypes = mVar.h.getSupertypes();
            ArrayList arrayList3 = new ArrayList(supertypes.size());
            ArrayList<cw1.w> arrayList4 = new ArrayList(0);
            kotlin.reflect.jvm.internal.impl.name.c PURELY_IMPLEMENTS_ANNOTATION = kotlin.reflect.jvm.internal.impl.load.java.a0.n;
            kotlin.jvm.internal.i.e(PURELY_IMPLEMENTS_ANNOTATION, "PURELY_IMPLEMENTS_ANNOTATION");
            rv1.c cVarI = mVar.u.i(PURELY_IMPLEMENTS_ANNOTATION);
            if (cVarI == null) {
                cVar = null;
            } else {
                Object objA0 = kotlin.collections.y.a0(cVarI.a().values());
                kotlin.reflect.jvm.internal.impl.resolve.constants.v vVar = objA0 instanceof kotlin.reflect.jvm.internal.impl.resolve.constants.v ? (kotlin.reflect.jvm.internal.impl.resolve.constants.v) objA0 : null;
                if (vVar == null || (str = (String) vVar.a) == null || !kotlin.reflect.jvm.internal.impl.name.e.a(str)) {
                    cVar = null;
                } else {
                    cVar = new kotlin.reflect.jvm.internal.impl.name.c(str);
                }
            }
            if (cVar == null || cVar.a.c() || !cVar.c(qv1.n.k)) {
                cVar = null;
            }
            zv1.k kVar = mVar.j;
            if (cVar == null) {
                LinkedHashMap linkedHashMap = kotlin.reflect.jvm.internal.impl.load.java.n.a;
                cVar2 = kotlin.reflect.jvm.internal.impl.load.java.n.b.get(DescriptorUtilsKt.g(mVar));
                if (cVar2 == null) {
                    n0VarB = null;
                }
                for (cw1.j jVar : supertypes) {
                    e0VarD = kVar.d.d(jVar, aw1.b.a(TypeUsage.SUPERTYPE, false, null, 7));
                    j1 j1Var = kVar.a.r;
                    j1Var.getClass();
                    e0VarA = j1Var.a(new l1(null, false, kVar, AnnotationQualifierApplicabilityType.TYPE_USE, true), e0VarD, EmptyList.INSTANCE, null, false);
                    if (e0VarA != null) {
                        e0VarD = e0VarA;
                    }
                    if (e0VarD.F0().b() instanceof kotlin.reflect.jvm.internal.impl.descriptors.c0.b) {
                        arrayList4.add(jVar);
                    }
                    e1VarF0 = e0VarD.F0();
                    if (n0VarB != null) {
                        e1VarF1 = n0VarB.F0();
                    } else {
                        e1VarF1 = null;
                    }
                    if (!kotlin.jvm.internal.i.a(e1VarF0, e1VarF1) && !qv1.l.x(e0VarD)) {
                        arrayList3.add(e0VarD);
                    }
                }
                dVar = mVar.i;
                if (dVar != null) {
                    e0VarJ = TypeSubstitutor.e(kotlin.reflect.jvm.internal.impl.builtins.jvm.u.a(dVar, mVar)).j(dVar.n(), Variance.INVARIANT);
                } else {
                    e0VarJ = null;
                }
                xw1.a.a(arrayList3, e0VarJ);
                xw1.a.a(arrayList3, n0VarB);
                if (!arrayList4.isEmpty()) {
                    if (arrayList3.isEmpty()) {
                        listB = kotlin.collections.q.b(kVar.a.o.d.e());
                    } else {
                        listB = kotlin.collections.y.i0(arrayList3);
                    }
                    return listB;
                }
                zv1.d dVar2 = kVar.a;
                arrayList2 = new ArrayList(kotlin.collections.s.m(arrayList4));
                for (cw1.w wVar : arrayList4) {
                    kotlin.jvm.internal.i.d(wVar, "null cannot be cast to non-null type org.jetbrains.kotlin.load.java.structure.JavaClassifierType");
                    arrayList2.add(((cw1.j) wVar).z());
                }
                dVar2.f.a(mVar, arrayList2);
                throw null;
            }
            cVar2 = cVar;
            zv1.d dVar3 = kVar.a;
            NoLookupLocation location = NoLookupLocation.FROM_JAVA_LOADER;
            int i = DescriptorUtilsKt.a;
            tv1.h0 h0Var = dVar3.o;
            kotlin.jvm.internal.i.f(h0Var, "<this>");
            kotlin.jvm.internal.i.f(location, "location");
            kotlin.reflect.jvm.internal.impl.name.d dVar4 = cVar2.a;
            dVar4.c();
            kotlin.reflect.jvm.internal.impl.descriptors.f fVarE = ((nw1.a) h0Var.c0(cVar2.b()).l()).e(dVar4.f(), location);
            kotlin.reflect.jvm.internal.impl.descriptors.d dVar5 = fVarE instanceof kotlin.reflect.jvm.internal.impl.descriptors.d ? (kotlin.reflect.jvm.internal.impl.descriptors.d) fVarE : null;
            if (dVar5 == null) {
                n0VarB = null;
            } else {
                int size = dVar5.g().getParameters().size();
                List<z0> parameters = mVar.p.getParameters();
                kotlin.jvm.internal.i.e(parameters, "getParameters(...)");
                int size2 = parameters.size();
                if (size2 == size) {
                    List<z0> list = parameters;
                    arrayList = new ArrayList(kotlin.collections.s.m(list));
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(new k1(((z0) it.next()).n(), Variance.INVARIANT));
                    }
                } else if (size2 == 1 && size > 1 && cVar == null) {
                    k1 k1Var = new k1(((z0) kotlin.collections.y.Z(parameters)).n(), Variance.INVARIANT);
                    IntRange intRange = new IntRange(1, size);
                    ArrayList arrayList5 = new ArrayList(kotlin.collections.s.m(intRange));
                    Iterator<Integer> it2 = intRange.iterator();
                    while (it2.hasNext()) {
                        ((kotlin.collections.d0) it2).c();
                        arrayList5.add(k1Var);
                    }
                    arrayList = arrayList5;
                } else {
                    n0VarB = null;
                }
                c1.b.getClass();
                n0VarB = kotlin.reflect.jvm.internal.impl.types.h0.b(c1.c, dVar5, arrayList);
            }
            while (r2.hasNext()) {
                e0VarD = kVar.d.d(jVar, aw1.b.a(TypeUsage.SUPERTYPE, false, null, 7));
                j1 j1Var2 = kVar.a.r;
                j1Var2.getClass();
                e0VarA = j1Var2.a(new l1(null, false, kVar, AnnotationQualifierApplicabilityType.TYPE_USE, true), e0VarD, EmptyList.INSTANCE, null, false);
                if (e0VarA != null) {
                    e0VarD = e0VarA;
                }
                if (e0VarD.F0().b() instanceof kotlin.reflect.jvm.internal.impl.descriptors.c0.b) {
                    arrayList4.add(jVar);
                }
                e1VarF0 = e0VarD.F0();
                if (n0VarB != null) {
                    e1VarF1 = n0VarB.F0();
                } else {
                    e1VarF1 = null;
                }
                if (!kotlin.jvm.internal.i.a(e1VarF0, e1VarF1)) {
                    arrayList3.add(e0VarD);
                }
            }
            dVar = mVar.i;
            if (dVar != null) {
                e0VarJ = TypeSubstitutor.e(kotlin.reflect.jvm.internal.impl.builtins.jvm.u.a(dVar, mVar)).j(dVar.n(), Variance.INVARIANT);
            } else {
                e0VarJ = null;
            }
            xw1.a.a(arrayList3, e0VarJ);
            xw1.a.a(arrayList3, n0VarB);
            if (!arrayList4.isEmpty()) {
                if (arrayList3.isEmpty()) {
                    listB = kotlin.collections.y.i0(arrayList3);
                } else {
                    listB = kotlin.collections.q.b(kVar.a.o.d.e());
                }
                return listB;
            }
            zv1.d dVar6 = kVar.a;
            arrayList2 = new ArrayList(kotlin.collections.s.m(arrayList4));
            while (r4.hasNext()) {
                kotlin.jvm.internal.i.d(wVar, "null cannot be cast to non-null type org.jetbrains.kotlin.load.java.structure.JavaClassifierType");
                arrayList2.add(((cw1.j) wVar).z());
            }
            dVar6.f.a(mVar, arrayList2);
            throw null;
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.e1
        @NotNull
        public final List<z0> getParameters() {
            return this.c.invoke();
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.h
        @NotNull
        public final x0 h() {
            return m.this.j.a.m;
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.b
        @NotNull
        /* JADX INFO: renamed from: n */
        public final kotlin.reflect.jvm.internal.impl.descriptors.d b() {
            return m.this;
        }

        @NotNull
        public final String toString() {
            String strB = m.this.getName().b();
            kotlin.jvm.internal.i.e(strB, "asString(...)");
            return strB;
        }
    }

    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 LazyJavaClassDescriptor.kt\norg/jetbrains/kotlin/load/java/lazy/descriptors/LazyJavaClassDescriptor\n*L\n1#1,102:1\n202#2:103\n*E\n"})
    public static final class b<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return fv1.a.a(DescriptorUtilsKt.g((kotlin.reflect.jvm.internal.impl.descriptors.d) t).a.a, DescriptorUtilsKt.g((kotlin.reflect.jvm.internal.impl.descriptors.d) t2).a.a);
        }
    }

    static {
        kotlin.collections.o.A(new String[]{"equals", "hashCode", "getClass", "wait", AgooConstants.MESSAGE_NOTIFICATION, "notifyAll", "toString"});
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public m(@NotNull zv1.k outerContext, @NotNull kotlin.reflect.jvm.internal.impl.descriptors.i containingDeclaration, @NotNull cw1.g jClass, @Nullable kotlin.reflect.jvm.internal.impl.descriptors.d dVar) {
        Modality modality;
        kotlin.jvm.internal.i.f(outerContext, "outerContext");
        kotlin.jvm.internal.i.f(containingDeclaration, "containingDeclaration");
        kotlin.jvm.internal.i.f(jClass, "jClass");
        zv1.d dVar2 = outerContext.a;
        super(dVar2.a, containingDeclaration, jClass.getName(), dVar2.j.a(jClass));
        this.g = outerContext;
        this.h = jClass;
        this.i = dVar;
        zv1.k kVarA = zv1.c.a(outerContext, this, jClass, 4);
        this.j = kVarA;
        zv1.d dVar3 = kVarA.a;
        dVar3.g.getClass();
        this.k = kotlin.f.b(new j(this));
        this.l = jClass.k() ? ClassKind.ANNOTATION_CLASS : jClass.C() ? ClassKind.INTERFACE : jClass.p() ? ClassKind.ENUM_CLASS : ClassKind.CLASS;
        if (jClass.k() || jClass.p()) {
            modality = Modality.FINAL;
        } else {
            Modality.a aVar = Modality.Companion;
            boolean zR = jClass.r();
            boolean z = jClass.r() || jClass.isAbstract() || jClass.C();
            boolean zIsFinal = jClass.isFinal();
            aVar.getClass();
            modality = zR ? Modality.SEALED : z ? Modality.ABSTRACT : !zIsFinal ? Modality.OPEN : Modality.FINAL;
        }
        this.m = modality;
        this.n = jClass.getVisibility();
        this.o = (jClass.l() == null || jClass.isStatic()) ? false : true;
        this.p = new a();
        v vVar = new v(kVarA, this, jClass, dVar != null, null);
        this.q = vVar;
        s0.a aVar2 = s0.e;
        LockBasedStorageManager storageManager = dVar3.a;
        kotlin.reflect.jvm.internal.impl.types.checker.f.a kotlinTypeRefinerForOwnerModule = dVar3.u.c;
        b1 b1Var = new b1(this, 1);
        aVar2.getClass();
        kotlin.jvm.internal.i.f(storageManager, "storageManager");
        kotlin.jvm.internal.i.f(kotlinTypeRefinerForOwnerModule, "kotlinTypeRefinerForOwnerModule");
        this.r = new s0<>(this, storageManager, b1Var, kotlinTypeRefinerForOwnerModule);
        this.s = new nw1.g(vVar);
        this.t = new o0(kVarA, jClass, this);
        this.u = zv1.h.a(kVarA, jClass);
        k kVar = new k(this);
        storageManager.getClass();
        this.v = new LockBasedStorageManager.h(storageManager, kVar);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.d
    public final boolean B0() {
        return false;
    }

    @NotNull
    public final v D0() {
        return (v) super.Q();
    }

    @Override // tv1.a, kotlin.reflect.jvm.internal.impl.descriptors.d
    @NotNull
    public final nw1.j N() {
        return this.s;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.d
    @Nullable
    public final d1<kotlin.reflect.jvm.internal.impl.types.n0> O() {
        return null;
    }

    @Override // tv1.a, kotlin.reflect.jvm.internal.impl.descriptors.d
    public final nw1.j Q() {
        return (v) super.Q();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.x
    public final boolean R() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.d
    public final boolean T() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.d
    public final boolean W() {
        return false;
    }

    @Override // tv1.d0
    public final nw1.j a0(kotlin.reflect.jvm.internal.impl.types.checker.f kotlinTypeRefiner) {
        kotlin.jvm.internal.i.f(kotlinTypeRefiner, "kotlinTypeRefiner");
        return (v) this.r.a(kotlinTypeRefiner);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.x
    public final boolean b0() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.d
    @NotNull
    public final nw1.j d0() {
        return this.t;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.d
    @Nullable
    public final kotlin.reflect.jvm.internal.impl.descriptors.d e0() {
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.f
    @NotNull
    public final e1 g() {
        return this.p;
    }

    @Override // rv1.a
    @NotNull
    public final rv1.g getAnnotations() {
        return this.u;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.d
    @NotNull
    public final ClassKind getKind() {
        return this.l;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.d, kotlin.reflect.jvm.internal.impl.descriptors.x, kotlin.reflect.jvm.internal.impl.descriptors.m
    @NotNull
    public final kotlin.reflect.jvm.internal.impl.descriptors.q getVisibility() {
        kotlin.reflect.jvm.internal.impl.descriptors.p.d dVar = kotlin.reflect.jvm.internal.impl.descriptors.p.a;
        i1 i1Var = this.n;
        if (!kotlin.jvm.internal.i.a(i1Var, dVar) || this.h.l() != null) {
            return kotlin.reflect.jvm.internal.impl.load.java.j0.a(i1Var);
        }
        kotlin.reflect.jvm.internal.impl.load.java.s.a aVar = kotlin.reflect.jvm.internal.impl.load.java.s.a;
        kotlin.jvm.internal.i.c(aVar);
        return aVar;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.d
    public final Collection h() {
        return this.q.q.invoke();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.d
    public final boolean isInline() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.d
    public final boolean isValue() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.d, kotlin.reflect.jvm.internal.impl.descriptors.g
    @NotNull
    public final List<z0> o() {
        return this.v.invoke();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.d, kotlin.reflect.jvm.internal.impl.descriptors.x
    @NotNull
    public final Modality p() {
        return this.m;
    }

    @NotNull
    public final String toString() {
        return "Lazy Java class " + DescriptorUtilsKt.h(this);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.d
    @NotNull
    public final Collection<kotlin.reflect.jvm.internal.impl.descriptors.d> u() {
        if (this.m != Modality.SEALED) {
            return EmptyList.INSTANCE;
        }
        aw1.a aVarA = aw1.b.a(TypeUsage.COMMON, false, null, 7);
        kotlin.sequences.i<cw1.j> iVarX = this.h.x();
        ArrayList arrayList = new ArrayList();
        Iterator<cw1.j> it = iVarX.iterator();
        while (it.hasNext()) {
            kotlin.reflect.jvm.internal.impl.descriptors.f fVarB = this.j.d.d(it.next(), aVarA).F0().b();
            kotlin.reflect.jvm.internal.impl.descriptors.d dVar = fVarB instanceof kotlin.reflect.jvm.internal.impl.descriptors.d ? (kotlin.reflect.jvm.internal.impl.descriptors.d) fVarB : null;
            if (dVar != null) {
                arrayList.add(dVar);
            }
        }
        return kotlin.collections.y.e0(arrayList, new b());
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.g
    public final boolean w() {
        return this.o;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.d
    @Nullable
    public final kotlin.reflect.jvm.internal.impl.descriptors.c z() {
        return null;
    }
}
