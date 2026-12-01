package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class q implements kv1.a {
    public final v a;

    public q(v vVar) {
        this.a = vVar;
    }

    @Override // kv1.a
    public final Object invoke() {
        Collection<cw1.n> fields = this.a.o.getFields();
        ArrayList arrayList = new ArrayList();
        for (Object obj : fields) {
            if (((cw1.n) obj).B()) {
                arrayList.add(obj);
            }
        }
        int iA = kotlin.collections.h0.a(kotlin.collections.s.m(arrayList));
        if (iA < 16) {
            iA = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
        for (Object obj2 : arrayList) {
            linkedHashMap.put(((cw1.n) obj2).getName(), obj2);
        }
        return linkedHashMap;
    }
}
