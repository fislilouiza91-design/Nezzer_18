package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b implements kv1.l {
    public final c a;

    public b(c cVar) {
        this.a = cVar;
    }

    @Override // kv1.l
    public final Object invoke(Object obj) throws IOException {
        InputStream inputStreamA;
        kotlin.reflect.jvm.internal.impl.name.c fqName = (kotlin.reflect.jvm.internal.impl.name.c) obj;
        kotlin.jvm.internal.i.f(fqName, "fqName");
        c cVar = this.a;
        kotlin.reflect.jvm.internal.impl.builtins.jvm.s sVar = (kotlin.reflect.jvm.internal.impl.builtins.jvm.s) cVar;
        sVar.getClass();
        vv1.g gVar = sVar.b;
        if (fqName.c(qv1.n.k)) {
            kotlin.reflect.jvm.internal.impl.serialization.deserialization.builtins.a.m.getClass();
            String strA = kotlin.reflect.jvm.internal.impl.serialization.deserialization.builtins.a.a(fqName);
            gVar.b.getClass();
            inputStreamA = kotlin.reflect.jvm.internal.impl.serialization.deserialization.builtins.d.a(strA);
        } else {
            inputStreamA = null;
        }
        kotlin.reflect.jvm.internal.impl.serialization.deserialization.builtins.c cVarA = inputStreamA != null ? kotlin.reflect.jvm.internal.impl.serialization.deserialization.builtins.c.a.a(fqName, sVar.a, sVar.c, inputStreamA) : null;
        if (cVarA == null) {
            return null;
        }
        m mVar = cVar.d;
        if (mVar != null) {
            cVarA.D0(mVar);
            return cVarA;
        }
        kotlin.jvm.internal.i.o("components");
        throw null;
    }
}
