package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import com.taobao.tao.messagekit.base.network.MtopConnection;
import java.util.AbstractCollection;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.f1;
import kotlin.reflect.jvm.internal.impl.descriptors.t0;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.load.java.SpecialGenericSignatures;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaMethodDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import kotlin.reflect.jvm.internal.impl.types.TypeUsage;
import kotlin.reflect.jvm.internal.impl.types.p1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tv1.x0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nLazyJavaClassMemberScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyJavaClassMemberScope.kt\norg/jetbrains/kotlin/load/java/lazy/descriptors/LazyJavaClassMemberScope\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 collections.kt\norg/jetbrains/kotlin/utils/CollectionsKt\n*L\n1#1,890:1\n1460#2,5:891\n1761#2,2:896\n1761#2,3:898\n1763#2:901\n1617#2,9:902\n1869#2:911\n1870#2:913\n1626#2:914\n1761#2,3:915\n1563#2:918\n1634#2,3:919\n827#2:922\n855#2,2:923\n774#2:925\n865#2,2:926\n1761#2,3:928\n1761#2,3:931\n2746#2,3:935\n774#2:938\n865#2,2:939\n774#2:941\n865#2,2:942\n1563#2:944\n1634#2,3:945\n2746#2,3:948\n295#2,2:951\n1563#2:953\n1634#2,3:954\n1460#2,5:957\n2746#2,3:962\n1374#2:965\n1460#2,2:966\n1563#2:968\n1634#2,3:969\n1462#2,3:972\n1563#2:975\n1634#2,3:976\n3307#2,10:979\n1460#2,5:989\n2746#2,3:994\n774#2:998\n865#2,2:999\n1208#2,2:1001\n1236#2,4:1003\n1#3:912\n1#3:934\n58#4:997\n*S KotlinDebug\n*F\n+ 1 LazyJavaClassMemberScope.kt\norg/jetbrains/kotlin/load/java/lazy/descriptors/LazyJavaClassMemberScope\n*L\n74#1:891,5\n160#1:896,2\n161#1:898,3\n160#1:901\n189#1:902,9\n189#1:911\n189#1:913\n189#1:914\n193#1:915,3\n199#1:918\n199#1:919,3\n202#1:922\n202#1:923,2\n211#1:925\n211#1:926,2\n216#1:928,3\n222#1:931,3\n322#1:935,3\n327#1:938\n327#1:939,2\n354#1:941\n354#1:942,2\n376#1:944\n376#1:945,3\n461#1:948,3\n470#1:951,2\n476#1:953\n476#1:954,3\n489#1:957,5\n495#1:962,3\n649#1:965\n649#1:966,2\n650#1:968\n650#1:969,3\n649#1:972,3\n698#1:975\n698#1:976,3\n749#1:979,10\n879#1:989,5\n95#1:994,3\n811#1:998\n811#1:999,2\n811#1:1001,2\n811#1:1003,4\n189#1:912\n105#1:997\n*E\n"})
public final class v extends h0 {
    public static final /* synthetic */ int v = 0;

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.descriptors.d n;

    @NotNull
    public final cw1.g o;
    public final boolean p;

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.storage.i<List<kotlin.reflect.jvm.internal.impl.descriptors.c>> q;

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.storage.i<Set<kotlin.reflect.jvm.internal.impl.name.f>> r;

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.storage.i<Set<kotlin.reflect.jvm.internal.impl.name.f>> s;

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.storage.i<Map<kotlin.reflect.jvm.internal.impl.name.f, cw1.n>> t;

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.storage.h<kotlin.reflect.jvm.internal.impl.name.f, kotlin.reflect.jvm.internal.impl.descriptors.d> u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(@NotNull zv1.k c, @NotNull kotlin.reflect.jvm.internal.impl.descriptors.d ownerDescriptor, @NotNull cw1.g jClass, boolean z, @Nullable v vVar) {
        super(vVar, c);
        kotlin.jvm.internal.i.f(c, "c");
        kotlin.jvm.internal.i.f(ownerDescriptor, "ownerDescriptor");
        kotlin.jvm.internal.i.f(jClass, "jClass");
        this.n = ownerDescriptor;
        this.o = jClass;
        this.p = z;
        LockBasedStorageManager lockBasedStorageManager = c.a.a;
        n nVar = new n(this, c);
        lockBasedStorageManager.getClass();
        this.q = new LockBasedStorageManager.h(lockBasedStorageManager, nVar);
        o oVar = new o(this);
        lockBasedStorageManager.getClass();
        this.r = new LockBasedStorageManager.h(lockBasedStorageManager, oVar);
        p pVar = new p(this, c);
        lockBasedStorageManager.getClass();
        this.s = new LockBasedStorageManager.h(lockBasedStorageManager, pVar);
        q qVar = new q(this);
        lockBasedStorageManager.getClass();
        this.t = new LockBasedStorageManager.h(lockBasedStorageManager, qVar);
        this.u = lockBasedStorageManager.f(new r(this, c));
    }

    public static t0 A(t0 t0Var, kotlin.reflect.jvm.internal.impl.descriptors.t tVar, AbstractCollection abstractCollection) {
        if (abstractCollection.isEmpty()) {
            return t0Var;
        }
        Iterator it = abstractCollection.iterator();
        while (it.hasNext()) {
            t0 t0Var2 = (t0) it.next();
            if (!t0Var.equals(t0Var2) && t0Var2.j0() == null && D(t0Var2, tVar)) {
                kotlin.reflect.jvm.internal.impl.descriptors.t tVarBuild = t0Var.y0().h().build();
                kotlin.jvm.internal.i.c(tVarBuild);
                return (t0) tVarBuild;
            }
        }
        return t0Var;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0033  */
    public static t0 B(t0 t0Var) {
        kotlin.reflect.jvm.internal.impl.name.c cVarG;
        List<f1> listE = t0Var.e();
        kotlin.jvm.internal.i.e(listE, "getValueParameters(...)");
        f1 f1Var = (f1) kotlin.collections.y.Q(listE);
        if (f1Var != null) {
            kotlin.reflect.jvm.internal.impl.descriptors.f fVarB = f1Var.getType().F0().b();
            if (fVarB != null) {
                kotlin.reflect.jvm.internal.impl.name.d dVarH = DescriptorUtilsKt.h(fVarB);
                if (!dVarH.d()) {
                    dVarH = null;
                }
                if (dVarH != null) {
                    cVarG = dVarH.g();
                } else {
                    cVarG = null;
                }
            } else {
                cVarG = null;
            }
            if (!kotlin.jvm.internal.i.a(cVarG, qv1.n.g)) {
                f1Var = null;
            }
            if (f1Var != null) {
                kotlin.reflect.jvm.internal.impl.descriptors.t.a<? extends kotlin.reflect.jvm.internal.impl.descriptors.t> aVarY0 = t0Var.y0();
                List<f1> listE2 = t0Var.e();
                kotlin.jvm.internal.i.e(listE2, "getValueParameters(...)");
                t0 t0Var2 = (t0) aVarY0.b(kotlin.collections.y.D(listE2)).o(f1Var.getType().D0().get(0).getType()).build();
                tv1.q0 q0Var = (tv1.q0) t0Var2;
                if (q0Var != null) {
                    q0Var.v = true;
                }
                return t0Var2;
            }
        }
        return null;
    }

    public static boolean D(kotlin.reflect.jvm.internal.impl.descriptors.t tVar, kotlin.reflect.jvm.internal.impl.descriptors.t tVar2) {
        OverridingUtil.OverrideCompatibilityInfo.Result resultB = OverridingUtil.e.n(tVar2, tVar, true).b();
        kotlin.jvm.internal.i.e(resultB, "getResult(...)");
        return resultB == OverridingUtil.OverrideCompatibilityInfo.Result.OVERRIDABLE && !kotlin.reflect.jvm.internal.impl.load.java.t.a.a(tVar2, tVar);
    }

    public static boolean E(t0 t0Var, t0 t0Var2) {
        int i = kotlin.reflect.jvm.internal.impl.load.java.c.l;
        kotlin.jvm.internal.i.f(t0Var, "<this>");
        t0 t0VarZ0 = t0Var2;
        if (kotlin.jvm.internal.i.a(t0Var.getName().b(), "removeAt") && kotlin.jvm.internal.i.a(kotlin.reflect.jvm.internal.impl.load.kotlin.a0.b(t0Var), SpecialGenericSignatures.g.e)) {
            t0VarZ0 = t0Var2;
            t0VarZ0 = t0Var2.z0();
        }
        t0VarZ0 = t0Var2;
        kotlin.jvm.internal.i.c(t0VarZ0);
        return D(t0VarZ0, t0Var);
    }

    public static t0 F(kotlin.reflect.jvm.internal.impl.descriptors.n0 n0Var, String str, kv1.l lVar) {
        t0 t0Var;
        Iterator it = ((Iterable) lVar.invoke(kotlin.reflect.jvm.internal.impl.name.f.i(str))).iterator();
        do {
            t0Var = null;
            if (!it.hasNext()) {
                break;
            }
            t0 t0Var2 = (t0) it.next();
            if (t0Var2.e().size() == 0) {
                kotlin.reflect.jvm.internal.impl.types.checker.m mVar = kotlin.reflect.jvm.internal.impl.types.checker.d.a;
                kotlin.reflect.jvm.internal.impl.types.e0 returnType = t0Var2.getReturnType();
                if (returnType == null ? false : mVar.d(returnType, n0Var.getType())) {
                    t0Var = t0Var2;
                }
            }
        } while (t0Var == null);
        return t0Var;
    }

    public static t0 H(kotlin.reflect.jvm.internal.impl.descriptors.n0 n0Var, kv1.l lVar) {
        t0 t0Var;
        kotlin.reflect.jvm.internal.impl.types.e0 returnType;
        String strB = n0Var.getName().b();
        kotlin.jvm.internal.i.e(strB, "asString(...)");
        Iterator it = ((Iterable) lVar.invoke(kotlin.reflect.jvm.internal.impl.name.f.i(kotlin.reflect.jvm.internal.impl.load.java.z.b(strB)))).iterator();
        do {
            t0Var = null;
            if (!it.hasNext()) {
                break;
            }
            t0 t0Var2 = (t0) it.next();
            if (t0Var2.e().size() == 1 && (returnType = t0Var2.getReturnType()) != null) {
                kotlin.reflect.jvm.internal.impl.name.f fVar = qv1.l.e;
                if (qv1.l.D(returnType, qv1.n.a.d)) {
                    kotlin.reflect.jvm.internal.impl.types.checker.m mVar = kotlin.reflect.jvm.internal.impl.types.checker.d.a;
                    List<f1> listE = t0Var2.e();
                    kotlin.jvm.internal.i.e(listE, "getValueParameters(...)");
                    if (mVar.c(((f1) kotlin.collections.y.Z(listE)).getType(), n0Var.getType())) {
                        t0Var = t0Var2;
                    }
                }
            }
        } while (t0Var == null);
        return t0Var;
    }

    public static boolean K(t0 t0Var, kotlin.reflect.jvm.internal.impl.descriptors.t tVar) {
        String strA = kotlin.reflect.jvm.internal.impl.load.kotlin.a0.a(t0Var, 2);
        kotlin.reflect.jvm.internal.impl.descriptors.t tVarZ0 = tVar.z0();
        kotlin.jvm.internal.i.e(tVarZ0, "getOriginal(...)");
        return kotlin.jvm.internal.i.a(strA, kotlin.reflect.jvm.internal.impl.load.kotlin.a0.a(tVarZ0, 2)) && !D(t0Var, tVar);
    }

    public final boolean C(kotlin.reflect.jvm.internal.impl.descriptors.n0 n0Var, kv1.l<? super kotlin.reflect.jvm.internal.impl.name.f, ? extends Collection<? extends t0>> lVar) {
        if (c.a(n0Var)) {
            return false;
        }
        t0 t0VarG = G(n0Var, lVar);
        t0 t0VarH = H(n0Var, lVar);
        if (t0VarG == null) {
            return false;
        }
        if (n0Var.I()) {
            return t0VarH != null && t0VarH.p() == t0VarG.p();
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Object, java.util.Map] */
    public final t0 G(kotlin.reflect.jvm.internal.impl.descriptors.n0 n0Var, kv1.l<? super kotlin.reflect.jvm.internal.impl.name.f, ? extends Collection<? extends t0>> lVar) {
        kotlin.reflect.jvm.internal.impl.name.f fVar;
        tv1.n0 getter = n0Var.getGetter();
        String strB = null;
        kotlin.reflect.jvm.internal.impl.descriptors.o0 o0Var = getter != null ? (kotlin.reflect.jvm.internal.impl.descriptors.o0) kotlin.reflect.jvm.internal.impl.load.java.i0.b(getter) : null;
        if (o0Var != null) {
            qv1.l.z(o0Var);
            CallableMemberDescriptor callableMemberDescriptorB = DescriptorUtilsKt.b(DescriptorUtilsKt.k(o0Var), kotlin.reflect.jvm.internal.impl.load.java.h.a);
            if (callableMemberDescriptorB != null && (fVar = (kotlin.reflect.jvm.internal.impl.name.f) kotlin.reflect.jvm.internal.impl.load.java.g.a.get(DescriptorUtilsKt.g(callableMemberDescriptorB))) != null) {
                strB = fVar.b();
            }
        }
        if (strB != null && !kotlin.reflect.jvm.internal.impl.load.java.i0.d(this.n, o0Var)) {
            return F(n0Var, strB, lVar);
        }
        String strB2 = n0Var.getName().b();
        kotlin.jvm.internal.i.e(strB2, "asString(...)");
        return F(n0Var, kotlin.reflect.jvm.internal.impl.load.java.z.a(strB2), lVar);
    }

    public final LinkedHashSet I(kotlin.reflect.jvm.internal.impl.name.f fVar) {
        Collection<kotlin.reflect.jvm.internal.impl.types.e0> collectionZ = z();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator<T> it = collectionZ.iterator();
        while (it.hasNext()) {
            kotlin.collections.v.q(linkedHashSet, ((kotlin.reflect.jvm.internal.impl.types.e0) it.next()).l().g(fVar, NoLookupLocation.WHEN_GET_SUPER_MEMBERS));
        }
        return linkedHashSet;
    }

    public final Set<kotlin.reflect.jvm.internal.impl.descriptors.n0> J(kotlin.reflect.jvm.internal.impl.name.f fVar) {
        Collection<kotlin.reflect.jvm.internal.impl.types.e0> collectionZ = z();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = collectionZ.iterator();
        while (it.hasNext()) {
            Collection collectionB = ((kotlin.reflect.jvm.internal.impl.types.e0) it.next()).l().b(fVar, NoLookupLocation.WHEN_GET_SUPER_MEMBERS);
            ArrayList arrayList2 = new ArrayList(kotlin.collections.s.m(collectionB));
            Iterator it2 = collectionB.iterator();
            while (it2.hasNext()) {
                arrayList2.add((kotlin.reflect.jvm.internal.impl.descriptors.n0) it2.next());
            }
            kotlin.collections.v.q(arrayList, arrayList2);
        }
        return kotlin.collections.y.m0(arrayList);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01cb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:101:? A[LOOP:1: B:56:0x012a->B:101:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:103:0x0174 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:105:0x0162 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:108:0x01cb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:109:? A[LOOP:3: B:74:0x0183->B:109:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:111:0x01c5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:114:0x01b3 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:46:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:52:0x0109  */
    /* JADX WARN: Code duplicated, block: B:55:0x0126  */
    /* JADX WARN: Code duplicated, block: B:58:0x0130  */
    /* JADX WARN: Code duplicated, block: B:61:0x013e  */
    /* JADX WARN: Code duplicated, block: B:64:0x014e  */
    /* JADX WARN: Code duplicated, block: B:67:0x0168  */
    /* JADX WARN: Code duplicated, block: B:73:0x017f  */
    /* JADX WARN: Code duplicated, block: B:76:0x0189  */
    /* JADX WARN: Code duplicated, block: B:79:0x0196  */
    /* JADX WARN: Code duplicated, block: B:82:0x019d  */
    /* JADX WARN: Code duplicated, block: B:85:0x01af  */
    /* JADX WARN: Code duplicated, block: B:88:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:95:0x00fe A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:97:0x00e6 A[SYNTHETIC] */
    public final boolean L(t0 t0Var) {
        Iterable iterableH;
        kotlin.reflect.jvm.internal.impl.name.f fVar;
        kotlin.reflect.jvm.internal.impl.name.f name;
        t0 t0VarB;
        LinkedHashSet<t0> linkedHashSetI;
        ArrayList arrayList;
        Iterator it;
        Iterator it2;
        kotlin.reflect.jvm.internal.impl.descriptors.t tVarA;
        ArrayList arrayList2;
        t0 t0Var2;
        Iterator it3;
        t0 t0Var3;
        kotlin.reflect.jvm.internal.impl.name.f name2 = t0Var.getName();
        kotlin.jvm.internal.i.e(name2, "getName(...)");
        String strB = name2.b();
        kotlin.jvm.internal.i.e(strB, "asString(...)");
        kotlin.reflect.jvm.internal.impl.name.c cVar = kotlin.reflect.jvm.internal.impl.load.java.z.a;
        if (kotlin.text.t.t(strB, MtopConnection.REQ_MODE_GET, false) || kotlin.text.t.t(strB, "is", false)) {
            kotlin.reflect.jvm.internal.impl.name.f fVarA = kotlin.reflect.jvm.internal.impl.load.java.e0.a(name2, MtopConnection.REQ_MODE_GET, null, 12);
            if (fVarA == null) {
                fVarA = kotlin.reflect.jvm.internal.impl.load.java.e0.a(name2, "is", null, 8);
            }
            iterableH = kotlin.collections.r.h(fVarA);
        } else if (kotlin.text.t.t(strB, "set", false)) {
            iterableH = kotlin.collections.o.l(new kotlin.reflect.jvm.internal.impl.name.f[]{kotlin.reflect.jvm.internal.impl.load.java.e0.a(name2, "set", null, 4), kotlin.reflect.jvm.internal.impl.load.java.e0.a(name2, "set", "is", 4)});
        } else {
            iterableH = (List) kotlin.reflect.jvm.internal.impl.load.java.g.b.get(name2);
            if (iterableH == null) {
                iterableH = EmptyList.INSTANCE;
            }
        }
        Iterable iterable = iterableH;
        if ((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
            ArrayList arrayList3 = SpecialGenericSignatures.a;
            kotlin.reflect.jvm.internal.impl.name.f name3 = t0Var.getName();
            kotlin.jvm.internal.i.e(name3, "getName(...)");
            fVar = (kotlin.reflect.jvm.internal.impl.name.f) SpecialGenericSignatures.k.get(name3);
            if (fVar == null) {
                int i = kotlin.reflect.jvm.internal.impl.load.java.f.l;
                name = t0Var.getName();
                kotlin.jvm.internal.i.e(name, "getName(...)");
                if (!kotlin.reflect.jvm.internal.impl.load.java.f.b(name)) {
                    t0VarB = B(t0Var);
                    if (t0VarB != null) {
                        kotlin.reflect.jvm.internal.impl.name.f name4 = t0Var.getName();
                        kotlin.jvm.internal.i.e(name4, "getName(...)");
                        linkedHashSetI = I(name4);
                        if (!linkedHashSetI.isEmpty()) {
                            for (t0 t0Var4 : linkedHashSetI) {
                                if (t0Var4.isSuspend()) {
                                }
                            }
                        }
                    }
                    return true;
                }
                kotlin.reflect.jvm.internal.impl.name.f name5 = t0Var.getName();
                kotlin.jvm.internal.i.e(name5, "getName(...)");
                LinkedHashSet linkedHashSetI2 = I(name5);
                arrayList = new ArrayList();
                it = linkedHashSetI2.iterator();
                while (it.hasNext()) {
                    tVarA = kotlin.reflect.jvm.internal.impl.load.java.f.a((t0) it.next());
                    if (tVarA != null) {
                        arrayList.add(tVarA);
                    }
                }
                if (arrayList.isEmpty()) {
                    t0VarB = B(t0Var);
                    if (t0VarB != null) {
                        kotlin.reflect.jvm.internal.impl.name.f name6 = t0Var.getName();
                        kotlin.jvm.internal.i.e(name6, "getName(...)");
                        linkedHashSetI = I(name6);
                        if (!linkedHashSetI.isEmpty()) {
                            while (r12.hasNext()) {
                                if (t0Var4.isSuspend()) {
                                }
                            }
                        }
                    }
                    return true;
                }
                it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    if (K(t0Var, (kotlin.reflect.jvm.internal.impl.descriptors.t) it2.next())) {
                    }
                }
                t0VarB = B(t0Var);
                if (t0VarB != null) {
                    kotlin.reflect.jvm.internal.impl.name.f name7 = t0Var.getName();
                    kotlin.jvm.internal.i.e(name7, "getName(...)");
                    linkedHashSetI = I(name7);
                    if (!linkedHashSetI.isEmpty()) {
                        while (r12.hasNext()) {
                            if (t0Var4.isSuspend()) {
                            }
                        }
                    }
                }
                return true;
            }
            LinkedHashSet linkedHashSetI3 = I(fVar);
            arrayList2 = new ArrayList();
            for (Object obj : linkedHashSetI3) {
                t0Var3 = (t0) obj;
                kotlin.jvm.internal.i.f(t0Var3, "<this>");
                if (kotlin.reflect.jvm.internal.impl.load.java.i0.b(t0Var3) != null) {
                    arrayList2.add(obj);
                }
            }
            if (arrayList2.isEmpty()) {
                int i2 = kotlin.reflect.jvm.internal.impl.load.java.f.l;
                name = t0Var.getName();
                kotlin.jvm.internal.i.e(name, "getName(...)");
                if (!kotlin.reflect.jvm.internal.impl.load.java.f.b(name)) {
                    t0VarB = B(t0Var);
                    if (t0VarB != null) {
                        kotlin.reflect.jvm.internal.impl.name.f name8 = t0Var.getName();
                        kotlin.jvm.internal.i.e(name8, "getName(...)");
                        linkedHashSetI = I(name8);
                        if (!linkedHashSetI.isEmpty()) {
                            while (r12.hasNext()) {
                                if (t0Var4.isSuspend()) {
                                }
                            }
                        }
                    }
                    return true;
                }
                kotlin.reflect.jvm.internal.impl.name.f name9 = t0Var.getName();
                kotlin.jvm.internal.i.e(name9, "getName(...)");
                LinkedHashSet linkedHashSetI4 = I(name9);
                arrayList = new ArrayList();
                it = linkedHashSetI4.iterator();
                while (it.hasNext()) {
                    tVarA = kotlin.reflect.jvm.internal.impl.load.java.f.a((t0) it.next());
                    if (tVarA != null) {
                        arrayList.add(tVarA);
                    }
                }
                if (arrayList.isEmpty()) {
                    t0VarB = B(t0Var);
                    if (t0VarB != null) {
                        kotlin.reflect.jvm.internal.impl.name.f name10 = t0Var.getName();
                        kotlin.jvm.internal.i.e(name10, "getName(...)");
                        linkedHashSetI = I(name10);
                        if (!linkedHashSetI.isEmpty()) {
                            while (r12.hasNext()) {
                                if (t0Var4.isSuspend()) {
                                }
                            }
                        }
                    }
                    return true;
                }
                it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    if (K(t0Var, (kotlin.reflect.jvm.internal.impl.descriptors.t) it2.next())) {
                    }
                }
                t0VarB = B(t0Var);
                if (t0VarB != null) {
                    kotlin.reflect.jvm.internal.impl.name.f name11 = t0Var.getName();
                    kotlin.jvm.internal.i.e(name11, "getName(...)");
                    linkedHashSetI = I(name11);
                    if (!linkedHashSetI.isEmpty()) {
                        while (r12.hasNext()) {
                            if (t0Var4.isSuspend()) {
                            }
                        }
                    }
                }
                return true;
            }
            kotlin.reflect.jvm.internal.impl.descriptors.t.a<? extends kotlin.reflect.jvm.internal.impl.descriptors.t> aVarY0 = t0Var.y0();
            aVarY0.j(fVar);
            aVarY0.r();
            aVarY0.n();
            kotlin.reflect.jvm.internal.impl.descriptors.t tVarBuild = aVarY0.build();
            kotlin.jvm.internal.i.c(tVarBuild);
            t0Var2 = (t0) tVarBuild;
            if (arrayList2.isEmpty()) {
                int i3 = kotlin.reflect.jvm.internal.impl.load.java.f.l;
                name = t0Var.getName();
                kotlin.jvm.internal.i.e(name, "getName(...)");
                if (!kotlin.reflect.jvm.internal.impl.load.java.f.b(name)) {
                    t0VarB = B(t0Var);
                    if (t0VarB != null) {
                        kotlin.reflect.jvm.internal.impl.name.f name12 = t0Var.getName();
                        kotlin.jvm.internal.i.e(name12, "getName(...)");
                        linkedHashSetI = I(name12);
                        if (!linkedHashSetI.isEmpty()) {
                            while (r12.hasNext()) {
                                if (t0Var4.isSuspend()) {
                                }
                            }
                        }
                    }
                    return true;
                }
                kotlin.reflect.jvm.internal.impl.name.f name13 = t0Var.getName();
                kotlin.jvm.internal.i.e(name13, "getName(...)");
                LinkedHashSet linkedHashSetI5 = I(name13);
                arrayList = new ArrayList();
                it = linkedHashSetI5.iterator();
                while (it.hasNext()) {
                    tVarA = kotlin.reflect.jvm.internal.impl.load.java.f.a((t0) it.next());
                    if (tVarA != null) {
                        arrayList.add(tVarA);
                    }
                }
                if (arrayList.isEmpty()) {
                    t0VarB = B(t0Var);
                    if (t0VarB != null) {
                        kotlin.reflect.jvm.internal.impl.name.f name14 = t0Var.getName();
                        kotlin.jvm.internal.i.e(name14, "getName(...)");
                        linkedHashSetI = I(name14);
                        if (!linkedHashSetI.isEmpty()) {
                            while (r12.hasNext()) {
                                if (t0Var4.isSuspend()) {
                                }
                            }
                        }
                    }
                    return true;
                }
                it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    if (K(t0Var, (kotlin.reflect.jvm.internal.impl.descriptors.t) it2.next())) {
                    }
                }
                t0VarB = B(t0Var);
                if (t0VarB != null) {
                    kotlin.reflect.jvm.internal.impl.name.f name15 = t0Var.getName();
                    kotlin.jvm.internal.i.e(name15, "getName(...)");
                    linkedHashSetI = I(name15);
                    if (!linkedHashSetI.isEmpty()) {
                        while (r12.hasNext()) {
                            if (t0Var4.isSuspend()) {
                            }
                        }
                    }
                }
                return true;
            }
            it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                if (E((t0) it3.next(), t0Var2)) {
                }
            }
            int i4 = kotlin.reflect.jvm.internal.impl.load.java.f.l;
            name = t0Var.getName();
            kotlin.jvm.internal.i.e(name, "getName(...)");
            if (!kotlin.reflect.jvm.internal.impl.load.java.f.b(name)) {
                t0VarB = B(t0Var);
                if (t0VarB != null) {
                    kotlin.reflect.jvm.internal.impl.name.f name16 = t0Var.getName();
                    kotlin.jvm.internal.i.e(name16, "getName(...)");
                    linkedHashSetI = I(name16);
                    if (!linkedHashSetI.isEmpty()) {
                        while (r12.hasNext()) {
                            if (t0Var4.isSuspend()) {
                            }
                        }
                    }
                }
                return true;
            }
            kotlin.reflect.jvm.internal.impl.name.f name17 = t0Var.getName();
            kotlin.jvm.internal.i.e(name17, "getName(...)");
            LinkedHashSet linkedHashSetI6 = I(name17);
            arrayList = new ArrayList();
            it = linkedHashSetI6.iterator();
            while (it.hasNext()) {
                tVarA = kotlin.reflect.jvm.internal.impl.load.java.f.a((t0) it.next());
                if (tVarA != null) {
                    arrayList.add(tVarA);
                }
            }
            if (arrayList.isEmpty()) {
                t0VarB = B(t0Var);
                if (t0VarB != null) {
                    kotlin.reflect.jvm.internal.impl.name.f name18 = t0Var.getName();
                    kotlin.jvm.internal.i.e(name18, "getName(...)");
                    linkedHashSetI = I(name18);
                    if (!linkedHashSetI.isEmpty()) {
                        while (r12.hasNext()) {
                            if (t0Var4.isSuspend()) {
                            }
                        }
                    }
                }
                return true;
            }
            it2 = arrayList.iterator();
            while (it2.hasNext()) {
                if (K(t0Var, (kotlin.reflect.jvm.internal.impl.descriptors.t) it2.next())) {
                }
            }
            t0VarB = B(t0Var);
            if (t0VarB != null) {
                kotlin.reflect.jvm.internal.impl.name.f name19 = t0Var.getName();
                kotlin.jvm.internal.i.e(name19, "getName(...)");
                linkedHashSetI = I(name19);
                if (!linkedHashSetI.isEmpty()) {
                    while (r12.hasNext()) {
                        if (t0Var4.isSuspend()) {
                        }
                    }
                }
            }
            return true;
        }
        Iterator it4 = iterable.iterator();
        while (it4.hasNext()) {
            Set<kotlin.reflect.jvm.internal.impl.descriptors.n0> setJ = J((kotlin.reflect.jvm.internal.impl.name.f) it4.next());
            if (setJ == null || !setJ.isEmpty()) {
                for (kotlin.reflect.jvm.internal.impl.descriptors.n0 n0Var : setJ) {
                    if (C(n0Var, new t(t0Var, this))) {
                        if (!n0Var.I()) {
                            String strB2 = t0Var.getName().b();
                            kotlin.jvm.internal.i.e(strB2, "asString(...)");
                            if (!kotlin.text.t.t(strB2, "set", false)) {
                            }
                        }
                    }
                }
            }
        }
        ArrayList arrayList4 = SpecialGenericSignatures.a;
        kotlin.reflect.jvm.internal.impl.name.f name20 = t0Var.getName();
        kotlin.jvm.internal.i.e(name20, "getName(...)");
        fVar = (kotlin.reflect.jvm.internal.impl.name.f) SpecialGenericSignatures.k.get(name20);
        if (fVar == null) {
            int i5 = kotlin.reflect.jvm.internal.impl.load.java.f.l;
            name = t0Var.getName();
            kotlin.jvm.internal.i.e(name, "getName(...)");
            if (!kotlin.reflect.jvm.internal.impl.load.java.f.b(name)) {
                t0VarB = B(t0Var);
                if (t0VarB != null) {
                    kotlin.reflect.jvm.internal.impl.name.f name110 = t0Var.getName();
                    kotlin.jvm.internal.i.e(name110, "getName(...)");
                    linkedHashSetI = I(name110);
                    if (!linkedHashSetI.isEmpty()) {
                        while (r12.hasNext()) {
                            if (t0Var4.isSuspend() || !D(t0VarB, t0Var4)) {
                            }
                        }
                    }
                }
                return true;
            }
            kotlin.reflect.jvm.internal.impl.name.f name111 = t0Var.getName();
            kotlin.jvm.internal.i.e(name111, "getName(...)");
            LinkedHashSet linkedHashSetI7 = I(name111);
            arrayList = new ArrayList();
            it = linkedHashSetI7.iterator();
            while (it.hasNext()) {
                tVarA = kotlin.reflect.jvm.internal.impl.load.java.f.a((t0) it.next());
                if (tVarA != null) {
                    arrayList.add(tVarA);
                }
            }
            if (arrayList.isEmpty()) {
                t0VarB = B(t0Var);
                if (t0VarB != null) {
                    kotlin.reflect.jvm.internal.impl.name.f name112 = t0Var.getName();
                    kotlin.jvm.internal.i.e(name112, "getName(...)");
                    linkedHashSetI = I(name112);
                    if (!linkedHashSetI.isEmpty()) {
                        while (r12.hasNext()) {
                            if (t0Var4.isSuspend()) {
                            }
                        }
                    }
                }
                return true;
            }
            it2 = arrayList.iterator();
            while (it2.hasNext()) {
                if (K(t0Var, (kotlin.reflect.jvm.internal.impl.descriptors.t) it2.next())) {
                }
            }
            t0VarB = B(t0Var);
            if (t0VarB != null) {
                kotlin.reflect.jvm.internal.impl.name.f name113 = t0Var.getName();
                kotlin.jvm.internal.i.e(name113, "getName(...)");
                linkedHashSetI = I(name113);
                if (!linkedHashSetI.isEmpty()) {
                    while (r12.hasNext()) {
                        if (t0Var4.isSuspend()) {
                        }
                    }
                }
            }
            return true;
        }
        LinkedHashSet linkedHashSetI8 = I(fVar);
        arrayList2 = new ArrayList();
        while (r4.hasNext()) {
            t0Var3 = (t0) obj;
            kotlin.jvm.internal.i.f(t0Var3, "<this>");
            if (kotlin.reflect.jvm.internal.impl.load.java.i0.b(t0Var3) != null) {
                arrayList2.add(obj);
            }
        }
        if (arrayList2.isEmpty()) {
            int i6 = kotlin.reflect.jvm.internal.impl.load.java.f.l;
            name = t0Var.getName();
            kotlin.jvm.internal.i.e(name, "getName(...)");
            if (!kotlin.reflect.jvm.internal.impl.load.java.f.b(name)) {
                t0VarB = B(t0Var);
                if (t0VarB != null) {
                    kotlin.reflect.jvm.internal.impl.name.f name114 = t0Var.getName();
                    kotlin.jvm.internal.i.e(name114, "getName(...)");
                    linkedHashSetI = I(name114);
                    if (!linkedHashSetI.isEmpty()) {
                        while (r12.hasNext()) {
                            if (t0Var4.isSuspend()) {
                            }
                        }
                    }
                }
                return true;
            }
            kotlin.reflect.jvm.internal.impl.name.f name115 = t0Var.getName();
            kotlin.jvm.internal.i.e(name115, "getName(...)");
            LinkedHashSet linkedHashSetI9 = I(name115);
            arrayList = new ArrayList();
            it = linkedHashSetI9.iterator();
            while (it.hasNext()) {
                tVarA = kotlin.reflect.jvm.internal.impl.load.java.f.a((t0) it.next());
                if (tVarA != null) {
                    arrayList.add(tVarA);
                }
            }
            if (arrayList.isEmpty()) {
                t0VarB = B(t0Var);
                if (t0VarB != null) {
                    kotlin.reflect.jvm.internal.impl.name.f name116 = t0Var.getName();
                    kotlin.jvm.internal.i.e(name116, "getName(...)");
                    linkedHashSetI = I(name116);
                    if (!linkedHashSetI.isEmpty()) {
                        while (r12.hasNext()) {
                            if (t0Var4.isSuspend()) {
                            }
                        }
                    }
                }
                return true;
            }
            it2 = arrayList.iterator();
            while (it2.hasNext()) {
                if (K(t0Var, (kotlin.reflect.jvm.internal.impl.descriptors.t) it2.next())) {
                }
            }
            t0VarB = B(t0Var);
            if (t0VarB != null) {
                kotlin.reflect.jvm.internal.impl.name.f name117 = t0Var.getName();
                kotlin.jvm.internal.i.e(name117, "getName(...)");
                linkedHashSetI = I(name117);
                if (!linkedHashSetI.isEmpty()) {
                    while (r12.hasNext()) {
                        if (t0Var4.isSuspend()) {
                        }
                    }
                }
            }
            return true;
        }
        kotlin.reflect.jvm.internal.impl.descriptors.t.a<? extends kotlin.reflect.jvm.internal.impl.descriptors.t> aVarY1 = t0Var.y0();
        aVarY1.j(fVar);
        aVarY1.r();
        aVarY1.n();
        kotlin.reflect.jvm.internal.impl.descriptors.t tVarBuild2 = aVarY1.build();
        kotlin.jvm.internal.i.c(tVarBuild2);
        t0Var2 = (t0) tVarBuild2;
        if (arrayList2.isEmpty()) {
            int i7 = kotlin.reflect.jvm.internal.impl.load.java.f.l;
            name = t0Var.getName();
            kotlin.jvm.internal.i.e(name, "getName(...)");
            if (!kotlin.reflect.jvm.internal.impl.load.java.f.b(name)) {
                t0VarB = B(t0Var);
                if (t0VarB != null) {
                    kotlin.reflect.jvm.internal.impl.name.f name118 = t0Var.getName();
                    kotlin.jvm.internal.i.e(name118, "getName(...)");
                    linkedHashSetI = I(name118);
                    if (!linkedHashSetI.isEmpty()) {
                        while (r12.hasNext()) {
                            if (t0Var4.isSuspend()) {
                            }
                        }
                    }
                }
                return true;
            }
            kotlin.reflect.jvm.internal.impl.name.f name119 = t0Var.getName();
            kotlin.jvm.internal.i.e(name119, "getName(...)");
            LinkedHashSet linkedHashSetI10 = I(name119);
            arrayList = new ArrayList();
            it = linkedHashSetI10.iterator();
            while (it.hasNext()) {
                tVarA = kotlin.reflect.jvm.internal.impl.load.java.f.a((t0) it.next());
                if (tVarA != null) {
                    arrayList.add(tVarA);
                }
            }
            if (arrayList.isEmpty()) {
                t0VarB = B(t0Var);
                if (t0VarB != null) {
                    kotlin.reflect.jvm.internal.impl.name.f name1110 = t0Var.getName();
                    kotlin.jvm.internal.i.e(name1110, "getName(...)");
                    linkedHashSetI = I(name1110);
                    if (!linkedHashSetI.isEmpty()) {
                        while (r12.hasNext()) {
                            if (t0Var4.isSuspend()) {
                            }
                        }
                    }
                }
                return true;
            }
            it2 = arrayList.iterator();
            while (it2.hasNext()) {
                if (K(t0Var, (kotlin.reflect.jvm.internal.impl.descriptors.t) it2.next())) {
                }
            }
            t0VarB = B(t0Var);
            if (t0VarB != null) {
                kotlin.reflect.jvm.internal.impl.name.f name1111 = t0Var.getName();
                kotlin.jvm.internal.i.e(name1111, "getName(...)");
                linkedHashSetI = I(name1111);
                if (!linkedHashSetI.isEmpty()) {
                    while (r12.hasNext()) {
                        if (t0Var4.isSuspend()) {
                        }
                    }
                }
            }
            return true;
        }
        it3 = arrayList2.iterator();
        while (it3.hasNext()) {
            if (E((t0) it3.next(), t0Var2)) {
            }
        }
        int i8 = kotlin.reflect.jvm.internal.impl.load.java.f.l;
        name = t0Var.getName();
        kotlin.jvm.internal.i.e(name, "getName(...)");
        if (!kotlin.reflect.jvm.internal.impl.load.java.f.b(name)) {
            t0VarB = B(t0Var);
            if (t0VarB != null) {
                kotlin.reflect.jvm.internal.impl.name.f name1112 = t0Var.getName();
                kotlin.jvm.internal.i.e(name1112, "getName(...)");
                linkedHashSetI = I(name1112);
                if (!linkedHashSetI.isEmpty()) {
                    while (r12.hasNext()) {
                        if (t0Var4.isSuspend()) {
                        }
                    }
                }
            }
            return true;
        }
        kotlin.reflect.jvm.internal.impl.name.f name1113 = t0Var.getName();
        kotlin.jvm.internal.i.e(name1113, "getName(...)");
        LinkedHashSet linkedHashSetI11 = I(name1113);
        arrayList = new ArrayList();
        it = linkedHashSetI11.iterator();
        while (it.hasNext()) {
            tVarA = kotlin.reflect.jvm.internal.impl.load.java.f.a((t0) it.next());
            if (tVarA != null) {
                arrayList.add(tVarA);
            }
        }
        if (arrayList.isEmpty()) {
            t0VarB = B(t0Var);
            if (t0VarB != null) {
                kotlin.reflect.jvm.internal.impl.name.f name1114 = t0Var.getName();
                kotlin.jvm.internal.i.e(name1114, "getName(...)");
                linkedHashSetI = I(name1114);
                if (!linkedHashSetI.isEmpty()) {
                    while (r12.hasNext()) {
                        if (t0Var4.isSuspend()) {
                        }
                    }
                }
            }
            return true;
        }
        it2 = arrayList.iterator();
        while (it2.hasNext()) {
            if (K(t0Var, (kotlin.reflect.jvm.internal.impl.descriptors.t) it2.next())) {
            }
        }
        t0VarB = B(t0Var);
        if (t0VarB != null) {
            kotlin.reflect.jvm.internal.impl.name.f name1115 = t0Var.getName();
            kotlin.jvm.internal.i.e(name1115, "getName(...)");
            linkedHashSetI = I(name1115);
            if (!linkedHashSetI.isEmpty()) {
                while (r12.hasNext()) {
                    if (t0Var4.isSuspend()) {
                    }
                }
            }
        }
        return true;
        return false;
    }

    public final void M(@NotNull kotlin.reflect.jvm.internal.impl.name.f name, @NotNull xv1.b location) {
        kotlin.jvm.internal.i.f(name, "name");
        kotlin.jvm.internal.i.f(location, "location");
        zv1.d dVar = this.b.a;
        wv1.a.a(dVar.n, location, this.n, name);
    }

    public final ArrayList N(kotlin.reflect.jvm.internal.impl.name.f fVar) {
        Collection<cw1.q> collectionD = this.e.invoke().d(fVar);
        ArrayList arrayList = new ArrayList(kotlin.collections.s.m(collectionD));
        Iterator<T> it = collectionD.iterator();
        while (it.hasNext()) {
            arrayList.add(t((cw1.q) it.next()));
        }
        return arrayList;
    }

    public final ArrayList O(kotlin.reflect.jvm.internal.impl.name.f fVar) {
        LinkedHashSet linkedHashSetI = I(fVar);
        ArrayList arrayList = new ArrayList();
        for (Object obj : linkedHashSetI) {
            t0 t0Var = (t0) obj;
            kotlin.jvm.internal.i.f(t0Var, "<this>");
            if (kotlin.reflect.jvm.internal.impl.load.java.i0.b(t0Var) == null && kotlin.reflect.jvm.internal.impl.load.java.f.a(t0Var) == null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.h0, nw1.k, nw1.j
    @NotNull
    public final Collection b(@NotNull kotlin.reflect.jvm.internal.impl.name.f name, @NotNull NoLookupLocation location) {
        kotlin.jvm.internal.i.f(name, "name");
        kotlin.jvm.internal.i.f(location, "location");
        M(name, location);
        return super.b(name, location);
    }

    @Override // nw1.k, nw1.m
    @Nullable
    public final kotlin.reflect.jvm.internal.impl.descriptors.f e(@NotNull kotlin.reflect.jvm.internal.impl.name.f name, @NotNull xv1.b location) {
        kotlin.reflect.jvm.internal.impl.storage.h<kotlin.reflect.jvm.internal.impl.name.f, kotlin.reflect.jvm.internal.impl.descriptors.d> hVar;
        kotlin.reflect.jvm.internal.impl.descriptors.d dVarInvoke;
        kotlin.jvm.internal.i.f(name, "name");
        kotlin.jvm.internal.i.f(location, "location");
        M(name, location);
        v vVar = this.c;
        return (vVar == null || (hVar = vVar.u) == null || (dVarInvoke = hVar.invoke(name)) == null) ? this.u.invoke(name) : dVarInvoke;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.h0, nw1.k, nw1.j
    @NotNull
    public final Collection<t0> g(@NotNull kotlin.reflect.jvm.internal.impl.name.f name, @NotNull xv1.b location) {
        kotlin.jvm.internal.i.f(name, "name");
        kotlin.jvm.internal.i.f(location, "location");
        M(name, location);
        return super.g(name, location);
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.h0
    @NotNull
    public final Set h(@NotNull nw1.d kindFilter, @Nullable nw1.i iVar) {
        kotlin.jvm.internal.i.f(kindFilter, "kindFilter");
        return kotlin.collections.o0.c(this.r.invoke(), this.t.invoke().keySet());
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.h0
    public final Set i(nw1.d kindFilter, nw1.i iVar) {
        kotlin.jvm.internal.i.f(kindFilter, "kindFilter");
        kotlin.reflect.jvm.internal.impl.descriptors.d dVar = this.n;
        Collection<kotlin.reflect.jvm.internal.impl.types.e0> supertypes = dVar.g().getSupertypes();
        kotlin.jvm.internal.i.e(supertypes, "getSupertypes(...)");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator<T> it = supertypes.iterator();
        while (it.hasNext()) {
            kotlin.collections.v.q(linkedHashSet, ((kotlin.reflect.jvm.internal.impl.types.e0) it.next()).l().a());
        }
        kotlin.reflect.jvm.internal.impl.storage.i<b> iVar2 = this.e;
        linkedHashSet.addAll(iVar2.invoke().a());
        linkedHashSet.addAll(iVar2.invoke().b());
        linkedHashSet.addAll(h(kindFilter, iVar));
        zv1.k kVar = this.b;
        linkedHashSet.addAll(kVar.a.x.f(dVar, kVar));
        return linkedHashSet;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.h0
    public final void j(@NotNull ArrayList arrayList, @NotNull kotlin.reflect.jvm.internal.impl.name.f name) {
        kotlin.jvm.internal.i.f(name, "name");
        boolean zM = this.o.m();
        kotlin.reflect.jvm.internal.impl.descriptors.d dVar = this.n;
        zv1.k kVar = this.b;
        if (zM) {
            kotlin.reflect.jvm.internal.impl.storage.i<b> iVar = this.e;
            if (iVar.invoke().e(name) != null) {
                if (arrayList.isEmpty()) {
                    cw1.v vVarE = iVar.invoke().e(name);
                    kotlin.jvm.internal.i.c(vVarE);
                    zv1.g gVarA = zv1.h.a(kVar, vVarE);
                    kotlin.reflect.jvm.internal.impl.name.f name2 = vVarE.getName();
                    zv1.d dVar2 = kVar.a;
                    JavaMethodDescriptor javaMethodDescriptorR0 = JavaMethodDescriptor.R0(dVar, gVarA, name2, dVar2.j.a(vVarE), true);
                    aw1.a aVarA = aw1.b.a(TypeUsage.COMMON, false, null, 6);
                    kotlin.reflect.jvm.internal.impl.types.e0 e0VarD = kVar.d.d(vVarE.getType(), aVarA);
                    kotlin.reflect.jvm.internal.impl.descriptors.q0 q0VarP = p();
                    EmptyList emptyList = EmptyList.INSTANCE;
                    Modality.Companion.getClass();
                    javaMethodDescriptorR0.Q0(null, q0VarP, emptyList, emptyList, emptyList, e0VarD, Modality.OPEN, kotlin.reflect.jvm.internal.impl.descriptors.p.e, null);
                    javaMethodDescriptorR0.S0(false, false);
                    dVar2.g.getClass();
                    arrayList.add(javaMethodDescriptorR0);
                } else {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        if (((t0) it.next()).e().isEmpty()) {
                        }
                    }
                    cw1.v vVarE2 = iVar.invoke().e(name);
                    kotlin.jvm.internal.i.c(vVarE2);
                    zv1.g gVarA2 = zv1.h.a(kVar, vVarE2);
                    kotlin.reflect.jvm.internal.impl.name.f name3 = vVarE2.getName();
                    zv1.d dVar3 = kVar.a;
                    JavaMethodDescriptor javaMethodDescriptorR1 = JavaMethodDescriptor.R0(dVar, gVarA2, name3, dVar3.j.a(vVarE2), true);
                    aw1.a aVarA2 = aw1.b.a(TypeUsage.COMMON, false, null, 6);
                    kotlin.reflect.jvm.internal.impl.types.e0 e0VarD2 = kVar.d.d(vVarE2.getType(), aVarA2);
                    kotlin.reflect.jvm.internal.impl.descriptors.q0 q0VarP2 = p();
                    EmptyList emptyList2 = EmptyList.INSTANCE;
                    Modality.Companion.getClass();
                    javaMethodDescriptorR1.Q0(null, q0VarP2, emptyList2, emptyList2, emptyList2, e0VarD2, Modality.OPEN, kotlin.reflect.jvm.internal.impl.descriptors.p.e, null);
                    javaMethodDescriptorR1.S0(false, false);
                    dVar3.g.getClass();
                    arrayList.add(javaMethodDescriptorR1);
                }
            }
        }
        kVar.a.x.g(dVar, name, arrayList, kVar);
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.h0
    public final b k() {
        return new a(this.o, s.a);
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.h0
    public final void m(@NotNull LinkedHashSet linkedHashSet, @NotNull kotlin.reflect.jvm.internal.impl.name.f name) {
        kotlin.jvm.internal.i.f(name, "name");
        LinkedHashSet linkedHashSetI = I(name);
        ArrayList arrayList = SpecialGenericSignatures.a;
        if (!SpecialGenericSignatures.j.contains(name) && !kotlin.reflect.jvm.internal.impl.load.java.f.b(name)) {
            if (!linkedHashSetI.isEmpty()) {
                Iterator it = linkedHashSetI.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (((kotlin.reflect.jvm.internal.impl.descriptors.t) it.next()).isSuspend()) {
                        }
                    }
                }
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : linkedHashSetI) {
                if (L((t0) obj)) {
                    arrayList2.add(obj);
                }
            }
            w(linkedHashSet, name, arrayList2, false);
            return;
        }
        xw1.g gVar = new xw1.g();
        LinkedHashSet linkedHashSetD = yv1.b.d(name, linkedHashSetI, EmptyList.INSTANCE, this.n, kotlin.reflect.jvm.internal.impl.serialization.deserialization.u.a, this.b.a.u.e);
        x(name, linkedHashSet, linkedHashSetD, linkedHashSet, new LazyJavaClassMemberScope$computeNonDeclaredFunctions$3(this));
        x(name, linkedHashSet, linkedHashSetD, gVar, new LazyJavaClassMemberScope$computeNonDeclaredFunctions$4(this));
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : linkedHashSetI) {
            if (L((t0) obj2)) {
                arrayList3.add(obj2);
            }
        }
        w(linkedHashSet, name, kotlin.collections.y.V(arrayList3, gVar), true);
    }

    /* JADX WARN: Type inference failed for: r7v3, types: [java.lang.Object, kotlin.e] */
    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.h0
    public final void n(@NotNull ArrayList arrayList, @NotNull kotlin.reflect.jvm.internal.impl.name.f name) {
        cw1.q qVar;
        kotlin.jvm.internal.i.f(name, "name");
        boolean zK = this.o.k();
        zv1.k kVar = this.b;
        if (zK && (qVar = (cw1.q) kotlin.collections.y.a0(this.e.invoke().d(name))) != null) {
            kotlin.reflect.jvm.internal.impl.load.java.descriptors.e eVarJ0 = kotlin.reflect.jvm.internal.impl.load.java.descriptors.e.J0(this.n, zv1.h.a(kVar, qVar), Modality.FINAL, kotlin.reflect.jvm.internal.impl.load.java.j0.a(qVar.getVisibility()), false, qVar.getName(), kVar.a.j.a(qVar), false);
            tv1.n0 n0VarC = iw1.g.c(eVarJ0, rv1.g.a.a);
            eVarJ0.G0(n0VarC, null, null, null);
            kotlin.jvm.internal.i.f(kVar, "<this>");
            kotlin.reflect.jvm.internal.impl.types.e0 e0VarL = h0.l(qVar, new zv1.k(kVar.a, new zv1.m(kVar, eVarJ0, qVar, 0), kVar.c));
            EmptyList emptyList = EmptyList.INSTANCE;
            eVarJ0.I0(e0VarL, emptyList, p(), null, emptyList);
            n0VarC.m = e0VarL;
            arrayList.add(eVarJ0);
        }
        Set<kotlin.reflect.jvm.internal.impl.descriptors.n0> setJ = J(name);
        if (setJ.isEmpty()) {
            return;
        }
        xw1.g gVar = new xw1.g();
        xw1.g gVar2 = new xw1.g();
        y(setJ, arrayList, gVar, new u(this));
        y(kotlin.collections.o0.b(setJ, gVar), gVar2, null, new iw1.m(this, 1));
        LinkedHashSet linkedHashSetC = kotlin.collections.o0.c(setJ, gVar2);
        zv1.d dVar = kVar.a;
        arrayList.addAll(yv1.b.d(name, linkedHashSetC, arrayList, this.n, dVar.f, dVar.u.e));
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.h0
    @NotNull
    public final Set o(@NotNull nw1.d kindFilter) {
        kotlin.jvm.internal.i.f(kindFilter, "kindFilter");
        if (this.o.k()) {
            return a();
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(this.e.invoke().c());
        Collection<kotlin.reflect.jvm.internal.impl.types.e0> supertypes = this.n.g().getSupertypes();
        kotlin.jvm.internal.i.e(supertypes, "getSupertypes(...)");
        Iterator<T> it = supertypes.iterator();
        while (it.hasNext()) {
            kotlin.collections.v.q(linkedHashSet, ((kotlin.reflect.jvm.internal.impl.types.e0) it.next()).l().c());
        }
        return linkedHashSet;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.h0
    @Nullable
    public final kotlin.reflect.jvm.internal.impl.descriptors.q0 p() {
        kotlin.reflect.jvm.internal.impl.descriptors.d dVar = this.n;
        if (dVar != null) {
            int i = iw1.h.a;
            return dVar.C0();
        }
        iw1.h.a(0);
        throw null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.h0
    public final kotlin.reflect.jvm.internal.impl.descriptors.i q() {
        return this.n;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.h0
    public final boolean r(@NotNull JavaMethodDescriptor javaMethodDescriptor) {
        if (this.o.k()) {
            return false;
        }
        return L(javaMethodDescriptor);
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.h0
    @NotNull
    public final h0.a s(@NotNull cw1.q method, @NotNull ArrayList arrayList, @NotNull kotlin.reflect.jvm.internal.impl.types.e0 e0Var, @NotNull List valueParameters) {
        kotlin.jvm.internal.i.f(method, "method");
        kotlin.jvm.internal.i.f(valueParameters, "valueParameters");
        this.b.a.e.getClass();
        if (this.n == null) {
            yv1.n.a.a(1);
            throw null;
        }
        List list = Collections.EMPTY_LIST;
        if (list != null) {
            return new h0.a(e0Var, valueParameters, arrayList, list);
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "signatureErrors", "kotlin/reflect/jvm/internal/impl/load/java/components/SignaturePropagator$PropagatedSignature", "<init>"));
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.h0
    @NotNull
    public final String toString() {
        return "Lazy Java member scope for " + this.o.c();
    }

    public final void v(ArrayList arrayList, kotlin.reflect.jvm.internal.impl.load.java.descriptors.b bVar, int i, cw1.q qVar, kotlin.reflect.jvm.internal.impl.types.e0 e0Var, kotlin.reflect.jvm.internal.impl.types.e0 e0Var2) {
        rv1.g.a.C0153a c0153a = rv1.g.a.a;
        kotlin.reflect.jvm.internal.impl.name.f name = qVar.getName();
        if (e0Var != null) {
            arrayList.add(new x0(bVar, null, i, c0153a, name, p1.g(e0Var, false), qVar.E(), false, false, e0Var2 != null ? p1.g(e0Var2, false) : null, this.b.a.j.a(qVar)));
        } else {
            p1.a(2);
            throw null;
        }
    }

    public final void w(LinkedHashSet linkedHashSet, kotlin.reflect.jvm.internal.impl.name.f fVar, ArrayList arrayList, boolean z) {
        zv1.d dVar = this.b.a;
        LinkedHashSet<t0> linkedHashSetD = yv1.b.d(fVar, arrayList, linkedHashSet, this.n, dVar.f, dVar.u.e);
        if (!z) {
            linkedHashSet.addAll(linkedHashSetD);
            return;
        }
        ArrayList arrayListV = kotlin.collections.y.V(linkedHashSet, linkedHashSetD);
        ArrayList arrayList2 = new ArrayList(kotlin.collections.s.m(linkedHashSetD));
        for (t0 t0VarA : linkedHashSetD) {
            t0 t0Var = (t0) kotlin.reflect.jvm.internal.impl.load.java.i0.c(t0VarA);
            if (t0Var != null) {
                t0VarA = A(t0VarA, t0Var, arrayListV);
            }
            arrayList2.add(t0VarA);
        }
        linkedHashSet.addAll(arrayList2);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0067  */
    public final void x(kotlin.reflect.jvm.internal.impl.name.f fVar, LinkedHashSet linkedHashSet, LinkedHashSet linkedHashSet2, AbstractSet abstractSet, kv1.l lVar) {
        t0 t0VarA;
        Object next;
        t0 t0Var;
        t0 t0VarA2;
        Iterator it = linkedHashSet2.iterator();
        while (it.hasNext()) {
            t0 t0Var2 = (t0) it.next();
            t0 t0Var3 = (t0) kotlin.reflect.jvm.internal.impl.load.java.i0.b(t0Var2);
            t0 t0Var4 = null;
            if (t0Var3 != null) {
                String strA = kotlin.reflect.jvm.internal.impl.load.java.i0.a(t0Var3);
                kotlin.jvm.internal.i.c(strA);
                Iterator it2 = ((Collection) lVar.invoke(kotlin.reflect.jvm.internal.impl.name.f.i(strA))).iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        t0VarA = null;
                        break;
                    }
                    kotlin.reflect.jvm.internal.impl.descriptors.t.a<? extends kotlin.reflect.jvm.internal.impl.descriptors.t> aVarY0 = ((t0) it2.next()).y0();
                    aVarY0.j(fVar);
                    aVarY0.r();
                    aVarY0.n();
                    kotlin.reflect.jvm.internal.impl.descriptors.t tVarBuild = aVarY0.build();
                    kotlin.jvm.internal.i.c(tVarBuild);
                    t0 t0Var5 = (t0) tVarBuild;
                    if (E(t0Var3, t0Var5)) {
                        t0VarA = A(t0Var5, t0Var3, linkedHashSet);
                        break;
                    }
                }
            } else {
                t0VarA = null;
                break;
            }
            xw1.a.a(abstractSet, t0VarA);
            kotlin.reflect.jvm.internal.impl.descriptors.t tVarA = kotlin.reflect.jvm.internal.impl.load.java.f.a(t0Var2);
            if (tVarA == null) {
                t0VarA2 = null;
            } else {
                kotlin.reflect.jvm.internal.impl.name.f name = tVarA.getName();
                kotlin.jvm.internal.i.e(name, "getName(...)");
                Iterator it3 = ((Iterable) lVar.invoke(name)).iterator();
                do {
                    if (!it3.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it3.next();
                } while (!K((t0) next, tVarA));
                t0 t0Var6 = (t0) next;
                if (t0Var6 != null) {
                    kotlin.reflect.jvm.internal.impl.descriptors.t.a<? extends kotlin.reflect.jvm.internal.impl.descriptors.t> aVarY1 = t0Var6.y0();
                    List<f1> listE = tVarA.e();
                    kotlin.jvm.internal.i.e(listE, "getValueParameters(...)");
                    List<f1> list = listE;
                    ArrayList arrayList = new ArrayList(kotlin.collections.s.m(list));
                    Iterator<T> it4 = list.iterator();
                    while (it4.hasNext()) {
                        arrayList.add(((f1) it4.next()).getType());
                    }
                    List<f1> listE2 = t0Var6.e();
                    kotlin.jvm.internal.i.e(listE2, "getValueParameters(...)");
                    aVarY1.b(kotlin.reflect.jvm.internal.impl.load.java.descriptors.g.a(arrayList, listE2, tVarA));
                    aVarY1.r();
                    aVarY1.n();
                    aVarY1.p();
                    t0Var = (t0) aVarY1.build();
                } else {
                    t0Var = null;
                }
                if (t0Var == null) {
                    t0VarA2 = null;
                } else {
                    if (!L(t0Var)) {
                        t0Var = null;
                    }
                    if (t0Var != null) {
                        t0VarA2 = A(t0Var, tVarA, linkedHashSet);
                    } else {
                        t0VarA2 = null;
                    }
                }
            }
            xw1.a.a(abstractSet, t0VarA2);
            if (t0Var2.isSuspend()) {
                kotlin.reflect.jvm.internal.impl.name.f name2 = t0Var2.getName();
                kotlin.jvm.internal.i.e(name2, "getName(...)");
                Iterator it5 = ((Iterable) lVar.invoke(name2)).iterator();
                while (it5.hasNext()) {
                    t0 t0VarB = B((t0) it5.next());
                    if (t0VarB == null || !D(t0VarB, t0Var2)) {
                        t0VarB = null;
                    }
                    if (t0VarB != null) {
                        t0Var4 = t0VarB;
                        break;
                    }
                }
            }
            xw1.a.a(abstractSet, t0Var4);
        }
    }

    public final void y(Set set, AbstractCollection abstractCollection, xw1.g gVar, kv1.l lVar) {
        t0 t0VarH;
        tv1.o0 o0VarJ;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            kotlin.reflect.jvm.internal.impl.descriptors.n0 n0Var = (kotlin.reflect.jvm.internal.impl.descriptors.n0) it.next();
            kotlin.reflect.jvm.internal.impl.load.java.descriptors.d dVar = null;
            if (C(n0Var, lVar)) {
                t0 t0VarG = G(n0Var, lVar);
                kotlin.jvm.internal.i.c(t0VarG);
                if (n0Var.I()) {
                    t0VarH = H(n0Var, lVar);
                    kotlin.jvm.internal.i.c(t0VarH);
                } else {
                    t0VarH = null;
                }
                if (t0VarH != null) {
                    t0VarH.p();
                    t0VarG.p();
                }
                kotlin.reflect.jvm.internal.impl.load.java.descriptors.d dVar2 = new kotlin.reflect.jvm.internal.impl.load.java.descriptors.d(this.n, t0VarG, t0VarH, n0Var);
                kotlin.reflect.jvm.internal.impl.types.e0 returnType = t0VarG.getReturnType();
                kotlin.jvm.internal.i.c(returnType);
                EmptyList emptyList = EmptyList.INSTANCE;
                dVar2.I0(returnType, emptyList, p(), null, emptyList);
                tv1.n0 n0VarI = iw1.g.i(dVar2, t0VarG.getAnnotations(), false, t0VarG.f());
                n0VarI.l = t0VarG;
                n0VarI.F0(dVar2.getType());
                if (t0VarH != null) {
                    List<f1> listE = t0VarH.e();
                    kotlin.jvm.internal.i.e(listE, "getValueParameters(...)");
                    f1 f1Var = (f1) kotlin.collections.y.I(listE);
                    if (f1Var == null) {
                        throw new AssertionError("No parameter found for " + t0VarH);
                    }
                    o0VarJ = iw1.g.j(dVar2, t0VarH.getAnnotations(), f1Var.getAnnotations(), false, t0VarH.getVisibility(), t0VarH.f());
                    o0VarJ.l = t0VarH;
                } else {
                    o0VarJ = null;
                }
                dVar2.G0(n0VarI, o0VarJ, null, null);
                dVar = dVar2;
            }
            if (dVar != null) {
                abstractCollection.add(dVar);
                if (gVar != null) {
                    gVar.add(n0Var);
                    return;
                }
                return;
            }
        }
    }

    public final Collection<kotlin.reflect.jvm.internal.impl.types.e0> z() {
        boolean z = this.p;
        kotlin.reflect.jvm.internal.impl.descriptors.d dVar = this.n;
        if (!z) {
            return this.b.a.u.c.e(dVar);
        }
        Collection<kotlin.reflect.jvm.internal.impl.types.e0> supertypes = dVar.g().getSupertypes();
        kotlin.jvm.internal.i.e(supertypes, "getSupertypes(...)");
        return supertypes;
    }
}
