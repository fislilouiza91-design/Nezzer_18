package dw1;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.NullabilityQualifier;
import kotlin.reflect.jvm.internal.impl.types.r1;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nAbstractSignatureParts.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AbstractSignatureParts.kt\norg/jetbrains/kotlin/load/java/typeEnhancement/AbstractSignatureParts\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,234:1\n1#2:235\n1#2:258\n1#2:281\n774#3:236\n865#3,2:237\n1740#3,3:239\n1761#3,3:242\n1761#3,3:245\n1617#3,9:248\n1869#3:257\n1870#3:259\n1626#3:260\n1740#3,3:261\n1563#3:264\n1634#3,3:265\n1761#3,3:268\n1617#3,9:271\n1869#3:280\n1870#3:282\n1626#3:283\n1869#3,2:284\n3550#3,7:286\n*S KotlinDebug\n*F\n+ 1 AbstractSignatureParts.kt\norg/jetbrains/kotlin/load/java/typeEnhancement/AbstractSignatureParts\n*L\n162#1:258\n188#1:281\n90#1:236\n90#1:237,2\n159#1:239,3\n161#1:242,3\n162#1:245,3\n162#1:248,9\n162#1:257\n162#1:259\n162#1:260\n165#1:261,3\n175#1:264\n175#1:265,3\n183#1:268,3\n188#1:271,9\n188#1:280\n188#1:282\n188#1:283\n201#1:284,2\n215#1:286,7\n*E\n"})
public abstract class d<TAnnotation> {

    public static final class a {

        @Nullable
        public final rw1.d a;

        @Nullable
        public final kotlin.reflect.jvm.internal.impl.load.java.w b;

        @Nullable
        public final rw1.j c;

        public a(@Nullable rw1.d dVar, @Nullable kotlin.reflect.jvm.internal.impl.load.java.w wVar, @Nullable rw1.j jVar) {
            this.a = dVar;
            this.b = wVar;
            this.c = jVar;
        }
    }

    public static void a(Object obj, ArrayList arrayList, c cVar) {
        arrayList.add(obj);
        Iterable iterable = (Iterable) cVar.invoke(obj);
        if (iterable != null) {
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                a(it.next(), arrayList, cVar);
            }
        }
    }

    public static NullabilityQualifier c(rw1.d dVar) {
        kotlin.reflect.jvm.internal.impl.types.n0 n0VarH;
        kotlin.reflect.jvm.internal.impl.types.n0 n0VarH2;
        kotlin.jvm.internal.i.f(dVar, "<this>");
        kotlin.reflect.jvm.internal.impl.types.x xVarG = kotlin.reflect.jvm.internal.impl.types.checker.b.a.g(dVar);
        if (xVarG == null || (n0VarH = kotlin.reflect.jvm.internal.impl.types.checker.b.a.M(xVarG)) == null) {
            n0VarH = kotlin.reflect.jvm.internal.impl.types.checker.b.a.h(dVar);
            kotlin.jvm.internal.i.c(n0VarH);
        }
        if (kotlin.reflect.jvm.internal.impl.types.checker.b.a.E(n0VarH)) {
            return NullabilityQualifier.NULLABLE;
        }
        kotlin.reflect.jvm.internal.impl.types.x xVarG2 = kotlin.reflect.jvm.internal.impl.types.checker.b.a.g(dVar);
        if (xVarG2 == null || (n0VarH2 = kotlin.reflect.jvm.internal.impl.types.checker.b.a.W(xVarG2)) == null) {
            n0VarH2 = kotlin.reflect.jvm.internal.impl.types.checker.b.a.h(dVar);
            kotlin.jvm.internal.i.c(n0VarH2);
        }
        if (kotlin.reflect.jvm.internal.impl.types.checker.b.a.E(n0VarH2)) {
            return null;
        }
        return NullabilityQualifier.NOT_NULL;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x007d  */
    /* JADX WARN: Code duplicated, block: B:39:0x009d  */
    /* JADX WARN: Code duplicated, block: B:68:0x008e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:69:? A[LOOP:1: B:32:0x0077->B:69:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x00ae A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:0x0097 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.util.ArrayList] */
    public final j b(rw1.j jVar) {
        ?? arrayList;
        NullabilityQualifier nullabilityQualifier;
        kotlin.reflect.jvm.internal.impl.types.e0 e0VarA;
        kotlin.jvm.internal.i.f(jVar, "<this>");
        if (!(jVar instanceof kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.q0)) {
            return null;
        }
        if (!(jVar instanceof kotlin.reflect.jvm.internal.impl.descriptors.z0)) {
            StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb.append(jVar);
            sb.append(", ");
            throw new IllegalArgumentException(aa0.w0.a(kotlin.jvm.internal.l.a, jVar.getClass(), sb).toString());
        }
        List<kotlin.reflect.jvm.internal.impl.types.e0> upperBounds = ((kotlin.reflect.jvm.internal.impl.descriptors.z0) jVar).getUpperBounds();
        kotlin.jvm.internal.i.e(upperBounds, "getUpperBounds(...)");
        List<kotlin.reflect.jvm.internal.impl.types.e0> list = upperBounds;
        boolean z = list instanceof Collection;
        if (z && list.isEmpty()) {
            return null;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (!kotlin.reflect.jvm.internal.impl.types.checker.b.a.A((rw1.d) it.next())) {
                if (z && list.isEmpty()) {
                    if (!z) {
                    }
                    for (rw1.d dVar : list) {
                        kotlin.jvm.internal.i.f(dVar, "<this>");
                        if (r1.a((kotlin.reflect.jvm.internal.impl.types.e0) dVar) != null) {
                            arrayList = new ArrayList();
                            for (rw1.d dVar2 : list) {
                                kotlin.jvm.internal.i.f(dVar2, "<this>");
                                e0VarA = r1.a((kotlin.reflect.jvm.internal.impl.types.e0) dVar2);
                                if (e0VarA != null) {
                                    arrayList.add(e0VarA);
                                }
                            }
                        }
                    }
                    return null;
                }
                Iterator it2 = list.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        if (!z && list.isEmpty()) {
                            return null;
                        }
                        while (r2.hasNext()) {
                            kotlin.jvm.internal.i.f(dVar, "<this>");
                            if (r1.a((kotlin.reflect.jvm.internal.impl.types.e0) dVar) != null) {
                                arrayList = new ArrayList();
                                while (r1.hasNext()) {
                                    kotlin.jvm.internal.i.f(dVar2, "<this>");
                                    e0VarA = r1.a((kotlin.reflect.jvm.internal.impl.types.e0) dVar2);
                                    if (e0VarA != null) {
                                        arrayList.add(e0VarA);
                                    }
                                }
                            }
                        }
                        return null;
                    }
                    if (c((rw1.d) it2.next()) != null) {
                        arrayList = upperBounds;
                    }
                }
                Iterable iterable = (Iterable) arrayList;
                if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                    Iterator it3 = iterable.iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            nullabilityQualifier = NullabilityQualifier.NULLABLE;
                            break;
                        }
                        if (!kotlin.reflect.jvm.internal.impl.types.checker.b.a.G((rw1.d) it3.next())) {
                            nullabilityQualifier = NullabilityQualifier.NOT_NULL;
                            break;
                        }
                    }
                } else {
                    nullabilityQualifier = NullabilityQualifier.NULLABLE;
                    break;
                }
                return new j(nullabilityQualifier, arrayList != upperBounds);
            }
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, kotlin.e] */
    public final ArrayList d(rw1.d dVar) {
        l1 l1Var = (l1) this;
        kotlin.reflect.jvm.internal.impl.load.java.w wVar = (kotlin.reflect.jvm.internal.impl.load.java.w) l1Var.c.c.getValue();
        kotlin.reflect.jvm.internal.impl.load.java.b bVarE = l1Var.e();
        kotlin.jvm.internal.i.f(dVar, "<this>");
        a aVar = new a(dVar, bVarE.b(wVar, ((kotlin.reflect.jvm.internal.impl.types.e0) dVar).getAnnotations()), null);
        c cVar = new c(this);
        ArrayList arrayList = new ArrayList(1);
        a(aVar, arrayList, cVar);
        return arrayList;
    }
}
