package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import java.util.ArrayList;
import kotlin.reflect.jvm.internal.impl.descriptors.z0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class k implements kv1.a {
    public final m a;

    public k(m mVar) {
        this.a = mVar;
    }

    @Override // kv1.a
    public final Object invoke() {
        m mVar = this.a;
        ArrayList<cw1.x> typeParameters = mVar.h.getTypeParameters();
        ArrayList arrayList = new ArrayList(kotlin.collections.s.m(typeParameters));
        for (cw1.x xVar : typeParameters) {
            z0 z0VarA = mVar.j.b.a(xVar);
            if (z0VarA == null) {
                throw new AssertionError("Parameter " + xVar + " surely belongs to class " + mVar.h + ", so it must be resolved");
            }
            arrayList.add(z0VarA);
        }
        return arrayList;
    }
}
