package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.t0;
import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class e0 implements kv1.l {
    public final h0 a;

    public e0(h0 h0Var) {
        this.a = h0Var;
    }

    @Override // kv1.l
    public final Object invoke(Object obj) {
        kotlin.reflect.jvm.internal.impl.name.f name = (kotlin.reflect.jvm.internal.impl.name.f) obj;
        kotlin.jvm.internal.i.f(name, "name");
        h0 h0Var = this.a;
        LinkedHashSet linkedHashSet = new LinkedHashSet((Collection) ((LockBasedStorageManager.k) h0Var.f).invoke(name));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj2 : linkedHashSet) {
            String strA = kotlin.reflect.jvm.internal.impl.load.kotlin.a0.a((t0) obj2, 2);
            Object arrayList = linkedHashMap.get(strA);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(strA, arrayList);
            }
            ((List) arrayList).add(obj2);
        }
        for (List list : linkedHashMap.values()) {
            if (list.size() != 1) {
                List list2 = list;
                Collection collectionA = iw1.q.a(list2, g0.a);
                linkedHashSet.removeAll(list2);
                linkedHashSet.addAll(collectionA);
            }
        }
        h0Var.m(linkedHashSet, name);
        zv1.k kVar = h0Var.b;
        return kotlin.collections.y.i0(kVar.a.r.c(kVar, linkedHashSet));
    }
}
