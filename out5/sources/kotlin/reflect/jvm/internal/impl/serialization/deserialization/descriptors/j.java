package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.EmptyList;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil;
import kotlin.reflect.jvm.internal.impl.types.e0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class j implements kv1.a {
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ j(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r7v6, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8, types: [java.util.ArrayList] */
    @Override // kv1.a
    public final Object invoke() {
        ?? arrayList;
        switch (this.a) {
            case 0:
                return (ArrayList) this.b;
            default:
                nw1.f fVar = (nw1.f) this.b;
                List<kotlin.reflect.jvm.internal.impl.descriptors.t> listH = fVar.h();
                List<kotlin.reflect.jvm.internal.impl.descriptors.t> list = listH;
                ArrayList arrayList2 = new ArrayList(3);
                Collection<e0> supertypes = fVar.b.g().getSupertypes();
                kotlin.jvm.internal.i.e(supertypes, "getSupertypes(...)");
                ArrayList arrayList3 = new ArrayList();
                Iterator it = supertypes.iterator();
                while (it.hasNext()) {
                    kotlin.collections.v.q(arrayList3, nw1.m.a.a(((e0) it.next()).l(), null, 3));
                }
                ArrayList arrayList4 = new ArrayList();
                for (Object obj : arrayList3) {
                    if (obj instanceof CallableMemberDescriptor) {
                        arrayList4.add(obj);
                    }
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Object obj2 : arrayList4) {
                    kotlin.reflect.jvm.internal.impl.name.f name = ((CallableMemberDescriptor) obj2).getName();
                    Object arrayList5 = linkedHashMap.get(name);
                    if (arrayList5 == null) {
                        arrayList5 = new ArrayList();
                        linkedHashMap.put(name, arrayList5);
                    }
                    ((List) arrayList5).add(obj2);
                }
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    Object key = entry.getKey();
                    kotlin.jvm.internal.i.e(key, "component1(...)");
                    kotlin.reflect.jvm.internal.impl.name.f fVar2 = (kotlin.reflect.jvm.internal.impl.name.f) key;
                    List list2 = (List) entry.getValue();
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    for (Object obj3 : list2) {
                        Boolean boolValueOf = Boolean.valueOf(((CallableMemberDescriptor) obj3) instanceof kotlin.reflect.jvm.internal.impl.descriptors.t);
                        Object arrayList6 = linkedHashMap2.get(boolValueOf);
                        if (arrayList6 == null) {
                            arrayList6 = new ArrayList();
                            linkedHashMap2.put(boolValueOf, arrayList6);
                        }
                        ((List) arrayList6).add(obj3);
                    }
                    for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
                        boolean zBooleanValue = ((Boolean) entry2.getKey()).booleanValue();
                        List list3 = (List) entry2.getValue();
                        OverridingUtil overridingUtil = OverridingUtil.e;
                        List list4 = list3;
                        if (zBooleanValue) {
                            arrayList = new ArrayList();
                            for (Object obj4 : listH) {
                                if (kotlin.jvm.internal.i.a(((kotlin.reflect.jvm.internal.impl.descriptors.t) obj4).getName(), fVar2)) {
                                    arrayList.add(obj4);
                                }
                            }
                        } else {
                            arrayList = EmptyList.INSTANCE;
                        }
                        overridingUtil.h(fVar2, list4, (Collection) arrayList, fVar.b, new nw1.e(arrayList2, fVar));
                    }
                }
                return kotlin.collections.y.V(list, xw1.a.b(arrayList2));
        }
    }
}
