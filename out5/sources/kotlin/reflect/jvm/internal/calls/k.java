package kotlin.reflect.jvm.internal.calls;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.builders.ListBuilder;
import kotlin.collections.d0;
import kotlin.collections.o;
import kotlin.collections.q;
import kotlin.collections.r;
import kotlin.collections.s;
import kotlin.collections.v;
import kotlin.collections.y;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.reflect.jvm.internal.KDeclarationContainerImpl;
import kotlin.reflect.jvm.internal.KotlinReflectionInternalError;
import kotlin.reflect.jvm.internal.impl.descriptors.f1;
import kotlin.reflect.jvm.internal.impl.descriptors.k0;
import kotlin.reflect.jvm.internal.impl.descriptors.q0;
import kotlin.reflect.jvm.internal.impl.descriptors.t;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.e0;
import kotlin.reflect.jvm.internal.impl.types.n0;
import kotlin.reflect.jvm.internal.impl.types.n1;
import kotlin.reflect.jvm.internal.z2;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nValueClassAwareCaller.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ValueClassAwareCaller.kt\nkotlin/reflect/jvm/internal/calls/ValueClassAwareCaller\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,392:1\n1761#2,3:393\n1563#2:396\n1634#2,3:397\n1761#2,3:409\n1634#2,3:412\n37#3:400\n36#3,3:401\n37#3:405\n36#3,3:406\n37#3:415\n36#3,3:416\n1#4:404\n*S KotlinDebug\n*F\n+ 1 ValueClassAwareCaller.kt\nkotlin/reflect/jvm/internal/calls/ValueClassAwareCaller\n*L\n45#1:393,3\n48#1:396\n48#1:397,3\n166#1:409,3\n184#1:412,3\n48#1:400\n48#1:401,3\n155#1:405\n155#1:406,3\n192#1:415\n192#1:416,3\n*E\n"})
public final class k<M extends Member> implements f<M> {
    public final boolean a;

    @NotNull
    public final f<M> b;
    public final M c;

    @NotNull
    public final a d;

    @NotNull
    public final IntRange[] e;
    public final boolean f;

    public static final class a {

        @NotNull
        public final IntRange a;

        @NotNull
        public final List<Method>[] b;

        @Nullable
        public final Method c;

        public a(@NotNull IntRange argumentRange, @NotNull List<Method>[] listArr, @Nullable Method method) {
            kotlin.jvm.internal.i.f(argumentRange, "argumentRange");
            this.a = argumentRange;
            this.b = listArr;
            this.c = method;
        }
    }

    @SourceDebugExtension({"SMAP\nValueClassAwareCaller.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ValueClassAwareCaller.kt\nkotlin/reflect/jvm/internal/calls/ValueClassAwareCaller$MultiFieldValueClassPrimaryConstructorCaller\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,392:1\n1563#2:393\n1634#2,3:394\n1573#2:397\n1604#2,3:398\n1563#2:401\n1634#2,3:402\n1607#2:405\n1374#2:406\n1460#2,2:407\n1563#2:409\n1634#2,3:410\n1462#2,3:413\n37#3:416\n36#3,3:417\n*S KotlinDebug\n*F\n+ 1 ValueClassAwareCaller.kt\nkotlin/reflect/jvm/internal/calls/ValueClassAwareCaller$MultiFieldValueClassPrimaryConstructorCaller\n*L\n224#1:393\n224#1:394,3\n232#1:397\n232#1:398,3\n234#1:401\n234#1:402,3\n232#1:405\n241#1:406\n241#1:407,2\n241#1:409\n241#1:410,3\n241#1:413,3\n241#1:416\n241#1:417,3\n*E\n"})
    public static final class b implements f {

        @NotNull
        public final Method a;

        @NotNull
        public final Method b;

        @NotNull
        public final ArrayList c;

        @NotNull
        public final ArrayList d;

        @NotNull
        public final ArrayList e;

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r7v10, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r7v11, types: [java.util.ArrayList] */
        /* JADX WARN: Type inference failed for: r7v9, types: [java.util.List] */
        public b(@NotNull t tVar, @NotNull KDeclarationContainerImpl container, @NotNull String constructorDesc, @NotNull List<? extends k0> list) {
            ?? B;
            kotlin.jvm.internal.i.f(container, "container");
            kotlin.jvm.internal.i.f(constructorDesc, "constructorDesc");
            Method methodFindMethodBySignature = container.findMethodBySignature("constructor-impl", constructorDesc);
            kotlin.jvm.internal.i.c(methodFindMethodBySignature);
            this.a = methodFindMethodBySignature;
            Method methodFindMethodBySignature2 = container.findMethodBySignature("box-impl", w.J(constructorDesc, "V") + kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.f.b(container.getJClass()));
            kotlin.jvm.internal.i.c(methodFindMethodBySignature2);
            this.b = methodFindMethodBySignature2;
            List<? extends k0> list2 = list;
            ArrayList arrayList = new ArrayList(s.m(list2));
            Iterator it = list2.iterator();
            while (true) {
                List listB = null;
                if (!it.hasNext()) {
                    break;
                }
                e0 type = ((k0) it.next()).getType();
                kotlin.jvm.internal.i.e(type, "getType(...)");
                n0 n0VarA = n1.a(type);
                ArrayList arrayListE = l.e(n0VarA);
                if (arrayListE == null) {
                    Class<?> clsH = l.h(n0VarA);
                    if (clsH != null) {
                        listB = q.b(l.d(clsH, tVar));
                    }
                } else {
                    listB = arrayListE;
                }
                arrayList.add(listB);
            }
            this.c = arrayList;
            ArrayList arrayList2 = new ArrayList(s.m(list2));
            int i = 0;
            for (Object obj : list2) {
                int i2 = i + 1;
                if (i < 0) {
                    r.l();
                    throw null;
                }
                kotlin.reflect.jvm.internal.impl.descriptors.f fVarB = ((k0) obj).getType().F0().b();
                kotlin.jvm.internal.i.d(fVarB, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                kotlin.reflect.jvm.internal.impl.descriptors.d dVar = (kotlin.reflect.jvm.internal.impl.descriptors.d) fVarB;
                List list3 = (List) this.c.get(i);
                if (list3 != null) {
                    List list4 = list3;
                    B = new ArrayList(s.m(list4));
                    Iterator it2 = list4.iterator();
                    while (it2.hasNext()) {
                        B.add(((Method) it2.next()).getReturnType());
                    }
                } else {
                    Class<?> clsK = z2.k(dVar);
                    kotlin.jvm.internal.i.c(clsK);
                    B = q.b(clsK);
                }
                arrayList2.add(B);
                i = i2;
            }
            this.d = arrayList2;
            this.e = s.n(arrayList2);
        }

        @Override // kotlin.reflect.jvm.internal.calls.f
        @NotNull
        public final List<Type> a() {
            return this.e;
        }

        @Override // kotlin.reflect.jvm.internal.calls.f
        public final /* bridge */ /* synthetic */ Member b() {
            return null;
        }

        @Override // kotlin.reflect.jvm.internal.calls.f
        public final boolean c() {
            return false;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r4v2, types: [java.util.List] */
        /* JADX WARN: Type inference failed for: r4v3 */
        /* JADX WARN: Type inference failed for: r4v5, types: [java.util.ArrayList] */
        @Override // kotlin.reflect.jvm.internal.calls.f
        @Nullable
        public final Object call(@NotNull Object[] args) throws IllegalAccessException, InvocationTargetException {
            ?? B;
            kotlin.jvm.internal.i.f(args, "args");
            ArrayList other = this.c;
            kotlin.jvm.internal.i.f(other, "other");
            int length = args.length;
            ArrayList<Pair> arrayList = new ArrayList(Math.min(s.m(other), length));
            int i = 0;
            for (Object obj : other) {
                if (i >= length) {
                    break;
                }
                arrayList.add(new Pair(args[i], obj));
                i++;
            }
            ArrayList arrayList2 = new ArrayList();
            for (Pair pair : arrayList) {
                Object objComponent1 = pair.component1();
                List list = (List) pair.component2();
                if (list != null) {
                    List list2 = list;
                    B = new ArrayList(s.m(list2));
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        B.add(((Method) it.next()).invoke(objComponent1, new Object[0]));
                    }
                } else {
                    B = q.b(objComponent1);
                }
                v.q(arrayList2, (Iterable) B);
            }
            Object[] array = arrayList2.toArray(new Object[0]);
            this.a.invoke(null, Arrays.copyOf(array, array.length));
            return this.b.invoke(null, Arrays.copyOf(array, array.length));
        }

        @Override // kotlin.reflect.jvm.internal.calls.f
        @NotNull
        public final Type getReturnType() {
            Class<?> returnType = this.b.getReturnType();
            kotlin.jvm.internal.i.e(returnType, "getReturnType(...)");
            return returnType;
        }
    }

    /* JADX WARN: Code duplicated, block: B:131:0x0298  */
    /* JADX WARN: Code duplicated, block: B:169:0x00d8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:27:0x007a A[LOOP:1: B:25:0x0074->B:27:0x007a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:38:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:39:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:61:0x0144  */
    /* JADX WARN: Code duplicated, block: B:96:0x01db  */
    /* JADX WARN: Multi-variable type inference failed */
    public k(@NotNull f fVar, @NotNull t descriptor, boolean z) {
        Class<?> clsH;
        Method declaredMethod;
        boolean z2;
        a aVar;
        List listE;
        ArrayList arrayList;
        Iterator it;
        boolean z3 = true;
        kotlin.jvm.internal.i.f(descriptor, "descriptor");
        this.a = z;
        if (fVar instanceof g.AbstractC0091g.c) {
            q0 q0VarJ = descriptor.J();
            q0VarJ = q0VarJ == null ? descriptor.G() : q0VarJ;
            e0 type = q0VarJ != null ? q0VarJ.getType() : null;
            if (type != null && iw1.i.h(type)) {
                if (z) {
                    List<f1> listE2 = descriptor.e();
                    kotlin.jvm.internal.i.e(listE2, "getValueParameters(...)");
                    List<f1> list = listE2;
                    if (!(list instanceof Collection) || !list.isEmpty()) {
                        Iterator<T> it2 = list.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                if (((f1) it2.next()).t0()) {
                                    ArrayList arrayListE = l.e(n1.a(type));
                                    kotlin.jvm.internal.i.c(arrayListE);
                                    arrayList = new ArrayList(s.m(arrayListE));
                                    it = arrayListE.iterator();
                                    while (it.hasNext()) {
                                        arrayList.add(((Method) it.next()).invoke(((g.AbstractC0091g.c) fVar).g, new Object[0]));
                                    }
                                    fVar = new g.AbstractC0091g.d((Method) ((g.AbstractC0091g) fVar).a, arrayList.toArray(new Object[0]));
                                }
                            }
                        }
                    }
                } else {
                    ArrayList arrayListE2 = l.e(n1.a(type));
                    kotlin.jvm.internal.i.c(arrayListE2);
                    arrayList = new ArrayList(s.m(arrayListE2));
                    it = arrayListE2.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((Method) it.next()).invoke(((g.AbstractC0091g.c) fVar).g, new Object[0]));
                    }
                    fVar = new g.AbstractC0091g.d((Method) ((g.AbstractC0091g) fVar).a, arrayList.toArray(new Object[0]));
                }
            }
        }
        this.b = fVar;
        this.c = (M) fVar.b();
        e0 returnType = descriptor.getReturnType();
        kotlin.jvm.internal.i.c(returnType);
        if (descriptor.isSuspend()) {
            n0 n0VarI = iw1.i.i(returnType);
            e0 e0VarJ = n0VarI != null ? TypeSubstitutor.d(returnType).j(n0VarI, Variance.INVARIANT) : null;
            if (e0VarJ == null || !qv1.l.G(e0VarJ)) {
                clsH = l.h(returnType);
                if (clsH != null) {
                    declaredMethod = clsH.getDeclaredMethod("box-impl", l.d(clsH, descriptor).getReturnType());
                    kotlin.jvm.internal.i.c(declaredMethod);
                } else {
                    declaredMethod = null;
                }
            } else {
                declaredMethod = null;
            }
        } else {
            clsH = l.h(returnType);
            if (clsH != null) {
                try {
                    declaredMethod = clsH.getDeclaredMethod("box-impl", l.d(clsH, descriptor).getReturnType());
                    kotlin.jvm.internal.i.c(declaredMethod);
                } catch (NoSuchMethodException unused) {
                    throw new KotlinReflectionInternalError("No box method found in inline class: " + clsH + " (calling " + descriptor + ')');
                }
            } else {
                declaredMethod = null;
            }
        }
        if (iw1.i.a(descriptor)) {
            IntRange.INSTANCE.getClass();
            aVar = new a(IntRange.EMPTY, new List[0], declaredMethod);
        } else {
            int i = -1;
            if ((!(fVar instanceof g.AbstractC0091g.c) || ((g.AbstractC0091g.c) fVar).f) && !(fVar instanceof g.AbstractC0091g.d)) {
                if (descriptor instanceof kotlin.reflect.jvm.internal.impl.descriptors.h) {
                    if (!(fVar instanceof e)) {
                        i = 0;
                    }
                } else if (descriptor.G() == null || (fVar instanceof e)) {
                    i = 0;
                } else {
                    kotlin.reflect.jvm.internal.impl.descriptors.i iVarD = descriptor.d();
                    kotlin.jvm.internal.i.e(iVarD, "getContainingDeclaration(...)");
                    if (iw1.i.f(iVarD)) {
                        i = 0;
                    } else {
                        i = 1;
                    }
                }
            }
            int i2 = fVar instanceof g.AbstractC0091g.d ? -((g.AbstractC0091g.d) fVar).f.length : i;
            Member memberB = fVar.b();
            ArrayList arrayList2 = new ArrayList();
            q0 q0VarJ2 = descriptor.J();
            e0 type2 = q0VarJ2 != null ? q0VarJ2.getType() : null;
            if (type2 != null) {
                arrayList2.add(type2);
            } else if (descriptor instanceof kotlin.reflect.jvm.internal.impl.descriptors.h) {
                kotlin.reflect.jvm.internal.impl.descriptors.d dVarV = ((kotlin.reflect.jvm.internal.impl.descriptors.h) descriptor).V();
                kotlin.jvm.internal.i.e(dVarV, "getConstructedClass(...)");
                if (dVarV.w()) {
                    kotlin.reflect.jvm.internal.impl.descriptors.i iVarD2 = dVarV.d();
                    kotlin.jvm.internal.i.d(iVarD2, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                    arrayList2.add(((kotlin.reflect.jvm.internal.impl.descriptors.d) iVarD2).n());
                }
            } else {
                kotlin.reflect.jvm.internal.impl.descriptors.i iVarD3 = descriptor.d();
                kotlin.jvm.internal.i.e(iVarD3, "getContainingDeclaration(...)");
                if (iVarD3 instanceof kotlin.reflect.jvm.internal.impl.descriptors.d) {
                    kotlin.reflect.jvm.internal.impl.descriptors.d dVar = (kotlin.reflect.jvm.internal.impl.descriptors.d) iVarD3;
                    if (iw1.i.f(dVar)) {
                        if (memberB == null) {
                            z2 = false;
                        } else {
                            Class<?> declaringClass = memberB.getDeclaringClass();
                            if (declaringClass == null ? false : !jv1.a.e(declaringClass).isValue()) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                        }
                        if (z2) {
                            n0 n0VarN = dVar.n();
                            kotlin.jvm.internal.i.e(n0VarN, "getDefaultType(...)");
                            arrayList2.add(sw1.c.j(n0VarN));
                        } else {
                            arrayList2.add(dVar.n());
                        }
                    }
                }
            }
            List<f1> listE3 = descriptor.e();
            kotlin.jvm.internal.i.e(listE3, "getValueParameters(...)");
            Iterator<T> it3 = listE3.iterator();
            while (it3.hasNext()) {
                arrayList2.add(((f1) it3.next()).getType());
            }
            Iterator it4 = arrayList2.iterator();
            int size = 0;
            while (it4.hasNext()) {
                ArrayList arrayListE3 = l.e(n1.a((e0) it4.next()));
                size += arrayListE3 != null ? arrayListE3.size() : 1;
            }
            int i3 = size + i2 + (descriptor.isSuspend() ? 1 : 0) + (this.a ? ((size + 31) / 32) + 1 : 0);
            boolean z4 = this.a;
            if (h.a(this) != i3) {
                throw new KotlinReflectionInternalError("Inconsistent number of parameters in the descriptor and Java reflection object: " + h.a(this) + " != " + i3 + "\nCalling: " + descriptor + "\nParameter types: " + this.b.a() + ")\nDefault: " + z4);
            }
            IntRange intRangeE = kotlin.ranges.h.e(Math.max(i, 0), arrayList2.size() + i);
            List[] listArr = new List[i3];
            int i4 = 0;
            while (i4 < i3) {
                if (i4 <= intRangeE.getLast() && intRangeE.getFirst() <= i4) {
                    n0 n0VarA = n1.a((e0) arrayList2.get(i4 - i));
                    listE = l.e(n0VarA);
                    if (listE == null) {
                        Class<?> clsH2 = l.h(n0VarA);
                        if (clsH2 != null) {
                            listE = q.b(l.d(clsH2, descriptor));
                        } else {
                            listE = null;
                        }
                    }
                } else {
                    listE = null;
                }
                listArr[i4] = listE;
                i4++;
            }
            aVar = new a(intRangeE, listArr, declaredMethod);
        }
        this.d = aVar;
        ListBuilder listBuilderA = q.a();
        f<M> fVar2 = this.b;
        int length = fVar2 instanceof g.AbstractC0091g.d ? ((g.AbstractC0091g.d) fVar2).f.length : fVar2 instanceof g.AbstractC0091g.c ? 1 : 0;
        if (length > 0) {
            listBuilderA.add(kotlin.ranges.h.e(0, length));
        }
        List<Method>[] listArr2 = aVar.b;
        int length2 = listArr2.length;
        int i5 = 0;
        while (i5 < length2) {
            List<Method> list2 = listArr2[i5];
            int size2 = (list2 != null ? list2.size() : 1) + length;
            listBuilderA.add(kotlin.ranges.h.e(length, size2));
            i5++;
            length = size2;
        }
        this.e = (IntRange[]) listBuilderA.build().toArray(new IntRange[0]);
        IntRange intRange = this.d.a;
        if ((intRange instanceof Collection) && ((Collection) intRange).isEmpty()) {
            z3 = false;
        } else {
            Iterator it5 = intRange.iterator();
            while (it5.hasNext()) {
                List<Method> list3 = this.d.b[((d0) it5).c()];
                if (list3 != null && list3.size() > 1) {
                }
            }
            z3 = false;
        }
        this.f = z3;
    }

    @Override // kotlin.reflect.jvm.internal.calls.f
    @NotNull
    public final List<Type> a() {
        return this.b.a();
    }

    @Override // kotlin.reflect.jvm.internal.calls.f
    public final M b() {
        return this.c;
    }

    @Override // kotlin.reflect.jvm.internal.calls.f
    public final boolean c() {
        return this.b instanceof g.AbstractC0091g.a;
    }

    @Override // kotlin.reflect.jvm.internal.calls.f
    @Nullable
    public final Object call(@NotNull Object[] args) throws IllegalAccessException, InvocationTargetException {
        Method method;
        Object objInvoke;
        Object objE;
        Object objE2;
        kotlin.jvm.internal.i.f(args, "args");
        a aVar = this.d;
        IntRange intRange = aVar.a;
        List<Method>[] listArr = aVar.b;
        if (!intRange.isEmpty()) {
            if (this.f) {
                ListBuilder listBuilder = new ListBuilder(args.length);
                int first = intRange.getFirst();
                for (int i = 0; i < first; i++) {
                    listBuilder.add(args[i]);
                }
                int first2 = intRange.getFirst();
                int last = intRange.getLast();
                if (first2 <= last) {
                    while (true) {
                        List<Method> list = listArr[first2];
                        Object obj = args[first2];
                        if (list != null) {
                            for (Method method2 : list) {
                                if (obj != null) {
                                    objE2 = method2.invoke(obj, new Object[0]);
                                } else {
                                    Class<?> returnType = method2.getReturnType();
                                    kotlin.jvm.internal.i.e(returnType, "getReturnType(...)");
                                    objE2 = z2.e(returnType);
                                }
                                listBuilder.add(objE2);
                            }
                        } else {
                            listBuilder.add(obj);
                        }
                        if (first2 == last) {
                            break;
                        }
                        first2++;
                    }
                }
                int last2 = intRange.getLast() + 1;
                int length = args.length - 1;
                if (last2 <= length) {
                    while (true) {
                        listBuilder.add(args[last2]);
                        if (last2 == length) {
                            break;
                        }
                        last2++;
                    }
                }
                args = listBuilder.build().toArray(new Object[0]);
            } else {
                int length2 = args.length;
                Object[] objArr = new Object[length2];
                for (int i2 = 0; i2 < length2; i2++) {
                    int first3 = intRange.getFirst();
                    if (i2 > intRange.getLast() || first3 > i2) {
                        objE = args[i2];
                    } else {
                        List<Method> list2 = listArr[i2];
                        Method method3 = list2 != null ? (Method) y.Z(list2) : null;
                        objE = args[i2];
                        if (method3 != null) {
                            if (objE != null) {
                                objE = method3.invoke(objE, new Object[0]);
                            } else {
                                Class<?> returnType2 = method3.getReturnType();
                                kotlin.jvm.internal.i.e(returnType2, "getReturnType(...)");
                                objE = z2.e(returnType2);
                            }
                        }
                    }
                    objArr[i2] = objE;
                }
                args = objArr;
            }
        }
        Object objCall = this.b.call(args);
        return (objCall == CoroutineSingletons.COROUTINE_SUSPENDED || (method = aVar.c) == null || (objInvoke = method.invoke(null, objCall)) == null) ? objCall : objInvoke;
    }

    @NotNull
    public final IntRange d(int i) {
        IntRange[] intRangeArr = this.e;
        if (i >= 0 && i < intRangeArr.length) {
            return intRangeArr[i];
        }
        if (intRangeArr.length == 0) {
            return new IntRange(i, i);
        }
        int last = ((IntRange) o.u(intRangeArr)).getLast() + 1 + (i - intRangeArr.length);
        return new IntRange(last, last);
    }

    @Override // kotlin.reflect.jvm.internal.calls.f
    @NotNull
    public final Type getReturnType() {
        return this.b.getReturnType();
    }
}
