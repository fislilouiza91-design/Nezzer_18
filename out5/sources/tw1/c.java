package tw1;

import com.twitter.sdk.android.core.TwitterAuthConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.s;
import kotlin.collections.y;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlin.reflect.jvm.internal.impl.descriptors.z0;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.a0;
import kotlin.reflect.jvm.internal.impl.types.checker.m;
import kotlin.reflect.jvm.internal.impl.types.e0;
import kotlin.reflect.jvm.internal.impl.types.e1;
import kotlin.reflect.jvm.internal.impl.types.h0;
import kotlin.reflect.jvm.internal.impl.types.i1;
import kotlin.reflect.jvm.internal.impl.types.k1;
import kotlin.reflect.jvm.internal.impl.types.n0;
import kotlin.reflect.jvm.internal.impl.types.n1;
import kotlin.reflect.jvm.internal.impl.types.p1;
import kotlin.reflect.jvm.internal.impl.types.r1;
import org.jetbrains.annotations.NotNull;
import qv1.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nCapturedTypeApproximation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CapturedTypeApproximation.kt\norg/jetbrains/kotlin/types/typesApproximation/CapturedTypeApproximationKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,178:1\n1761#2,3:179\n1563#2:183\n1634#2,3:184\n1#3:182\n*S KotlinDebug\n*F\n+ 1 CapturedTypeApproximation.kt\norg/jetbrains/kotlin/types/typesApproximation/CapturedTypeApproximationKt\n*L\n158#1:179,3\n167#1:183\n167#1:184,3\n*E\n"})
public final class c {

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Variance.values().length];
            try {
                iArr[Variance.INVARIANT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Variance.IN_VARIANCE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Variance.OUT_VARIANCE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    @NotNull
    public static final tw1.a<e0> a(@NotNull e0 type) {
        e eVar;
        Variance varianceB;
        e eVar2;
        i.f(type, "type");
        if (a0.a(type)) {
            tw1.a<e0> aVarA = a(a0.b(type));
            tw1.a<e0> aVarA2 = a(a0.c(type));
            return new tw1.a<>(r1.b(h0.a(a0.b(aVarA.a), a0.c(aVarA2.a)), type), r1.b(h0.a(a0.b(aVarA.b), a0.c(aVarA2.b)), type));
        }
        e1 e1VarF0 = type.F0();
        if (type.F0() instanceof jw1.b) {
            i.d(e1VarF0, "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.calls.inference.CapturedTypeConstructor");
            i1 projection = ((jw1.b) e1VarF0).getProjection();
            e0 type2 = projection.getType();
            i.e(type2, "getType(...)");
            e0 e0VarH = p1.h(type2, type.G0());
            int i = a.a[projection.b().ordinal()];
            if (i == 2) {
                return new tw1.a<>(e0VarH, sw1.c.e(type).o());
            }
            if (i == 3) {
                return new tw1.a<>(p1.h(sw1.c.e(type).n(), type.G0()), e0VarH);
            }
            throw new AssertionError("Only nontrivial projections should have been captured, not: " + projection);
        }
        if (type.D0().isEmpty() || type.D0().size() != e1VarF0.getParameters().size()) {
            return new tw1.a<>(type, type);
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        List<i1> listD0 = type.D0();
        List<z0> parameters = e1VarF0.getParameters();
        i.e(parameters, "getParameters(...)");
        Iterator it = y.o0(listD0, parameters).iterator();
        while (true) {
            boolean z = true;
            if (!it.hasNext()) {
                if (!arrayList.isEmpty()) {
                    Iterator it2 = arrayList.iterator();
                    do {
                        if (!it2.hasNext()) {
                            z = false;
                            break;
                        }
                        eVar = (e) it2.next();
                        eVar.getClass();
                    } while (kotlin.reflect.jvm.internal.impl.types.checker.d.a.d(eVar.b, eVar.c));
                } else {
                    z = false;
                    break;
                }
                return new tw1.a<>(z ? sw1.c.e(type).n() : b(type, arrayList), b(type, arrayList2));
            }
            Pair pair = (Pair) it.next();
            i1 i1Var = (i1) pair.component1();
            z0 z0Var = (z0) pair.component2();
            i.c(z0Var);
            Variance varianceI = z0Var.i();
            if (varianceI == null) {
                TypeSubstitutor.a(35);
                throw null;
            }
            if (i1Var == null) {
                TypeSubstitutor.a(36);
                throw null;
            }
            TypeSubstitutor typeSubstitutor = TypeSubstitutor.b;
            if (i1Var.a()) {
                varianceB = Variance.OUT_VARIANCE;
                if (varianceB == null) {
                    TypeSubstitutor.a(37);
                    throw null;
                }
            } else {
                varianceB = TypeSubstitutor.b(varianceI, i1Var.b());
            }
            int i2 = a.a[varianceB.ordinal()];
            if (i2 == 1) {
                e0 type3 = i1Var.getType();
                i.e(type3, "getType(...)");
                e0 type4 = i1Var.getType();
                i.e(type4, "getType(...)");
                eVar2 = new e(z0Var, type3, type4);
            } else if (i2 == 2) {
                e0 type5 = i1Var.getType();
                i.e(type5, "getType(...)");
                n0 n0VarO = DescriptorUtilsKt.e(z0Var).o();
                i.e(n0VarO, "getNullableAnyType(...)");
                eVar2 = new e(z0Var, type5, n0VarO);
            } else {
                if (i2 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                n0 n0VarN = DescriptorUtilsKt.e(z0Var).n();
                e0 type6 = i1Var.getType();
                i.e(type6, "getType(...)");
                eVar2 = new e(z0Var, n0VarN, type6);
            }
            if (i1Var.a()) {
                arrayList.add(eVar2);
                arrayList2.add(eVar2);
            } else {
                tw1.a<e0> aVarA3 = a(eVar2.b);
                e0 e0Var = aVarA3.a;
                e0 e0Var2 = aVarA3.b;
                tw1.a<e0> aVarA4 = a(eVar2.c);
                e0 e0Var3 = aVarA4.a;
                e0 e0Var4 = aVarA4.b;
                z0 z0Var2 = eVar2.a;
                e eVar3 = new e(z0Var2, e0Var2, e0Var3);
                e eVar4 = new e(z0Var2, e0Var, e0Var4);
                arrayList.add(eVar3);
                arrayList2.add(eVar4);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x008f  */
    public static final e0 b(e0 e0Var, ArrayList arrayList) {
        k1 k1Var;
        e0Var.D0().size();
        arrayList.size();
        ArrayList arrayList2 = new ArrayList(s.m(arrayList));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            e eVar = (e) it.next();
            eVar.getClass();
            m mVar = kotlin.reflect.jvm.internal.impl.types.checker.d.a;
            e0 e0Var2 = eVar.b;
            e0 e0Var3 = eVar.c;
            mVar.d(e0Var2, e0Var3);
            if (i.a(e0Var2, e0Var3)) {
                k1Var = new k1(e0Var2);
            } else {
                z0 z0Var = eVar.a;
                Variance varianceI = z0Var.i();
                Variance variance = Variance.IN_VARIANCE;
                if (varianceI == variance) {
                    k1Var = new k1(e0Var2);
                } else if (l.E(e0Var2) && z0Var.i() != variance) {
                    Variance variance2 = Variance.OUT_VARIANCE;
                    if (variance2 == z0Var.i()) {
                        variance2 = Variance.INVARIANT;
                    }
                    k1Var = new k1(e0Var3, variance2);
                } else {
                    if (e0Var3 == null) {
                        l.a(TwitterAuthConfig.DEFAULT_AUTH_REQUEST_CODE);
                        throw null;
                    }
                    if (l.x(e0Var3) && e0Var3.G0()) {
                        if (variance == z0Var.i()) {
                            variance = Variance.INVARIANT;
                        }
                        k1Var = new k1(e0Var2, variance);
                    } else {
                        Variance variance3 = Variance.OUT_VARIANCE;
                        if (variance3 == z0Var.i()) {
                            variance3 = Variance.INVARIANT;
                        }
                        k1Var = new k1(e0Var3, variance3);
                    }
                }
            }
            arrayList2.add(k1Var);
        }
        return n1.c(e0Var, arrayList2, null, 6);
    }
}
