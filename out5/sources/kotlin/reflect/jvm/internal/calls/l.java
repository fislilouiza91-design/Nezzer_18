package kotlin.reflect.jvm.internal.calls;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.q;
import kotlin.collections.s;
import kotlin.collections.v;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.KotlinReflectionInternalError;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.a0;
import kotlin.reflect.jvm.internal.impl.descriptors.d1;
import kotlin.reflect.jvm.internal.impl.descriptors.f1;
import kotlin.reflect.jvm.internal.impl.descriptors.g1;
import kotlin.reflect.jvm.internal.impl.descriptors.n0;
import kotlin.reflect.jvm.internal.impl.descriptors.q0;
import kotlin.reflect.jvm.internal.impl.descriptors.t;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.e0;
import kotlin.reflect.jvm.internal.impl.types.n1;
import kotlin.reflect.jvm.internal.impl.types.p1;
import kotlin.reflect.jvm.internal.z2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nValueClassAwareCaller.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ValueClassAwareCaller.kt\nkotlin/reflect/jvm/internal/calls/ValueClassAwareCallerKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,392:1\n1#2:393\n1563#3:394\n1634#3,3:395\n1563#3:398\n1634#3,3:399\n1634#3,3:402\n1761#3,3:405\n1761#3,3:408\n1374#3:411\n1460#3,2:412\n1563#3:414\n1634#3,3:415\n1462#3,3:418\n*S KotlinDebug\n*F\n+ 1 ValueClassAwareCaller.kt\nkotlin/reflect/jvm/internal/calls/ValueClassAwareCallerKt\n*L\n262#1:394\n262#1:395,3\n264#1:398\n264#1:399,3\n308#1:402,3\n328#1:405,3\n329#1:408,3\n257#1:411\n257#1:412,2\n258#1:414\n258#1:415,3\n257#1:418,3\n*E\n"})
public final class l {
    @Nullable
    public static final Object a(@Nullable Object obj, @NotNull CallableMemberDescriptor callableMemberDescriptor) {
        e0 e0VarC;
        Class<?> clsH;
        return (((callableMemberDescriptor instanceof n0) && iw1.i.e((g1) callableMemberDescriptor)) || (e0VarC = c(callableMemberDescriptor)) == null || (clsH = h(e0VarC)) == null) ? obj : d(clsH, callableMemberDescriptor).invoke(obj, new Object[0]);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x005d  */
    /* JADX WARN: Code duplicated, block: B:23:0x0067  */
    /* JADX WARN: Code duplicated, block: B:28:0x0082  */
    /* JADX WARN: Code duplicated, block: B:31:0x0089  */
    /* JADX WARN: Code duplicated, block: B:40:0x0097 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:41:? A[LOOP:0: B:21:0x0061->B:41:?, LOOP_END, SYNTHETIC] */
    @NotNull
    public static final f b(@NotNull f fVar, @NotNull t descriptor, boolean z) {
        List<f1> list;
        Iterator<T> it;
        e0 type;
        e0 returnType;
        e0 e0VarC;
        kotlin.jvm.internal.i.f(descriptor, "descriptor");
        if (!iw1.i.a(descriptor)) {
            List<q0> listQ0 = descriptor.q0();
            kotlin.jvm.internal.i.e(listQ0, "getContextReceiverParameters(...)");
            List<q0> list2 = listQ0;
            if ((list2 instanceof Collection) && list2.isEmpty()) {
                List<f1> listE = descriptor.e();
                kotlin.jvm.internal.i.e(listE, "getValueParameters(...)");
                list = listE;
                if (!(list instanceof Collection)) {
                    it = list.iterator();
                    while (it.hasNext()) {
                        type = ((f1) it.next()).getType();
                        kotlin.jvm.internal.i.e(type, "getType(...)");
                        if (iw1.i.g(type)) {
                        }
                    }
                    returnType = descriptor.getReturnType();
                    if (returnType != null) {
                    }
                }
                it = list.iterator();
                while (it.hasNext()) {
                    type = ((f1) it.next()).getType();
                    kotlin.jvm.internal.i.e(type, "getType(...)");
                    if (iw1.i.g(type)) {
                    }
                }
                returnType = descriptor.getReturnType();
                if (returnType != null) {
                }
            }
            Iterator<T> it2 = list2.iterator();
            while (it2.hasNext()) {
                e0 type2 = ((q0) it2.next()).getType();
                kotlin.jvm.internal.i.e(type2, "getType(...)");
                if (iw1.i.g(type2)) {
                }
            }
            List<f1> listE2 = descriptor.e();
            kotlin.jvm.internal.i.e(listE2, "getValueParameters(...)");
            list = listE2;
            if (!(list instanceof Collection) && list.isEmpty()) {
                returnType = descriptor.getReturnType();
                return returnType != null ? fVar : fVar;
            }
            it = list.iterator();
            while (it.hasNext()) {
                type = ((f1) it.next()).getType();
                kotlin.jvm.internal.i.e(type, "getType(...)");
                if (iw1.i.g(type)) {
                }
            }
            returnType = descriptor.getReturnType();
            if ((returnType != null || !iw1.i.c(returnType)) && ((e0VarC = c(descriptor)) == null || !iw1.i.g(e0VarC))) {
            }
        }
        return new k(fVar, descriptor, z);
    }

    public static final e0 c(CallableMemberDescriptor callableMemberDescriptor) {
        q0 q0VarJ = callableMemberDescriptor.J();
        q0 q0VarG = callableMemberDescriptor.G();
        if (q0VarJ != null) {
            return q0VarJ.getType();
        }
        if (q0VarG != null) {
            if (callableMemberDescriptor instanceof kotlin.reflect.jvm.internal.impl.descriptors.h) {
                return q0VarG.getType();
            }
            kotlin.reflect.jvm.internal.impl.descriptors.i iVarD = callableMemberDescriptor.d();
            kotlin.reflect.jvm.internal.impl.descriptors.d dVar = iVarD instanceof kotlin.reflect.jvm.internal.impl.descriptors.d ? (kotlin.reflect.jvm.internal.impl.descriptors.d) iVarD : null;
            if (dVar != null) {
                return dVar.n();
            }
        }
        return null;
    }

    @NotNull
    public static final Method d(@NotNull Class<?> cls, @NotNull CallableMemberDescriptor descriptor) {
        kotlin.jvm.internal.i.f(descriptor, "descriptor");
        try {
            Method declaredMethod = cls.getDeclaredMethod("unbox-impl", new Class[0]);
            kotlin.jvm.internal.i.c(declaredMethod);
            return declaredMethod;
        } catch (NoSuchMethodException unused) {
            throw new KotlinReflectionInternalError("No unbox method found in inline class: " + cls + " (calling " + descriptor + ')');
        }
    }

    @Nullable
    public static final ArrayList e(@NotNull kotlin.reflect.jvm.internal.impl.types.n0 n0Var) {
        ArrayList arrayListF = f(n1.a(n0Var));
        if (arrayListF == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(s.m(arrayListF));
        Iterator it = arrayListF.iterator();
        while (it.hasNext()) {
            arrayList.add("unbox-impl-" + ((String) it.next()));
        }
        kotlin.reflect.jvm.internal.impl.descriptors.f fVarB = n0Var.F0().b();
        kotlin.jvm.internal.i.d(fVarB, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        Class<?> clsK = z2.k((kotlin.reflect.jvm.internal.impl.descriptors.d) fVarB);
        kotlin.jvm.internal.i.c(clsK);
        ArrayList arrayList2 = new ArrayList(s.m(arrayList));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList2.add(clsK.getDeclaredMethod((String) it2.next(), new Class[0]));
        }
        return arrayList2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.util.ArrayList] */
    public static final ArrayList f(kotlin.reflect.jvm.internal.impl.types.n0 n0Var) {
        ?? B;
        if (!iw1.i.h(n0Var)) {
            return null;
        }
        kotlin.reflect.jvm.internal.impl.descriptors.f fVarB = n0Var.F0().b();
        kotlin.jvm.internal.i.d(fVarB, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        int i = DescriptorUtilsKt.a;
        d1<kotlin.reflect.jvm.internal.impl.types.n0> d1VarO = ((kotlin.reflect.jvm.internal.impl.descriptors.d) fVarB).O();
        a0 a0Var = d1VarO instanceof a0 ? (a0) d1VarO : null;
        kotlin.jvm.internal.i.c(a0Var);
        ArrayList<Pair> arrayList = a0Var.a;
        ArrayList arrayList2 = new ArrayList();
        for (Pair pair : arrayList) {
            kotlin.reflect.jvm.internal.impl.name.f fVar = (kotlin.reflect.jvm.internal.impl.name.f) pair.component1();
            ArrayList arrayListF = f((kotlin.reflect.jvm.internal.impl.types.n0) pair.component2());
            if (arrayListF != null) {
                B = new ArrayList(s.m(arrayListF));
                Iterator it = arrayListF.iterator();
                while (it.hasNext()) {
                    B.add(fVar.d() + '-' + ((String) it.next()));
                }
            } else {
                B = q.b(fVar.d());
            }
            v.q(arrayList2, (Iterable) B);
        }
        return arrayList2;
    }

    @Nullable
    public static final Class<?> g(@Nullable kotlin.reflect.jvm.internal.impl.descriptors.i iVar) {
        if (!(iVar instanceof kotlin.reflect.jvm.internal.impl.descriptors.d) || !iw1.i.b(iVar)) {
            return null;
        }
        kotlin.reflect.jvm.internal.impl.descriptors.d dVar = (kotlin.reflect.jvm.internal.impl.descriptors.d) iVar;
        Class<?> clsK = z2.k(dVar);
        if (clsK != null) {
            return clsK;
        }
        throw new KotlinReflectionInternalError("Class object for the class " + dVar.getName() + " cannot be found (classId=" + DescriptorUtilsKt.f((kotlin.reflect.jvm.internal.impl.descriptors.f) iVar) + ')');
    }

    public static final Class<?> h(e0 e0Var) {
        kotlin.reflect.jvm.internal.impl.types.n0 n0VarI;
        Class<?> clsG = g(e0Var.F0().b());
        if (clsG == null) {
            return null;
        }
        if (p1.e(e0Var) && ((n0VarI = iw1.i.i(e0Var)) == null || p1.e(n0VarI) || qv1.l.G(n0VarI))) {
            return null;
        }
        return clsG;
    }
}
