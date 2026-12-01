package tv1;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class g0 implements kv1.a {
    public final h0 a;

    public g0(h0 h0Var) {
        this.a = h0Var;
    }

    @Override // kv1.a
    public final Object invoke() {
        h0 h0Var = this.a;
        e0 e0Var = h0Var.g;
        if (e0Var == null) {
            StringBuilder sb = new StringBuilder("Dependencies of module ");
            String str = h0Var.getName().a;
            kotlin.jvm.internal.i.e(str, "toString(...)");
            sb.append(str);
            sb.append(" were not set before querying module content");
            throw new AssertionError(sb.toString());
        }
        List<h0> list = e0Var.a;
        h0Var.w0();
        list.contains(h0Var);
        List<h0> list2 = list;
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            ((h0) it.next()).getClass();
        }
        ArrayList arrayList = new ArrayList(kotlin.collections.s.m(list2));
        Iterator<T> it2 = list2.iterator();
        while (it2.hasNext()) {
            kotlin.reflect.jvm.internal.impl.descriptors.e0 e0Var2 = ((h0) it2.next()).h;
            kotlin.jvm.internal.i.c(e0Var2);
            arrayList.add(e0Var2);
        }
        return new n(arrayList, "CompositeProvider@ModuleDescriptor for " + h0Var.getName());
    }
}
