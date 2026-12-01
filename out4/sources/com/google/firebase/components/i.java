package com.google.firebase.components;

import com.lazada.msg.ui.data.model.CardType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class i {

    public static class a {
        public final com.google.firebase.components.a<?> a;
        public final HashSet b = new HashSet();
        public final HashSet c = new HashSet();

        public a(com.google.firebase.components.a<?> aVar) {
            this.a = aVar;
        }
    }

    public static class b {
        public final Qualified<?> a;
        public final boolean b;

        public b() {
            throw null;
        }

        public b(Qualified qualified, boolean z) {
            this.a = qualified;
            this.b = z;
        }

        public final boolean equals(Object obj) {
            if (obj instanceof b) {
                b bVar = (b) obj;
                if (bVar.a.equals(this.a) && bVar.b == this.b) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            return ((this.a.hashCode() ^ CardType.OFFICIAL_MESSAGE_DETAIL_ITEM) * CardType.OFFICIAL_MESSAGE_DETAIL_ITEM) ^ Boolean.valueOf(this.b).hashCode();
        }
    }

    public static void a(ArrayList arrayList) {
        HashMap map = new HashMap(arrayList.size());
        Iterator it = arrayList.iterator();
        while (true) {
            int i = 0;
            if (!it.hasNext()) {
                Iterator it2 = map.values().iterator();
                while (it2.hasNext()) {
                    for (a aVar : (Set) it2.next()) {
                        for (j jVar : aVar.a.c) {
                            if (jVar.c == 0) {
                                Set<a> set = (Set) map.get(new b(jVar.a, jVar.b == 2));
                                if (set != null) {
                                    for (a aVar2 : set) {
                                        aVar.b.add(aVar2);
                                        aVar2.c.add(aVar);
                                    }
                                }
                            }
                        }
                    }
                }
                HashSet<a> hashSet = new HashSet();
                Iterator it3 = map.values().iterator();
                while (it3.hasNext()) {
                    hashSet.addAll((Set) it3.next());
                }
                HashSet hashSet2 = new HashSet();
                for (a aVar3 : hashSet) {
                    if (aVar3.c.isEmpty()) {
                        hashSet2.add(aVar3);
                    }
                }
                while (!hashSet2.isEmpty()) {
                    a aVar4 = (a) hashSet2.iterator().next();
                    hashSet2.remove(aVar4);
                    i++;
                    for (a aVar5 : aVar4.b) {
                        aVar5.c.remove(aVar4);
                        if (aVar5.c.isEmpty()) {
                            hashSet2.add(aVar5);
                        }
                    }
                }
                if (i == arrayList.size()) {
                    return;
                }
                ArrayList arrayList2 = new ArrayList();
                for (a aVar6 : hashSet) {
                    if (!aVar6.c.isEmpty() && !aVar6.b.isEmpty()) {
                        arrayList2.add(aVar6.a);
                    }
                }
                throw new DependencyCycleException(arrayList2);
            }
            com.google.firebase.components.a aVar7 = (com.google.firebase.components.a) it.next();
            a aVar8 = new a(aVar7);
            Iterator it4 = aVar7.b.iterator();
            while (it4.hasNext()) {
                Qualified qualified = (Qualified) it4.next();
                boolean z = aVar7.e == 0;
                b bVar = new b(qualified, !z);
                if (!map.containsKey(bVar)) {
                    map.put(bVar, new HashSet());
                }
                Set set2 = (Set) map.get(bVar);
                if (!set2.isEmpty() && z) {
                    throw new IllegalArgumentException("Multiple components provide " + qualified + ".");
                }
                set2.add(aVar8);
            }
        }
    }
}
