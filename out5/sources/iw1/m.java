package iw1;

import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.h0;
import kotlin.collections.o0;
import kotlin.collections.y;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.z0;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.v;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import kotlin.reflect.jvm.internal.impl.types.e0;
import kotlin.reflect.jvm.internal.impl.types.f1;
import kotlin.reflect.jvm.internal.impl.types.g1;
import kotlin.reflect.jvm.internal.impl.types.h1;
import kotlin.reflect.jvm.internal.impl.types.i1;
import kotlin.reflect.jvm.internal.impl.types.n0;
import kotlin.reflect.jvm.internal.impl.types.p1;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class m implements kv1.l {
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ m(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:48:0x0110  */
    @Override // kv1.l
    public final Object invoke(Object obj) {
        boolean z;
        i1 i1VarA;
        Object obj2 = this.b;
        switch (this.a) {
            case 0:
                CallableMemberDescriptor callableMemberDescriptor = (CallableMemberDescriptor) obj;
                if (!kotlin.reflect.jvm.internal.impl.descriptors.p.e(callableMemberDescriptor.getVisibility())) {
                    kotlin.reflect.jvm.internal.impl.descriptors.d dVar = (kotlin.reflect.jvm.internal.impl.descriptors.d) obj2;
                    if (dVar == null) {
                        kotlin.reflect.jvm.internal.impl.descriptors.p.a(3);
                        throw null;
                    }
                    z = kotlin.reflect.jvm.internal.impl.descriptors.p.c(kotlin.reflect.jvm.internal.impl.descriptors.p.m, callableMemberDescriptor, dVar) == null;
                }
                return Boolean.valueOf(z);
            case 1:
                kotlin.reflect.jvm.internal.impl.name.f it = (kotlin.reflect.jvm.internal.impl.name.f) obj;
                kotlin.jvm.internal.i.f(it, "it");
                return ((v) obj2).O(it);
            default:
                h1.a aVar = (h1.a) obj;
                z0 typeParameter = aVar.a;
                h1 h1Var = (h1) obj2;
                h1Var.getClass();
                aw1.a aVar2 = aVar.b;
                Set<z0> setB = aVar2.b();
                if (setB != null && setB.contains(typeParameter.z0())) {
                    return h1Var.a(aVar2);
                }
                n0 n0VarN = typeParameter.n();
                kotlin.jvm.internal.i.e(n0VarN, "getDefaultType(...)");
                LinkedHashSet<z0> linkedHashSet = new LinkedHashSet();
                sw1.c.d(n0VarN, n0VarN, linkedHashSet, setB);
                int iA = h0.a(kotlin.collections.s.m(linkedHashSet));
                if (iA < 16) {
                    iA = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
                for (z0 z0Var : linkedHashSet) {
                    if (setB == null || !setB.contains(z0Var)) {
                        aVar2.getClass();
                        kotlin.jvm.internal.i.f(typeParameter, "typeParameter");
                        Set<z0> set = aVar2.e;
                        i1VarA = h1Var.a.a(z0Var, aVar2, h1Var, h1Var.b(z0Var, aw1.a.a(aVar2, null, false, set != null ? o0.d(set, typeParameter) : o0.e(typeParameter), null, 47)));
                    } else {
                        i1VarA = p1.k(z0Var, aVar2);
                    }
                    Pair pair = new Pair(z0Var.g(), i1VarA);
                    linkedHashMap.put(pair.getFirst(), pair.getSecond());
                }
                g1.a aVar3 = g1.b;
                TypeSubstitutor typeSubstitutorE = TypeSubstitutor.e(new f1(linkedHashMap));
                List<e0> upperBounds = typeParameter.getUpperBounds();
                kotlin.jvm.internal.i.e(upperBounds, "getUpperBounds(...)");
                Set<e0> setC = h1Var.c(typeSubstitutorE, upperBounds, aVar2);
                if (setC.isEmpty()) {
                    return h1Var.a(aVar2);
                }
                if (setC.size() == 1) {
                    return (e0) y.Y(setC);
                }
                throw new IllegalArgumentException("Should only be one computed upper bound if no need to intersect all bounds");
        }
    }
}
