package kotlin.reflect.jvm.internal.impl.builtins.jvm;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.y;
import kotlin.reflect.jvm.internal.impl.descriptors.d0;
import kotlin.reflect.jvm.internal.impl.descriptors.z;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class f implements kv1.l {
    public static final f a = new f();

    @Override // kv1.l
    public final Object invoke(Object obj) {
        z module = (z) obj;
        g.a aVar = g.d;
        kotlin.jvm.internal.i.f(module, "module");
        List<d0> listQ = module.c0(g.f).q();
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : listQ) {
            if (obj2 instanceof qv1.c) {
                arrayList.add(obj2);
            }
        }
        return (qv1.c) y.G(arrayList);
    }
}
