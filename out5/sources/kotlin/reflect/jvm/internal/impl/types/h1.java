package kotlin.reflect.jvm.internal.impl.types;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.builders.SetBuilder;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nTypeParameterUpperBoundEraser.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TypeParameterUpperBoundEraser.kt\norg/jetbrains/kotlin/types/TypeParameterUpperBoundEraser\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,158:1\n1193#2,2:159\n1267#2,4:161\n1563#2:166\n1634#2,3:167\n1#3:165\n*S KotlinDebug\n*F\n+ 1 TypeParameterUpperBoundEraser.kt\norg/jetbrains/kotlin/types/TypeParameterUpperBoundEraser\n*L\n77#1:159,2\n77#1:161,4\n100#1:166\n100#1:167,3\n*E\n"})
public final class h1 {

    @NotNull
    public final aw1.f a;

    @NotNull
    public final kotlin.e b;

    @NotNull
    public final LockBasedStorageManager.k c;

    public static final class a {

        @NotNull
        public final kotlin.reflect.jvm.internal.impl.descriptors.z0 a;

        @NotNull
        public final aw1.a b;

        public a(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.z0 typeParameter, @NotNull aw1.a typeAttr) {
            kotlin.jvm.internal.i.f(typeParameter, "typeParameter");
            kotlin.jvm.internal.i.f(typeAttr, "typeAttr");
            this.a = typeParameter;
            this.b = typeAttr;
        }

        public final boolean equals(@Nullable Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return kotlin.jvm.internal.i.a(aVar.a, this.a) && kotlin.jvm.internal.i.a(aVar.b, this.b);
        }

        public final int hashCode() {
            int iHashCode = this.a.hashCode();
            return this.b.hashCode() + (iHashCode * 31) + iHashCode;
        }

        @NotNull
        public final String toString() {
            return "DataToEraseUpperBound(typeParameter=" + this.a + ", typeAttr=" + this.b + ')';
        }
    }

    public h1(aw1.f fVar) {
        this.a = fVar;
        LockBasedStorageManager lockBasedStorageManager = new LockBasedStorageManager("Type parameter upper bound erasure results");
        this.b = kotlin.f.b(new kotlin.reflect.jvm.internal.q(this, 1));
        this.c = lockBasedStorageManager.e(new iw1.m(this, 2));
    }

    public final s1 a(aw1.a aVar) {
        s1 s1VarL;
        n0 n0Var = aVar.f;
        return (n0Var == null || (s1VarL = sw1.c.l(n0Var)) == null) ? (qw1.g) this.b.getValue() : s1VarL;
    }

    @NotNull
    public final e0 b(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.z0 typeParameter, @NotNull aw1.a typeAttr) {
        kotlin.jvm.internal.i.f(typeParameter, "typeParameter");
        kotlin.jvm.internal.i.f(typeAttr, "typeAttr");
        return (e0) this.c.invoke(new a(typeParameter, typeAttr));
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:47:0x0127  */
    /* JADX WARN: Code duplicated, block: B:71:0x01b0  */
    public final Set<e0> c(TypeSubstitutor typeSubstitutor, List<? extends e0> list, aw1.a aVar) {
        s1 s1VarD;
        SetBuilder setBuilder = new SetBuilder();
        Iterator<? extends e0> it = list.iterator();
        if (it.hasNext()) {
            e0 next = it.next();
            kotlin.reflect.jvm.internal.impl.descriptors.f fVarB = next.F0().b();
            if (fVarB instanceof kotlin.reflect.jvm.internal.impl.descriptors.d) {
                Set<kotlin.reflect.jvm.internal.impl.descriptors.z0> setB = aVar.b();
                s1 s1VarI0 = next.I0();
                if (s1VarI0 instanceof x) {
                    x xVar = (x) s1VarI0;
                    n0 n0VarD = xVar.b;
                    if (!n0VarD.F0().getParameters().isEmpty() && n0VarD.F0().b() != null) {
                        List<kotlin.reflect.jvm.internal.impl.descriptors.z0> parameters = n0VarD.F0().getParameters();
                        kotlin.jvm.internal.i.e(parameters, "getParameters(...)");
                        List<kotlin.reflect.jvm.internal.impl.descriptors.z0> list2 = parameters;
                        ArrayList arrayList = new ArrayList(kotlin.collections.s.m(list2));
                        for (kotlin.reflect.jvm.internal.impl.descriptors.z0 z0Var : list2) {
                            i1 u0Var = (i1) kotlin.collections.y.J(z0Var.getIndex(), next.D0());
                            boolean z = setB != null && setB.contains(z0Var);
                            if (u0Var == null || z) {
                                u0Var = new u0(z0Var);
                            } else {
                                l1 l1VarG = typeSubstitutor.g();
                                e0 type = u0Var.getType();
                                kotlin.jvm.internal.i.e(type, "getType(...)");
                                if (l1VarG.d(type) == null) {
                                    u0Var = new u0(z0Var);
                                }
                            }
                            arrayList.add(u0Var);
                        }
                        n0VarD = n1.d(n0VarD, arrayList, null, 2);
                    }
                    n0 n0VarD2 = xVar.c;
                    if (!n0VarD2.F0().getParameters().isEmpty() && n0VarD2.F0().b() != null) {
                        List<kotlin.reflect.jvm.internal.impl.descriptors.z0> parameters2 = n0VarD2.F0().getParameters();
                        kotlin.jvm.internal.i.e(parameters2, "getParameters(...)");
                        List<kotlin.reflect.jvm.internal.impl.descriptors.z0> list3 = parameters2;
                        ArrayList arrayList2 = new ArrayList(kotlin.collections.s.m(list3));
                        for (kotlin.reflect.jvm.internal.impl.descriptors.z0 z0Var2 : list3) {
                            i1 u0Var2 = (i1) kotlin.collections.y.J(z0Var2.getIndex(), next.D0());
                            boolean z2 = setB != null && setB.contains(z0Var2);
                            if (u0Var2 == null || z2) {
                                u0Var2 = new u0(z0Var2);
                            } else {
                                l1 l1VarG2 = typeSubstitutor.g();
                                e0 type2 = u0Var2.getType();
                                kotlin.jvm.internal.i.e(type2, "getType(...)");
                                if (l1VarG2.d(type2) == null) {
                                    u0Var2 = new u0(z0Var2);
                                }
                            }
                            arrayList2.add(u0Var2);
                        }
                        n0VarD2 = n1.d(n0VarD2, arrayList2, null, 2);
                    }
                    s1VarD = h0.a(n0VarD, n0VarD2);
                } else {
                    if (!(s1VarI0 instanceof n0)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    n0 n0Var = (n0) s1VarI0;
                    if (n0Var.F0().getParameters().isEmpty() || n0Var.F0().b() == null) {
                        s1VarD = n0Var;
                    } else {
                        List<kotlin.reflect.jvm.internal.impl.descriptors.z0> parameters3 = n0Var.F0().getParameters();
                        kotlin.jvm.internal.i.e(parameters3, "getParameters(...)");
                        List<kotlin.reflect.jvm.internal.impl.descriptors.z0> list4 = parameters3;
                        ArrayList arrayList3 = new ArrayList(kotlin.collections.s.m(list4));
                        for (kotlin.reflect.jvm.internal.impl.descriptors.z0 z0Var3 : list4) {
                            i1 u0Var3 = (i1) kotlin.collections.y.J(z0Var3.getIndex(), next.D0());
                            boolean z3 = setB != null && setB.contains(z0Var3);
                            if (u0Var3 == null || z3) {
                                u0Var3 = new u0(z0Var3);
                            } else {
                                l1 l1VarG3 = typeSubstitutor.g();
                                e0 type3 = u0Var3.getType();
                                kotlin.jvm.internal.i.e(type3, "getType(...)");
                                if (l1VarG3.d(type3) == null) {
                                    u0Var3 = new u0(z0Var3);
                                }
                            }
                            arrayList3.add(u0Var3);
                        }
                        s1VarD = n1.d(n0Var, arrayList3, null, 2);
                    }
                }
                setBuilder.add(typeSubstitutor.h(r1.b(s1VarD, s1VarI0), Variance.OUT_VARIANCE));
            } else if (fVarB instanceof kotlin.reflect.jvm.internal.impl.descriptors.z0) {
                Set<kotlin.reflect.jvm.internal.impl.descriptors.z0> setB2 = aVar.b();
                if (setB2 == null || !setB2.contains(fVarB)) {
                    List<e0> upperBounds = ((kotlin.reflect.jvm.internal.impl.descriptors.z0) fVarB).getUpperBounds();
                    kotlin.jvm.internal.i.e(upperBounds, "getUpperBounds(...)");
                    setBuilder.addAll(c(typeSubstitutor, upperBounds, aVar));
                } else {
                    setBuilder.add(a(aVar));
                }
            }
        }
        return setBuilder.build();
    }
}
