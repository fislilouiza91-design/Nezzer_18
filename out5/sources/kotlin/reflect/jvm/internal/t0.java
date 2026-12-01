package kotlin.reflect.jvm.internal;

import java.util.ArrayList;
import java.util.Collection;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class t0 implements kv1.a {
    public final KClassImpl.a a;

    public t0(KClassImpl.a aVar) {
        this.a = aVar;
    }

    @Override // kv1.a
    public final Object invoke() {
        Collection<kotlin.reflect.jvm.internal.impl.descriptors.d> collectionU = this.a.a().u();
        kotlin.jvm.internal.i.e(collectionU, "getSealedSubclasses(...)");
        ArrayList arrayList = new ArrayList();
        for (kotlin.reflect.jvm.internal.impl.descriptors.d dVar : collectionU) {
            kotlin.jvm.internal.i.d(dVar, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
            Class<?> clsK = z2.k(dVar);
            KClassImpl kClassImpl = clsK != null ? new KClassImpl(clsK) : null;
            if (kClassImpl != null) {
                arrayList.add(kClassImpl);
            }
        }
        return arrayList;
    }
}
