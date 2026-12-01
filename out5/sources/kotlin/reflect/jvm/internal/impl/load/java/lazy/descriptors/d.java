package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class d implements kv1.a {
    public final e a;

    public d(e eVar) {
        this.a = eVar;
    }

    @Override // kv1.a
    public final Object invoke() {
        e eVar = this.a;
        w wVar = eVar.c;
        wVar.getClass();
        Collection<kotlin.reflect.jvm.internal.impl.load.kotlin.v> collectionValues = ((Map) kotlin.reflect.jvm.internal.impl.storage.m.a(wVar.j, w.n[0])).values();
        ArrayList arrayList = new ArrayList();
        for (kotlin.reflect.jvm.internal.impl.load.kotlin.v vVar : collectionValues) {
            zv1.d dVar = eVar.b.a;
            kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.x xVarA = dVar.d.a(eVar.c, vVar);
            if (xVarA != null) {
                arrayList.add(xVarA);
            }
        }
        return (nw1.j[]) ww1.a.b(arrayList).toArray(new nw1.j[0]);
    }
}
