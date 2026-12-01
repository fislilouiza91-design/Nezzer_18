package kotlin.reflect.jvm.internal;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class p0 implements kv1.a {
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ p0(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // kv1.a
    public final Object invoke() {
        switch (this.a) {
            case 0:
                Collection collectionA = nw1.m.a.a(((KClassImpl.a) this.b).a().N(), null, 3);
                ArrayList<kotlin.reflect.jvm.internal.impl.descriptors.i> arrayList = new ArrayList();
                for (Object obj : collectionA) {
                    if (!iw1.h.m((kotlin.reflect.jvm.internal.impl.descriptors.i) obj)) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                for (kotlin.reflect.jvm.internal.impl.descriptors.i iVar : arrayList) {
                    kotlin.reflect.jvm.internal.impl.descriptors.d dVar = iVar instanceof kotlin.reflect.jvm.internal.impl.descriptors.d ? (kotlin.reflect.jvm.internal.impl.descriptors.d) iVar : null;
                    Class<?> clsK = dVar != null ? z2.k(dVar) : null;
                    KClassImpl kClassImpl = clsK != null ? new KClassImpl(clsK) : null;
                    if (kClassImpl != null) {
                        arrayList2.add(kClassImpl);
                    }
                }
                return arrayList2;
            default:
                tv1.b0 b0Var = (tv1.b0) this.b;
                if (b0Var.isEmpty()) {
                    return nw1.j.b.b;
                }
                List<kotlin.reflect.jvm.internal.impl.descriptors.d0> listQ = b0Var.q();
                ArrayList arrayList3 = new ArrayList(kotlin.collections.s.m(listQ));
                Iterator<T> it = listQ.iterator();
                while (it.hasNext()) {
                    arrayList3.add(((kotlin.reflect.jvm.internal.impl.descriptors.d0) it.next()).l());
                }
                tv1.h0 h0Var = b0Var.c;
                kotlin.reflect.jvm.internal.impl.name.c cVar = b0Var.d;
                return nw1.b.a.a("package view scope for " + cVar + " in " + h0Var.getName(), kotlin.collections.y.W(arrayList3, new tv1.r0(h0Var, cVar)));
        }
    }
}
