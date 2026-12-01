package kotlin.reflect.jvm.internal;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class p2 implements kv1.a {
    public final q2 a;

    public p2(q2 q2Var) {
        this.a = q2Var;
    }

    @Override // kv1.a
    public final Object invoke() {
        List<kotlin.reflect.jvm.internal.impl.types.e0> upperBounds = this.a.a.getUpperBounds();
        kotlin.jvm.internal.i.e(upperBounds, "getUpperBounds(...)");
        List<kotlin.reflect.jvm.internal.impl.types.e0> list = upperBounds;
        ArrayList arrayList = new ArrayList(kotlin.collections.s.m(list));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new o2((kotlin.reflect.jvm.internal.impl.types.e0) it.next(), null));
        }
        return arrayList;
    }
}
