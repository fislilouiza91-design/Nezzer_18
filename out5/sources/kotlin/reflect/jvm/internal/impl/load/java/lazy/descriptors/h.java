package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import java.util.ArrayList;
import kotlin.Pair;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class h implements kv1.a {
    public final i a;

    public h(i iVar) {
        this.a = iVar;
    }

    @Override // kv1.a
    public final Object invoke() {
        i iVar = this.a;
        ArrayList<cw1.b> arrayListB = iVar.b.b();
        ArrayList arrayList = new ArrayList();
        for (cw1.b bVar : arrayListB) {
            kotlin.reflect.jvm.internal.impl.name.f name = bVar.getName();
            if (name == null) {
                name = kotlin.reflect.jvm.internal.impl.load.java.a0.b;
            }
            kotlin.reflect.jvm.internal.impl.resolve.constants.g<?> gVarD = iVar.d(bVar);
            Pair pair = gVarD != null ? new Pair(name, gVarD) : null;
            if (pair != null) {
                arrayList.add(pair);
            }
        }
        return kotlin.collections.i0.p(arrayList);
    }
}
