package kotlin.reflect.jvm.internal.impl.types;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.types.model.ArgumentList;
import kotlin.reflect.jvm.internal.impl.types.model.CaptureStatus;
import kotlin.reflect.jvm.internal.impl.types.model.TypeVariance;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nAbstractTypeChecker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AbstractTypeChecker.kt\norg/jetbrains/kotlin/types/AbstractTypeChecker\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 AbstractTypeChecker.kt\norg/jetbrains/kotlin/types/TypeCheckerState\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 TypeSystemContext.kt\norg/jetbrains/kotlin/types/model/TypeSystemContextKt\n*L\n1#1,884:1\n1#2:885\n1#2:899\n1#2:951\n1#2:986\n140#3,13:886\n153#3,13:900\n54#3,8:924\n140#3,13:938\n153#3,13:952\n140#3,13:973\n153#3,13:987\n1634#4,3:913\n1563#4:916\n1634#4,3:917\n1563#4:920\n1634#4,3:921\n1740#4,3:932\n1740#4,3:935\n774#4:965\n865#4:966\n866#4:972\n1374#4:1000\n1460#4,5:1001\n1761#4,3:1006\n1761#4,3:1009\n614#5,5:967\n*S KotlinDebug\n*F\n+ 1 AbstractTypeChecker.kt\norg/jetbrains/kotlin/types/AbstractTypeChecker\n*L\n383#1:899\n671#1:951\n741#1:986\n383#1:886,13\n383#1:900,13\n527#1:924,8\n671#1:938,13\n671#1:952,13\n741#1:973,13\n741#1:987,13\n426#1:913,3\n429#1:916\n429#1:917,3\n442#1:920\n442#1:921,3\n609#1:932,3\n620#1:935,3\n716#1:965\n716#1:966\n716#1:972\n750#1:1000\n750#1:1001,5\n336#1:1006,3\n344#1:1009,3\n717#1:967,5\n*E\n"})
public final class f {

    @NotNull
    public static final f a = new f();

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[TypeVariance.values().length];
            try {
                iArr[TypeVariance.INV.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TypeVariance.OUT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TypeVariance.IN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
            int[] iArr2 = new int[TypeCheckerState.LowerCapturedTypePolicy.values().length];
            try {
                iArr2[TypeCheckerState.LowerCapturedTypePolicy.CHECK_ONLY_LOWER.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[TypeCheckerState.LowerCapturedTypePolicy.CHECK_SUBTYPE_AND_LOWER.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[TypeCheckerState.LowerCapturedTypePolicy.SKIP_LOWER.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            b = iArr2;
        }
    }

    public static final boolean a(kotlin.reflect.jvm.internal.impl.types.checker.b bVar, rw1.e eVar) {
        s1 s1VarH;
        return bVar.k(eVar) || ((eVar instanceof rw1.a) && (s1VarH = bVar.h(bVar.d(bVar.R((rw1.a) eVar)))) != null && bVar.k(bVar.d0(s1VarH)));
    }

    public static final boolean b(kotlin.reflect.jvm.internal.impl.types.checker.b bVar, TypeCheckerState typeCheckerState, rw1.e eVar, rw1.e eVar2, boolean z) {
        Set<rw1.d> setM = bVar.m(eVar);
        if (androidx.fragment.app.g0.b(setM) && setM.isEmpty()) {
            return false;
        }
        for (rw1.d dVar : setM) {
            if (kotlin.jvm.internal.i.a(bVar.i(dVar), bVar.n(eVar2))) {
                return true;
            }
            if (z && i(a, typeCheckerState, eVar2, dVar)) {
                return true;
            }
        }
        return false;
    }

    public static List c(TypeCheckerState typeCheckerState, rw1.e eVar, rw1.i iVar) {
        TypeCheckerState.a aVarQ;
        kotlin.reflect.jvm.internal.impl.types.checker.b bVar = typeCheckerState.c;
        bVar.e(eVar, iVar);
        if (!bVar.G(iVar) && bVar.M(eVar)) {
            return EmptyList.INSTANCE;
        }
        if (bVar.w(iVar)) {
            if (!bVar.A(bVar.n(eVar), iVar)) {
                return EmptyList.INSTANCE;
            }
            n0 n0VarB = bVar.b(eVar, CaptureStatus.FOR_SUBTYPING);
            if (n0VarB != null) {
                eVar = n0VarB;
            }
            return kotlin.collections.q.b(eVar);
        }
        xw1.f fVar = new xw1.f();
        typeCheckerState.b();
        ArrayDeque<rw1.e> arrayDeque = typeCheckerState.g;
        kotlin.jvm.internal.i.c(arrayDeque);
        xw1.g gVar = typeCheckerState.h;
        kotlin.jvm.internal.i.c(gVar);
        arrayDeque.push(eVar);
        while (!arrayDeque.isEmpty()) {
            rw1.e eVarPop = arrayDeque.pop();
            kotlin.jvm.internal.i.c(eVarPop);
            if (gVar.add(eVarPop)) {
                rw1.e eVarB = bVar.b(eVarPop, CaptureStatus.FOR_SUBTYPING);
                if (eVarB == null) {
                    eVarB = eVarPop;
                }
                if (bVar.A(bVar.n(eVarB), iVar)) {
                    fVar.add(eVarB);
                    aVarQ = TypeCheckerState.a.c.a;
                } else {
                    aVarQ = bVar.J(eVarB) == 0 ? TypeCheckerState.a.b.a : bVar.q(eVarB);
                }
                if (kotlin.jvm.internal.i.a(aVarQ, TypeCheckerState.a.c.a)) {
                    aVarQ = null;
                }
                if (aVarQ != null) {
                    Iterator<rw1.d> it = bVar.Z(bVar.n(eVarPop)).iterator();
                    while (it.hasNext()) {
                        arrayDeque.add(aVarQ.a(typeCheckerState, it.next()));
                    }
                }
            }
        }
        typeCheckerState.a();
        return fVar;
    }

    public static List d(TypeCheckerState typeCheckerState, rw1.e eVar, rw1.i iVar) {
        List listC = c(typeCheckerState, eVar, iVar);
        if (listC.size() >= 2) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listC) {
                kotlin.reflect.jvm.internal.impl.types.checker.b bVar = typeCheckerState.c;
                rw1.g gVarH = bVar.H((rw1.e) obj);
                int iM0 = bVar.m0(gVarH);
                int i = 0;
                while (true) {
                    if (i >= iM0) {
                        arrayList.add(obj);
                        break;
                    }
                    s1 s1VarH = bVar.h(bVar.v(gVarH, i));
                    if ((s1VarH != null ? bVar.g0(s1VarH) : null) != null) {
                        break;
                    }
                    i++;
                }
            }
            if (!arrayList.isEmpty()) {
                return arrayList;
            }
        }
        return listC;
    }

    public static boolean e(@NotNull TypeCheckerState typeCheckerState, @NotNull rw1.d a2, @NotNull rw1.d b) {
        kotlin.jvm.internal.i.f(a2, "a");
        kotlin.jvm.internal.i.f(b, "b");
        if (a2 == b) {
            return true;
        }
        f fVar = a;
        kotlin.reflect.jvm.internal.impl.types.checker.b bVar = typeCheckerState.c;
        if (g(bVar, a2) && g(bVar, b)) {
            kotlin.reflect.jvm.internal.impl.types.checker.f fVar2 = typeCheckerState.e;
            rw1.d dVarC = typeCheckerState.c(fVar2.a(a2));
            rw1.d dVarC2 = typeCheckerState.c(fVar2.a(b));
            n0 n0VarZ = bVar.z(dVarC);
            if (!bVar.A(bVar.i(dVarC), bVar.i(dVarC2))) {
                return false;
            }
            if (bVar.J(n0VarZ) == 0) {
                return bVar.F(dVarC) || bVar.F(dVarC2) || bVar.p(n0VarZ) == bVar.p(bVar.z(dVarC2));
            }
        }
        return i(fVar, typeCheckerState, a2, b) && i(fVar, typeCheckerState, b, a2);
    }

    public static rw1.j f(kotlin.reflect.jvm.internal.impl.types.checker.b bVar, rw1.d dVar, rw1.e eVar) {
        s1 s1VarH;
        int iJ = bVar.J(dVar);
        int i = 0;
        while (true) {
            if (i >= iJ) {
                return null;
            }
            rw1.h hVarE = bVar.E(dVar, i);
            rw1.h hVar = bVar.T(hVarE) ? null : hVarE;
            if (hVar != null && (s1VarH = bVar.h(hVar)) != null) {
                boolean z = bVar.k0(bVar.z(s1VarH)) && bVar.k0(bVar.z(eVar));
                if (s1VarH.equals(eVar) || (z && kotlin.jvm.internal.i.a(bVar.i(s1VarH), bVar.i(eVar)))) {
                    return bVar.I(bVar.i(dVar), i);
                }
                rw1.j jVarF = f(bVar, s1VarH, eVar);
                if (jVarF != null) {
                    return jVarF;
                }
            }
            i++;
        }
    }

    public static boolean g(kotlin.reflect.jvm.internal.impl.types.checker.b bVar, rw1.d dVar) {
        return (!bVar.a0(bVar.i(dVar)) || bVar.a(dVar) || bVar.n0(dVar) || bVar.C(dVar) || bVar.Q(dVar)) ? false : true;
    }

    public static boolean h(@NotNull TypeCheckerState typeCheckerState, @NotNull rw1.g capturedSubArguments, @NotNull rw1.e eVar) {
        boolean zE;
        kotlin.jvm.internal.i.f(capturedSubArguments, "capturedSubArguments");
        kotlin.reflect.jvm.internal.impl.types.checker.b bVar = typeCheckerState.c;
        e1 e1VarN = bVar.n(eVar);
        int iM0 = bVar.m0(capturedSubArguments);
        int iN = bVar.N(e1VarN);
        if (iM0 == iN && iM0 == bVar.J(eVar)) {
            for (int i = 0; i < iN; i++) {
                rw1.h hVarE = bVar.E(eVar, i);
                s1 s1VarH = bVar.h(hVarE);
                if (s1VarH != null) {
                    rw1.h hVarV = bVar.v(capturedSubArguments, i);
                    bVar.h0(hVarV);
                    TypeVariance typeVariance = TypeVariance.INV;
                    s1 s1VarH2 = bVar.h(hVarV);
                    kotlin.jvm.internal.i.c(s1VarH2);
                    TypeVariance declared = bVar.i0(bVar.I(e1VarN, i));
                    TypeVariance useSite = bVar.h0(hVarE);
                    kotlin.jvm.internal.i.f(declared, "declared");
                    kotlin.jvm.internal.i.f(useSite, "useSite");
                    if (declared == typeVariance) {
                        declared = useSite;
                    } else if (useSite != typeVariance && declared != useSite) {
                        declared = null;
                    }
                    if (declared == null) {
                        return typeCheckerState.a;
                    }
                    f fVar = a;
                    if (declared != typeVariance || (!j(bVar, s1VarH2, s1VarH, e1VarN) && !j(bVar, s1VarH, s1VarH2, e1VarN))) {
                        int i2 = typeCheckerState.f;
                        if (i2 > 100) {
                            throw new IllegalStateException(("Arguments depth is too high. Some related argument: " + s1VarH2).toString());
                        }
                        typeCheckerState.f = i2 + 1;
                        int i3 = a.a[declared.ordinal()];
                        if (i3 == 1) {
                            zE = e(typeCheckerState, s1VarH2, s1VarH);
                        } else if (i3 == 2) {
                            zE = i(fVar, typeCheckerState, s1VarH2, s1VarH);
                        } else {
                            if (i3 != 3) {
                                throw new NoWhenBranchMatchedException();
                            }
                            zE = i(fVar, typeCheckerState, s1VarH, s1VarH2);
                        }
                        typeCheckerState.f--;
                        if (!zE) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:163:0x0294  */
    /* JADX WARN: Code duplicated, block: B:191:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:363:0x010d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:364:0x0125 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:365:? A[LOOP:12: B:69:0x0113->B:365:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:366:0x0163 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:367:0x0176 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:368:? A[LOOP:13: B:85:0x0152->B:368:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:68:0x010f  */
    /* JADX WARN: Code duplicated, block: B:71:0x0119  */
    /* JADX WARN: Code duplicated, block: B:75:0x012c  */
    /* JADX WARN: Code duplicated, block: B:77:0x0134  */
    /* JADX WARN: Code duplicated, block: B:79:0x013a  */
    /* JADX WARN: Code duplicated, block: B:84:0x014e  */
    /* JADX WARN: Code duplicated, block: B:87:0x0158  */
    /* JADX WARN: Code duplicated, block: B:90:0x0163  */
    /* JADX WARN: Code duplicated, block: B:92:0x0169  */
    /* JADX WARN: Code duplicated, block: B:95:0x0176  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static boolean i(f fVar, TypeCheckerState typeCheckerState, rw1.d type, rw1.d type2) {
        Boolean boolValueOf;
        Boolean bool;
        List listC;
        TypeCheckerState.a aVar;
        s1 s1VarH;
        e1 e1VarN;
        e1 e1VarN2;
        rw1.j jVarF;
        Collection<rw1.d> collectionZ;
        Iterator<T> it;
        Collection<rw1.d> collectionZ2;
        Iterator<T> it2;
        boolean z;
        fVar.getClass();
        kotlin.jvm.internal.i.f(type, "subType");
        kotlin.jvm.internal.i.f(type2, "superType");
        if (type == type2) {
            return true;
        }
        typeCheckerState.getClass();
        kotlin.jvm.internal.i.f(type, "type");
        kotlin.reflect.jvm.internal.impl.types.checker.f fVar2 = typeCheckerState.e;
        rw1.d dVarC = typeCheckerState.c(fVar2.a(type));
        kotlin.jvm.internal.i.f(type2, "type");
        rw1.d dVarC2 = typeCheckerState.c(fVar2.a(type2));
        f fVar3 = a;
        kotlin.reflect.jvm.internal.impl.types.checker.b context = typeCheckerState.c;
        n0 n0VarZ = context.z(dVarC);
        n0 n0VarD0 = context.d0(dVarC2);
        if (!context.g(n0VarZ) && !context.g(n0VarD0)) {
            boolean zY = context.y(n0VarZ);
            boolean z2 = typeCheckerState.b;
            if (zY && context.y(n0VarD0)) {
                boolValueOf = Boolean.valueOf((context.n(n0VarZ) == context.n(n0VarD0) && ((context.K(n0VarZ) || !context.K(n0VarD0)) && (!context.p(n0VarZ) || context.p(n0VarD0)))) || z2);
            } else if (context.u(n0VarZ) || context.u(n0VarD0)) {
                boolValueOf = Boolean.valueOf(z2);
            } else {
                rw1.a aVarC = context.c(n0VarD0);
                rw1.d dVarC0 = aVarC != null ? context.c0(aVarC) : null;
                if (aVarC == null || dVarC0 == null) {
                    e1VarN = context.n(n0VarD0);
                    if (context.U(e1VarN)) {
                        context.p(n0VarD0);
                        collectionZ2 = context.Z(e1VarN);
                        if (!(collectionZ2 instanceof Collection) && collectionZ2.isEmpty()) {
                            z = true;
                            break;
                        }
                        it2 = collectionZ2.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                z = true;
                                break;
                            }
                            if (!i(fVar3, typeCheckerState, n0VarZ, (rw1.d) it2.next())) {
                                z = false;
                                break;
                            }
                        }
                        boolValueOf = Boolean.valueOf(z);
                    } else {
                        e1VarN2 = context.n(n0VarZ);
                        if (n0VarZ instanceof rw1.a) {
                            jVarF = f(context, n0VarD0, n0VarZ);
                            if (jVarF == null && context.j(jVarF, context.n(n0VarD0))) {
                                boolValueOf = Boolean.TRUE;
                            } else {
                                boolValueOf = null;
                            }
                        } else {
                            if (context.U(e1VarN2)) {
                                collectionZ = context.Z(e1VarN2);
                                if ((collectionZ instanceof Collection) || !collectionZ.isEmpty()) {
                                    it = collectionZ.iterator();
                                    while (true) {
                                        if (!it.hasNext()) {
                                            jVarF = f(context, n0VarD0, n0VarZ);
                                            if (jVarF == null) {
                                            }
                                        } else if (!(((rw1.d) it.next()) instanceof rw1.a)) {
                                        }
                                    }
                                } else {
                                    jVarF = f(context, n0VarD0, n0VarZ);
                                    if (jVarF == null) {
                                    }
                                }
                            }
                            boolValueOf = null;
                        }
                    }
                } else {
                    if (context.p(n0VarD0)) {
                        dVarC0 = context.o(dVarC0);
                    } else if (context.K(n0VarD0)) {
                        dVarC0 = context.X(dVarC0);
                    }
                    int i = a.b[TypeCheckerState.LowerCapturedTypePolicy.CHECK_SUBTYPE_AND_LOWER.ordinal()];
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                throw new NoWhenBranchMatchedException();
                            }
                        } else if (i(fVar3, typeCheckerState, n0VarZ, dVarC0)) {
                            boolValueOf = Boolean.TRUE;
                        }
                        e1VarN = context.n(n0VarD0);
                        if (context.U(e1VarN)) {
                            context.p(n0VarD0);
                            collectionZ2 = context.Z(e1VarN);
                            if (!(collectionZ2 instanceof Collection)) {
                                it2 = collectionZ2.iterator();
                                while (true) {
                                    if (!it2.hasNext()) {
                                        z = true;
                                        break;
                                    }
                                    if (!i(fVar3, typeCheckerState, n0VarZ, (rw1.d) it2.next())) {
                                        z = false;
                                        break;
                                    }
                                }
                            } else {
                                it2 = collectionZ2.iterator();
                                while (true) {
                                    if (!it2.hasNext()) {
                                        z = true;
                                        break;
                                    }
                                    if (!i(fVar3, typeCheckerState, n0VarZ, (rw1.d) it2.next())) {
                                        z = false;
                                        break;
                                    }
                                }
                            }
                            boolValueOf = Boolean.valueOf(z);
                        } else {
                            e1VarN2 = context.n(n0VarZ);
                            if (n0VarZ instanceof rw1.a) {
                                jVarF = f(context, n0VarD0, n0VarZ);
                                if (jVarF == null) {
                                    boolValueOf = null;
                                } else {
                                    boolValueOf = null;
                                }
                            } else {
                                if (context.U(e1VarN2)) {
                                    collectionZ = context.Z(e1VarN2);
                                    if (collectionZ instanceof Collection) {
                                        it = collectionZ.iterator();
                                        while (true) {
                                            if (!it.hasNext()) {
                                                jVarF = f(context, n0VarD0, n0VarZ);
                                                if (jVarF == null) {
                                                }
                                            } else if (!(((rw1.d) it.next()) instanceof rw1.a)) {
                                            }
                                        }
                                    } else {
                                        it = collectionZ.iterator();
                                        while (true) {
                                            if (!it.hasNext()) {
                                                jVarF = f(context, n0VarD0, n0VarZ);
                                                if (jVarF == null) {
                                                }
                                            } else if (!(((rw1.d) it.next()) instanceof rw1.a)) {
                                            }
                                        }
                                    }
                                }
                                boolValueOf = null;
                            }
                        }
                    } else {
                        boolValueOf = Boolean.valueOf(i(fVar3, typeCheckerState, n0VarZ, dVarC0));
                    }
                }
            }
        } else if (typeCheckerState.a) {
            boolValueOf = Boolean.TRUE;
        } else if (!context.p(n0VarZ) || context.p(n0VarD0)) {
            n0 a2 = context.r(n0VarZ);
            n0 b = context.r(n0VarD0);
            kotlin.jvm.internal.i.f(context, "context");
            kotlin.jvm.internal.i.f(a2, "a");
            kotlin.jvm.internal.i.f(b, "b");
            boolValueOf = Boolean.valueOf(d.b(context, a2, b));
        } else {
            boolValueOf = Boolean.FALSE;
        }
        if (boolValueOf != null) {
            return boolValueOf.booleanValue();
        }
        rw1.e eVarZ = context.z(dVarC);
        n0 n0VarD1 = context.d0(dVarC2);
        if (!context.p(n0VarD1) && !context.K(eVarZ) && !context.C(eVarZ) && ((!(eVarZ instanceof rw1.a) || !context.p0((rw1.a) eVarZ)) && !c.a(typeCheckerState, eVarZ, TypeCheckerState.a.b.a))) {
            if (context.K(n0VarD1) || c.a(typeCheckerState, n0VarD1, TypeCheckerState.a.d.a) || context.M(eVarZ)) {
                return false;
            }
            e1 end = context.n(n0VarD1);
            kotlin.jvm.internal.i.f(end, "end");
            if (!c.b(typeCheckerState, eVarZ, end)) {
                typeCheckerState.b();
                ArrayDeque<rw1.e> arrayDeque = typeCheckerState.g;
                kotlin.jvm.internal.i.c(arrayDeque);
                xw1.g gVar = typeCheckerState.h;
                kotlin.jvm.internal.i.c(gVar);
                arrayDeque.push(eVarZ);
                loop0: while (true) {
                    if (arrayDeque.isEmpty()) {
                        typeCheckerState.a();
                        return false;
                    }
                    rw1.e eVarPop = arrayDeque.pop();
                    kotlin.jvm.internal.i.c(eVarPop);
                    if (gVar.add(eVarPop)) {
                        TypeCheckerState.a aVar2 = context.p(eVarPop) ? TypeCheckerState.a.c.a : TypeCheckerState.a.b.a;
                        if (kotlin.jvm.internal.i.a(aVar2, TypeCheckerState.a.c.a)) {
                            aVar2 = null;
                        }
                        if (aVar2 == null) {
                            continue;
                        } else {
                            Iterator<rw1.d> it3 = context.Z(context.n(eVarPop)).iterator();
                            while (it3.hasNext()) {
                                rw1.e eVarA = aVar2.a(typeCheckerState, it3.next());
                                if (c.b(typeCheckerState, eVarA, end)) {
                                    typeCheckerState.a();
                                    break loop0;
                                }
                                arrayDeque.add(eVarA);
                            }
                        }
                    }
                }
            }
        }
        if (!context.k(eVarZ) && !context.k(n0VarD1)) {
            bool = null;
        } else if (a(context, eVarZ) && a(context, n0VarD1)) {
            bool = Boolean.TRUE;
        } else if (context.k(eVarZ)) {
            if (b(context, typeCheckerState, eVarZ, n0VarD1, false)) {
                bool = Boolean.TRUE;
            } else {
                bool = null;
            }
        } else if (context.k(n0VarD1)) {
            e1 e1VarN3 = context.n(eVarZ);
            if (e1VarN3 instanceof rw1.c) {
                Collection<rw1.d> collectionZ3 = context.Z(e1VarN3);
                if (!(collectionZ3 instanceof Collection) || !collectionZ3.isEmpty()) {
                    Iterator<T> it4 = collectionZ3.iterator();
                    while (true) {
                        if (it4.hasNext()) {
                            n0 n0VarL = context.L((rw1.d) it4.next());
                            if (n0VarL == null || !context.k(n0VarL)) {
                            }
                        } else if (!b(context, typeCheckerState, n0VarD1, eVarZ, true)) {
                            bool = null;
                        }
                    }
                } else if (!b(context, typeCheckerState, n0VarD1, eVarZ, true)) {
                    bool = null;
                }
            } else if (!b(context, typeCheckerState, n0VarD1, eVarZ, true)) {
                bool = null;
            }
            bool = Boolean.TRUE;
        } else {
            bool = null;
        }
        if (bool != null) {
            return bool.booleanValue();
        }
        e1 superConstructor = context.n(n0VarD1);
        if ((!context.A(context.n(eVarZ), superConstructor) || context.N(superConstructor) != 0) && !context.l0(context.n(n0VarD1))) {
            kotlin.jvm.internal.i.f(superConstructor, "superConstructor");
            if (context.M(eVarZ)) {
                listC = d(typeCheckerState, eVarZ, superConstructor);
            } else if (context.G(superConstructor) || context.f0(superConstructor)) {
                xw1.f<rw1.e> fVar4 = new xw1.f();
                typeCheckerState.b();
                ArrayDeque<rw1.e> arrayDeque2 = typeCheckerState.g;
                kotlin.jvm.internal.i.c(arrayDeque2);
                xw1.g gVar2 = typeCheckerState.h;
                kotlin.jvm.internal.i.c(gVar2);
                arrayDeque2.push(eVarZ);
                while (!arrayDeque2.isEmpty()) {
                    rw1.e eVarPop2 = arrayDeque2.pop();
                    kotlin.jvm.internal.i.c(eVarPop2);
                    if (gVar2.add(eVarPop2)) {
                        if (context.M(eVarPop2)) {
                            fVar4.add(eVarPop2);
                            aVar = TypeCheckerState.a.c.a;
                        } else {
                            aVar = TypeCheckerState.a.b.a;
                        }
                        if (kotlin.jvm.internal.i.a(aVar, TypeCheckerState.a.c.a)) {
                            aVar = null;
                        }
                        if (aVar != null) {
                            Iterator<rw1.d> it5 = context.Z(context.n(eVarPop2)).iterator();
                            while (it5.hasNext()) {
                                arrayDeque2.add(aVar.a(typeCheckerState, it5.next()));
                            }
                        }
                    }
                }
                typeCheckerState.a();
                ArrayList arrayList = new ArrayList();
                for (rw1.e eVar : fVar4) {
                    kotlin.jvm.internal.i.c(eVar);
                    kotlin.collections.v.q(arrayList, d(typeCheckerState, eVar, superConstructor));
                }
                listC = arrayList;
            } else {
                listC = c(typeCheckerState, eVarZ, superConstructor);
            }
            listC.size();
            List<rw1.e> list = listC;
            ArrayList<rw1.e> arrayList2 = new ArrayList(kotlin.collections.s.m(list));
            for (rw1.e eVar2 : list) {
                n0 n0VarL2 = context.L(typeCheckerState.c(eVar2));
                if (n0VarL2 != null) {
                    eVar2 = n0VarL2;
                }
                arrayList2.add(eVar2);
            }
            int size = arrayList2.size();
            if (size == 0) {
                e1 e1VarN4 = context.n(eVarZ);
                if (context.G(e1VarN4)) {
                    return context.V(e1VarN4);
                }
                if (!context.V(context.n(eVarZ))) {
                    typeCheckerState.b();
                    ArrayDeque<rw1.e> arrayDeque3 = typeCheckerState.g;
                    kotlin.jvm.internal.i.c(arrayDeque3);
                    xw1.g gVar3 = typeCheckerState.h;
                    kotlin.jvm.internal.i.c(gVar3);
                    arrayDeque3.push(eVarZ);
                    while (!arrayDeque3.isEmpty()) {
                        rw1.e eVarPop3 = arrayDeque3.pop();
                        kotlin.jvm.internal.i.c(eVarPop3);
                        if (gVar3.add(eVarPop3)) {
                            TypeCheckerState.a aVar3 = context.M(eVarPop3) ? TypeCheckerState.a.c.a : TypeCheckerState.a.b.a;
                            if (kotlin.jvm.internal.i.a(aVar3, TypeCheckerState.a.c.a)) {
                                aVar3 = null;
                            }
                            if (aVar3 == null) {
                                continue;
                            } else {
                                Iterator<rw1.d> it6 = context.Z(context.n(eVarPop3)).iterator();
                                while (it6.hasNext()) {
                                    rw1.e eVarA2 = aVar3.a(typeCheckerState, it6.next());
                                    if (context.V(context.n(eVarA2))) {
                                        typeCheckerState.a();
                                    } else {
                                        arrayDeque3.add(eVarA2);
                                    }
                                }
                            }
                        }
                    }
                    typeCheckerState.a();
                    return false;
                }
            } else {
                if (size == 1) {
                    return h(typeCheckerState, context.H((rw1.e) kotlin.collections.y.F(arrayList2)), n0VarD1);
                }
                ArgumentList argumentList = new ArgumentList(context.N(superConstructor));
                int iN = context.N(superConstructor);
                boolean z3 = false;
                for (int i2 = 0; i2 < iN; i2++) {
                    z3 = z3 || context.i0(context.I(superConstructor, i2)) != TypeVariance.OUT;
                    if (!z3) {
                        ArrayList arrayList3 = new ArrayList(kotlin.collections.s.m(arrayList2));
                        for (rw1.e eVar3 : arrayList2) {
                            rw1.h hVarF = context.f(eVar3, i2);
                            if (hVarF != null) {
                                if (context.h0(hVarF) != TypeVariance.INV) {
                                    hVarF = null;
                                }
                                if (hVarF != null && (s1VarH = context.h(hVarF)) != null) {
                                    arrayList3.add(s1VarH);
                                }
                            }
                            throw new IllegalStateException(("Incorrect type: " + eVar3 + ", subType: " + eVarZ + ", superType: " + n0VarD1).toString());
                        }
                        argumentList.add(context.j0(context.x(arrayList3)));
                    }
                }
                if (z3 || !h(typeCheckerState, argumentList, n0VarD1)) {
                    boolean zH = false;
                    for (rw1.e eVar4 : arrayList2) {
                        if (!zH) {
                            zH = h(typeCheckerState, context.H(eVar4), n0VarD1);
                        }
                    }
                    kotlin.l lVar = kotlin.l.a;
                    return zH;
                }
            }
        }
        return true;
    }

    public static boolean j(kotlin.reflect.jvm.internal.impl.types.checker.b bVar, rw1.d dVar, rw1.d dVar2, rw1.i iVar) {
        kotlin.reflect.jvm.internal.impl.descriptors.z0 z0VarP;
        rw1.g gVarL = bVar.L(dVar);
        if (!(gVarL instanceof rw1.a)) {
            return false;
        }
        rw1.a aVar = (rw1.a) gVarL;
        if (bVar.l(aVar) || !bVar.T(bVar.d(bVar.R(aVar))) || bVar.b0(aVar) != CaptureStatus.FOR_SUBTYPING) {
            return false;
        }
        e1 e1VarI = bVar.i(dVar2);
        rw1.n nVar = e1VarI instanceof rw1.n ? (rw1.n) e1VarI : null;
        return (nVar == null || (z0VarP = bVar.P(nVar)) == null || !bVar.j(z0VarP, iVar)) ? false : true;
    }
}
