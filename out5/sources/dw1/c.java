package dw1;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.types.s1;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class c implements kv1.l {
    public final d a;

    public c(d dVar) {
        this.a = dVar;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x004a  */
    /* JADX WARN: Code duplicated, block: B:17:0x0056  */
    /* JADX WARN: Code duplicated, block: B:19:0x006c  */
    /* JADX WARN: Code duplicated, block: B:26:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:27:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:30:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:32:0x00f3  */
    @Override // kv1.l
    public final Object invoke(Object obj) {
        kotlin.reflect.jvm.internal.impl.types.e1 e1VarI;
        List<kotlin.reflect.jvm.internal.impl.descriptors.z0> list;
        Iterator<T> it;
        ArrayList arrayList;
        s1 s1VarO;
        kotlin.reflect.jvm.internal.impl.load.java.w wVar;
        d.a aVar;
        kotlin.reflect.jvm.internal.impl.types.checker.p pVar = kotlin.reflect.jvm.internal.impl.types.checker.p.a;
        d.a it2 = (d.a) obj;
        kotlin.jvm.internal.i.f(it2, "it");
        d dVar = this.a;
        boolean z = ((l1) dVar).e;
        rw1.d receiver = it2.a;
        if (z && receiver != null) {
            kotlin.jvm.internal.i.f(receiver, "$receiver");
            if (!(receiver instanceof kotlin.reflect.jvm.internal.impl.types.e0)) {
                StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
                sb.append(receiver);
                sb.append(", ");
                throw new IllegalArgumentException(aa0.w0.a(kotlin.jvm.internal.l.a, receiver.getClass(), sb).toString());
            }
            if (!(receiver instanceof aw1.j)) {
                if (receiver != null) {
                    if (e1VarI instanceof kotlin.reflect.jvm.internal.impl.types.e1) {
                        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
                        sb2.append(e1VarI);
                        sb2.append(", ");
                        throw new IllegalArgumentException(aa0.w0.a(kotlin.jvm.internal.l.a, e1VarI.getClass(), sb2).toString());
                    }
                    List<kotlin.reflect.jvm.internal.impl.descriptors.z0> parameters = e1VarI.getParameters();
                    kotlin.jvm.internal.i.e(parameters, "getParameters(...)");
                    list = parameters;
                    kotlin.jvm.internal.i.f(receiver, "$receiver");
                    if (receiver instanceof kotlin.reflect.jvm.internal.impl.types.e0) {
                        StringBuilder sb3 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
                        sb3.append(receiver);
                        sb3.append(", ");
                        throw new IllegalArgumentException(aa0.w0.a(kotlin.jvm.internal.l.a, receiver.getClass(), sb3).toString());
                    }
                    List<kotlin.reflect.jvm.internal.impl.types.i1> listD0 = ((kotlin.reflect.jvm.internal.impl.types.e0) receiver).D0();
                    it = listD0.iterator();
                    arrayList = new ArrayList(Math.min(kotlin.collections.s.m(list), kotlin.collections.s.m(listD0)));
                    for (rw1.j jVar : list) {
                        s1VarO = kotlin.reflect.jvm.internal.impl.types.checker.b.a.o(pVar, (rw1.h) it.next());
                        wVar = it2.b;
                        if (s1VarO == null) {
                            aVar = new d.a(null, wVar, jVar);
                        } else {
                            dVar.getClass();
                            aVar = new d.a(s1VarO, ((l1) dVar).e().b(wVar, s1VarO.getAnnotations()), jVar);
                        }
                        arrayList.add(aVar);
                    }
                    return arrayList;
                }
            }
        } else if (receiver != null && (e1VarI = pVar.i(receiver)) != null) {
            if (e1VarI instanceof kotlin.reflect.jvm.internal.impl.types.e1) {
                StringBuilder sb4 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
                sb4.append(e1VarI);
                sb4.append(", ");
                throw new IllegalArgumentException(aa0.w0.a(kotlin.jvm.internal.l.a, e1VarI.getClass(), sb4).toString());
            }
            List<kotlin.reflect.jvm.internal.impl.descriptors.z0> parameters2 = e1VarI.getParameters();
            kotlin.jvm.internal.i.e(parameters2, "getParameters(...)");
            list = parameters2;
            kotlin.jvm.internal.i.f(receiver, "$receiver");
            if (receiver instanceof kotlin.reflect.jvm.internal.impl.types.e0) {
                StringBuilder sb5 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
                sb5.append(receiver);
                sb5.append(", ");
                throw new IllegalArgumentException(aa0.w0.a(kotlin.jvm.internal.l.a, receiver.getClass(), sb5).toString());
            }
            List<kotlin.reflect.jvm.internal.impl.types.i1> listD1 = ((kotlin.reflect.jvm.internal.impl.types.e0) receiver).D0();
            it = listD1.iterator();
            arrayList = new ArrayList(Math.min(kotlin.collections.s.m(list), kotlin.collections.s.m(listD1)));
            while (r5.hasNext() && it.hasNext()) {
                s1VarO = kotlin.reflect.jvm.internal.impl.types.checker.b.a.o(pVar, (rw1.h) it.next());
                wVar = it2.b;
                if (s1VarO == null) {
                    aVar = new d.a(null, wVar, jVar);
                } else {
                    dVar.getClass();
                    aVar = new d.a(s1VarO, ((l1) dVar).e().b(wVar, s1VarO.getAnnotations()), jVar);
                }
                arrayList.add(aVar);
            }
            return arrayList;
        }
        return null;
    }
}
