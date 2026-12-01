package zv1;

import cw1.x;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.q0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class l implements kv1.l {
    public final m a;

    public l(m mVar) {
        this.a = mVar;
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Object, kotlin.e] */
    @Override // kv1.l
    public final Object invoke(Object obj) {
        x typeParameter = (x) obj;
        kotlin.jvm.internal.i.f(typeParameter, "typeParameter");
        m mVar = this.a;
        Integer num = (Integer) mVar.d.get(typeParameter);
        if (num == null) {
            return null;
        }
        int iIntValue = num.intValue();
        k kVar = mVar.a;
        kotlin.jvm.internal.i.f(kVar, "<this>");
        k kVar2 = new k(kVar.a, mVar, kVar.c);
        kotlin.reflect.jvm.internal.impl.descriptors.j jVar = mVar.b;
        return new q0(c.b(kVar2, jVar.getAnnotations()), typeParameter, mVar.c + iIntValue, jVar);
    }
}
