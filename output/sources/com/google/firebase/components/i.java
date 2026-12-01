package com.google.firebase.components;

import com.lazada.msg.ui.data.model.CardType;
import com.taobao.ju.track.impl.TrackImpl;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class i {

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final com.google.firebase.components.a<?> f46381a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final HashSet f46382b = new HashSet();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final HashSet f46383c = new HashSet();

        public a(com.google.firebase.components.a<?> aVar) {
            this.f46381a = aVar;
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Qualified<?> f46384a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f46385b;

        public b() {
            throw null;
        }

        public b(Qualified qualified, boolean z12) {
            this.f46384a = qualified;
            this.f46385b = z12;
        }

        public final boolean equals(Object obj) {
            if (obj instanceof b) {
                b bVar = (b) obj;
                if (bVar.f46384a.equals(this.f46384a) && bVar.f46385b == this.f46385b) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            return ((this.f46384a.hashCode() ^ CardType.OFFICIAL_MESSAGE_DETAIL_ITEM) * CardType.OFFICIAL_MESSAGE_DETAIL_ITEM) ^ Boolean.valueOf(this.f46385b).hashCode();
        }
    }

    public static void a(ArrayList arrayList) {
        HashMap map = new HashMap(arrayList.size());
        Iterator it = arrayList.iterator();
        while (true) {
            int i12 = 0;
            if (!it.hasNext()) {
                Iterator it2 = map.values().iterator();
                while (it2.hasNext()) {
                    for (a aVar : (Set) it2.next()) {
                        for (j jVar : aVar.f46381a.f46358c) {
                            if (jVar.f46388c == 0) {
                                Set<a> set = (Set) map.get(new b(jVar.f46386a, jVar.f46387b == 2));
                                if (set != null) {
                                    for (a aVar2 : set) {
                                        aVar.f46382b.add(aVar2);
                                        aVar2.f46383c.add(aVar);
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
                    if (aVar3.f46383c.isEmpty()) {
                        hashSet2.add(aVar3);
                    }
                }
                while (!hashSet2.isEmpty()) {
                    a aVar4 = (a) hashSet2.iterator().next();
                    hashSet2.remove(aVar4);
                    i12++;
                    for (a aVar5 : aVar4.f46382b) {
                        aVar5.f46383c.remove(aVar4);
                        if (aVar5.f46383c.isEmpty()) {
                            hashSet2.add(aVar5);
                        }
                    }
                }
                if (i12 == arrayList.size()) {
                    return;
                }
                ArrayList arrayList2 = new ArrayList();
                for (a aVar6 : hashSet) {
                    if (!aVar6.f46383c.isEmpty() && !aVar6.f46382b.isEmpty()) {
                        arrayList2.add(aVar6.f46381a);
                    }
                }
                throw new DependencyCycleException(arrayList2);
            }
            com.google.firebase.components.a aVar7 = (com.google.firebase.components.a) it.next();
            a aVar8 = new a(aVar7);
            Iterator it4 = aVar7.f46357b.iterator();
            while (it4.hasNext()) {
                Qualified qualified = (Qualified) it4.next();
                boolean z12 = aVar7.f46360e == 0;
                b bVar = new b(qualified, !z12);
                if (!map.containsKey(bVar)) {
                    map.put(bVar, new HashSet());
                }
                Set set2 = (Set) map.get(bVar);
                if (!set2.isEmpty() && z12) {
                    throw new IllegalArgumentException("Multiple components provide " + qualified + TrackImpl.PARAM_INTERNAL_SPM_SPLIT);
                }
                set2.add(aVar8);
            }
        }
    }
}
