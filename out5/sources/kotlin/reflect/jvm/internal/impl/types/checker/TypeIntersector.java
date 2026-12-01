package kotlin.reflect.jvm.internal.impl.types.checker;

import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import kotlin.collections.y;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.resolve.constants.IntegerLiteralTypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.TypeCheckerState;
import kotlin.reflect.jvm.internal.impl.types.a0;
import kotlin.reflect.jvm.internal.impl.types.a1;
import kotlin.reflect.jvm.internal.impl.types.c1;
import kotlin.reflect.jvm.internal.impl.types.d0;
import kotlin.reflect.jvm.internal.impl.types.e0;
import kotlin.reflect.jvm.internal.impl.types.n0;
import kotlin.reflect.jvm.internal.impl.types.r0;
import kotlin.reflect.jvm.internal.impl.types.s1;
import kotlin.reflect.jvm.internal.impl.types.x0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nIntersectionType.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IntersectionType.kt\norg/jetbrains/kotlin/types/checker/TypeIntersector\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,183:1\n1563#2:184\n1634#2,2:185\n1636#2:188\n1803#2,3:189\n1634#2,3:192\n1563#2:195\n1634#2,3:196\n2783#2,7:199\n1761#2,3:206\n1#3:187\n*S KotlinDebug\n*F\n+ 1 IntersectionType.kt\norg/jetbrains/kotlin/types/checker/TypeIntersector\n*L\n80#1:184\n80#1:185,2\n80#1:188\n87#1:189,3\n98#1:192,3\n104#1:195\n104#1:196,3\n104#1:199,7\n137#1:206,3\n*E\n"})
public final class TypeIntersector {

    @NotNull
    public static final TypeIntersector a = new TypeIntersector();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ResultNullability {
        private static final /* synthetic */ kotlin.enums.a $ENTRIES;
        private static final /* synthetic */ ResultNullability[] $VALUES;
        public static final ResultNullability START = new START("START", 0);
        public static final ResultNullability ACCEPT_NULL = new ACCEPT_NULL("ACCEPT_NULL", 1);
        public static final ResultNullability UNKNOWN = new UNKNOWN("UNKNOWN", 2);
        public static final ResultNullability NOT_NULL = new NOT_NULL("NOT_NULL", 3);

        public static final class ACCEPT_NULL extends ResultNullability {
            public ACCEPT_NULL(String str, int i) {
                super(str, i, null);
            }

            @Override // kotlin.reflect.jvm.internal.impl.types.checker.TypeIntersector.ResultNullability
            @NotNull
            public ResultNullability combine(@NotNull s1 nextType) {
                kotlin.jvm.internal.i.f(nextType, "nextType");
                return getResultNullability(nextType);
            }
        }

        public static final class NOT_NULL extends ResultNullability {
            public NOT_NULL(String str, int i) {
                super(str, i, null);
            }

            @Override // kotlin.reflect.jvm.internal.impl.types.checker.TypeIntersector.ResultNullability
            @NotNull
            public NOT_NULL combine(@NotNull s1 nextType) {
                kotlin.jvm.internal.i.f(nextType, "nextType");
                return this;
            }
        }

        public static final class START extends ResultNullability {
            public START(String str, int i) {
                super(str, i, null);
            }

            @Override // kotlin.reflect.jvm.internal.impl.types.checker.TypeIntersector.ResultNullability
            @NotNull
            public ResultNullability combine(@NotNull s1 nextType) {
                kotlin.jvm.internal.i.f(nextType, "nextType");
                return getResultNullability(nextType);
            }
        }

        public static final class UNKNOWN extends ResultNullability {
            public UNKNOWN(String str, int i) {
                super(str, i, null);
            }

            @Override // kotlin.reflect.jvm.internal.impl.types.checker.TypeIntersector.ResultNullability
            @NotNull
            public ResultNullability combine(@NotNull s1 nextType) {
                kotlin.jvm.internal.i.f(nextType, "nextType");
                ResultNullability resultNullability = getResultNullability(nextType);
                return resultNullability == ResultNullability.ACCEPT_NULL ? this : resultNullability;
            }
        }

        private static final /* synthetic */ ResultNullability[] $values() {
            return new ResultNullability[]{START, ACCEPT_NULL, UNKNOWN, NOT_NULL};
        }

        static {
            ResultNullability[] resultNullabilityArr$values = $values();
            $VALUES = resultNullabilityArr$values;
            $ENTRIES = kotlin.enums.b.a(resultNullabilityArr$values);
        }

        public /* synthetic */ ResultNullability(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, i);
        }

        public static ResultNullability valueOf(String str) {
            return (ResultNullability) Enum.valueOf(ResultNullability.class, str);
        }

        public static ResultNullability[] values() {
            return (ResultNullability[]) $VALUES.clone();
        }

        @NotNull
        public abstract ResultNullability combine(@NotNull s1 s1Var);

        @NotNull
        public final ResultNullability getResultNullability(@NotNull s1 s1Var) {
            kotlin.jvm.internal.i.f(s1Var, "<this>");
            if (s1Var.G0()) {
                return ACCEPT_NULL;
            }
            if ((s1Var instanceof kotlin.reflect.jvm.internal.impl.types.p) && (((kotlin.reflect.jvm.internal.impl.types.p) s1Var).b instanceof x0)) {
                return NOT_NULL;
            }
            if (s1Var instanceof x0) {
                return UNKNOWN;
            }
            return kotlin.reflect.jvm.internal.impl.types.c.a(p.a.r0(), a0.b(s1Var), TypeCheckerState.a.b.a) ? NOT_NULL : UNKNOWN;
        }

        private ResultNullability(String str, int i) {
            super(str, i);
        }
    }

    public static ArrayList a(AbstractCollection abstractCollection, kv1.p pVar) {
        ArrayList<n0> arrayList = new ArrayList(abstractCollection);
        Iterator it = arrayList.iterator();
        kotlin.jvm.internal.i.e(it, "iterator(...)");
        while (it.hasNext()) {
            n0 n0Var = (n0) it.next();
            if (!arrayList.isEmpty()) {
                for (n0 n0Var2 : arrayList) {
                    if (n0Var2 != n0Var) {
                        kotlin.jvm.internal.i.c(n0Var2);
                        kotlin.jvm.internal.i.c(n0Var);
                        if (((Boolean) pVar.invoke(n0Var2, n0Var)).booleanValue()) {
                            it.remove();
                            break;
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [kotlin.reflect.jvm.internal.impl.types.c1] */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v8, types: [java.lang.Object, kotlin.reflect.jvm.internal.impl.types.c1, uw1.a, uw1.e] */
    /* JADX WARN: Type inference failed for: r0v9 */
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
    @NotNull
    public final n0 b(@NotNull ArrayList arrayList) {
        n0 n0VarD;
        arrayList.size();
        ArrayList<n0> arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            n0 n0Var = (n0) it.next();
            if (n0Var.F0() instanceof d0) {
                Collection<e0> supertypes = n0Var.F0().getSupertypes();
                kotlin.jvm.internal.i.e(supertypes, "getSupertypes(...)");
                Collection<e0> collection = supertypes;
                ArrayList arrayList3 = new ArrayList(kotlin.collections.s.m(collection));
                for (e0 e0Var : collection) {
                    kotlin.jvm.internal.i.c(e0Var);
                    n0 n0VarC = a0.c(e0Var);
                    if (n0Var.G0()) {
                        n0VarC = n0VarC.J0(true);
                    }
                    arrayList3.add(n0VarC);
                }
                arrayList2.addAll(arrayList3);
            } else {
                arrayList2.add(n0Var);
            }
        }
        ResultNullability resultNullabilityCombine = ResultNullability.START;
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            resultNullabilityCombine = resultNullabilityCombine.combine((s1) it2.next());
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (n0 n0VarJ0 : arrayList2) {
            if (resultNullabilityCombine == ResultNullability.NOT_NULL) {
                if (n0VarJ0 instanceof h) {
                    h hVar = (h) n0VarJ0;
                    kotlin.jvm.internal.i.f(hVar, "<this>");
                    n0VarJ0 = new h(hVar.b, hVar.c, hVar.d, hVar.e, hVar.f, true);
                }
                kotlin.jvm.internal.i.f(n0VarJ0, "<this>");
                n0 n0VarA = kotlin.reflect.jvm.internal.impl.types.p.a.a(n0VarJ0, false);
                n0VarJ0 = (n0VarA == null && (n0VarA = r0.b(n0VarJ0)) == null) ? n0VarJ0.J0(false) : n0VarA;
            }
            linkedHashSet.add(n0VarJ0);
        }
        ArrayList arrayList4 = new ArrayList(kotlin.collections.s.m(arrayList));
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            arrayList4.add(((n0) it3.next()).E0());
        }
        Iterator it4 = arrayList4.iterator();
        if (!it4.hasNext()) {
            throw new UnsupportedOperationException("Empty collection can't be reduced.");
        }
        ?? next = it4.next();
        while (it4.hasNext()) {
            c1 other = (c1) it4.next();
            next = (c1) next;
            next.getClass();
            kotlin.jvm.internal.i.f(other, "other");
            if (!next.isEmpty() || !other.isEmpty()) {
                ArrayList arrayList5 = new ArrayList();
                Collection<Integer> collectionValues = c1.b.a.values();
                kotlin.jvm.internal.i.e(collectionValues, "<get-values>(...)");
                Iterator<Integer> it5 = collectionValues.iterator();
                while (it5.hasNext()) {
                    int iIntValue = it5.next().intValue();
                    a1 a1Var = (a1) next.a.get(iIntValue);
                    a1 a1Var2 = (a1) other.a.get(iIntValue);
                    xw1.a.a(arrayList5, a1Var == null ? a1Var2 != null ? a1Var2.c(a1Var) : null : a1Var.c(a1Var2));
                }
                next = c1.a.a(arrayList5);
            }
        }
        c1 c1Var = (c1) next;
        if (linkedHashSet.size() == 1) {
            n0VarD = (n0) y.Y(linkedHashSet);
        } else {
            ArrayList arrayListA = a(linkedHashSet, new TypeIntersector$intersectTypesWithoutIntersectionType$filteredEqualTypes$1(this));
            arrayListA.isEmpty();
            n0 n0VarA2 = IntegerLiteralTypeConstructor.Companion.a(arrayListA);
            if (n0VarA2 != null) {
                n0VarD = n0VarA2;
            } else {
                l.b.getClass();
                ArrayList arrayListA2 = a(arrayListA, new TypeIntersector$intersectTypesWithoutIntersectionType$filteredSuperAndEqualTypes$1(l.a.b));
                arrayListA2.isEmpty();
                n0VarD = arrayListA2.size() < 2 ? (n0) y.Y(arrayListA2) : new d0(linkedHashSet).d();
            }
        }
        return n0VarD.L0(c1Var);
    }
}
