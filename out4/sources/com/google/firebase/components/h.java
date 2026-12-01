package com.google.firebase.components;

import com.google.firebase.concurrent.UiExecutor;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class h implements b, ok1.a {
    public static final e g = new e();
    public final k d;
    public final el1.b f;
    public final HashMap a = new HashMap();
    public final HashMap b = new HashMap();
    public final HashMap c = new HashMap();
    public final AtomicReference<Boolean> e = new AtomicReference<>();

    public h(UiExecutor uiExecutor, ArrayList arrayList, ArrayList arrayList2, el1.b bVar) {
        k kVar = new k(uiExecutor);
        this.d = kVar;
        this.f = bVar;
        ArrayList<a> arrayList3 = new ArrayList();
        arrayList3.add(a.b(kVar, k.class, sk1.d.class, sk1.c.class));
        arrayList3.add(a.b(this, ok1.a.class, new Class[0]));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            if (aVar != null) {
                arrayList3.add(aVar);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList4.add(it2.next());
        }
        ArrayList arrayList5 = new ArrayList();
        synchronized (this) {
            Iterator it3 = arrayList4.iterator();
            while (it3.hasNext()) {
                try {
                    ComponentRegistrar componentRegistrar = (ComponentRegistrar) ((wk1.a) it3.next()).get();
                    if (componentRegistrar != null) {
                        arrayList3.addAll(this.f.a(componentRegistrar));
                        it3.remove();
                    }
                } catch (InvalidRegistrarException unused) {
                    it3.remove();
                }
            }
            if (this.a.isEmpty()) {
                i.a(arrayList3);
            } else {
                ArrayList arrayList6 = new ArrayList(this.a.keySet());
                arrayList6.addAll(arrayList3);
                i.a(arrayList6);
            }
            for (final a aVar2 : arrayList3) {
                this.a.put(aVar2, new l(new wk1.a() { // from class: com.google.firebase.components.f
                    @Override // wk1.a
                    public final Object get() {
                        h hVar = this.a;
                        hVar.getClass();
                        a aVar3 = aVar2;
                        return aVar3.f.create(new q(aVar3, hVar));
                    }
                }));
            }
            arrayList5.addAll(h(arrayList3));
            arrayList5.addAll(i());
            g();
        }
        Iterator it4 = arrayList5.iterator();
        while (it4.hasNext()) {
            ((Runnable) it4.next()).run();
        }
        Boolean bool = this.e.get();
        if (bool != null) {
            f(this.a, bool.booleanValue());
        }
    }

    @Override // com.google.firebase.components.b
    public final Object a(Class cls) {
        return d(Qualified.a(cls));
    }

    @Override // com.google.firebase.components.b
    public final synchronized <T> wk1.a<T> b(Qualified<T> qualified) {
        return (wk1.a) this.b.get(qualified);
    }

    @Override // com.google.firebase.components.b
    public final Set c(Qualified qualified) {
        wk1.a aVar;
        synchronized (this) {
            aVar = (m) this.c.get(qualified);
            if (aVar == null) {
                aVar = g;
            }
        }
        return (Set) aVar.get();
    }

    @Override // com.google.firebase.components.b
    public final Object d(Qualified qualified) {
        wk1.a aVarB = b(qualified);
        if (aVarB == null) {
            return null;
        }
        return aVarB.get();
    }

    @Override // com.google.firebase.components.b
    public final wk1.a e(Class cls) {
        return b(Qualified.a(cls));
    }

    public final void f(HashMap map, boolean z) {
        ArrayDeque arrayDeque;
        for (Map.Entry entry : map.entrySet()) {
            a aVar = (a) entry.getKey();
            wk1.a aVar2 = (wk1.a) entry.getValue();
            int i = aVar.d;
            if (i == 1 || (i == 2 && z)) {
                aVar2.get();
            }
        }
        k kVar = this.d;
        synchronized (kVar) {
            arrayDeque = kVar.b;
            if (arrayDeque != null) {
                kVar.b = null;
            } else {
                arrayDeque = null;
            }
        }
        if (arrayDeque != null) {
            Iterator it = arrayDeque.iterator();
            while (it.hasNext()) {
                kVar.e((sk1.a) it.next());
            }
        }
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public final void g() {
        for (a aVar : this.a.keySet()) {
            for (j jVar : aVar.c) {
                if (jVar.b == 2 && !this.c.containsKey(jVar.a)) {
                    HashMap map = this.c;
                    Qualified<?> qualified = jVar.a;
                    Set set = Collections.EMPTY_SET;
                    m mVar = new m();
                    mVar.b = null;
                    mVar.a = Collections.newSetFromMap(new ConcurrentHashMap());
                    mVar.a.addAll(set);
                    map.put(qualified, mVar);
                } else if (this.b.containsKey(jVar.a)) {
                    continue;
                } else {
                    int i = jVar.b;
                    if (i == 1) {
                        throw new MissingDependencyException("Unsatisfied dependency for component " + aVar + ": " + jVar.a);
                    }
                    if (i != 2) {
                        HashMap map2 = this.b;
                        Qualified<?> qualified2 = jVar.a;
                        com.aliexpress.component.photopicker.m mVar2 = o.c;
                        n nVar = o.d;
                        o oVar = new o();
                        oVar.a = mVar2;
                        oVar.b = nVar;
                        map2.put(qualified2, oVar);
                    }
                }
            }
        }
    }

    public final ArrayList h(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            if (aVar.e == 0) {
                wk1.a aVar2 = (wk1.a) this.a.get(aVar);
                Iterator it2 = aVar.b.iterator();
                while (it2.hasNext()) {
                    Qualified qualified = (Qualified) it2.next();
                    HashMap map = this.b;
                    if (map.containsKey(qualified)) {
                        arrayList2.add(new com.alibaba.aliexpress.android.search.activate.nav.view.a((o) ((wk1.a) map.get(qualified)), aVar2, 2));
                    } else {
                        map.put(qualified, aVar2);
                    }
                }
            }
        }
        return arrayList2;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public final ArrayList i() {
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        for (Map.Entry entry : this.a.entrySet()) {
            a aVar = (a) entry.getKey();
            if (aVar.e != 0) {
                wk1.a aVar2 = (wk1.a) entry.getValue();
                Iterator it = aVar.b.iterator();
                while (it.hasNext()) {
                    Qualified qualified = (Qualified) it.next();
                    if (!map.containsKey(qualified)) {
                        map.put(qualified, new HashSet());
                    }
                    ((Set) map.get(qualified)).add(aVar2);
                }
            }
        }
        for (Map.Entry entry2 : map.entrySet()) {
            Object key = entry2.getKey();
            HashMap map2 = this.c;
            if (map2.containsKey(key)) {
                m mVar = (m) map2.get(entry2.getKey());
                Iterator it2 = ((Set) entry2.getValue()).iterator();
                while (it2.hasNext()) {
                    arrayList.add(new com.alibaba.global.payment.ui.viewmodel.d(mVar, (wk1.a) it2.next(), 1));
                }
            } else {
                Qualified qualified2 = (Qualified) entry2.getKey();
                Set set = (Set) ((Collection) entry2.getValue());
                m mVar2 = new m();
                mVar2.b = null;
                mVar2.a = Collections.newSetFromMap(new ConcurrentHashMap());
                mVar2.a.addAll(set);
                map2.put(qualified2, mVar2);
            }
        }
        return arrayList;
    }
}
