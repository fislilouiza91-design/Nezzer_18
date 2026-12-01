package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class g implements kv1.a {
    public final i a;

    public g(i iVar) {
        this.a = iVar;
    }

    @Override // kv1.a
    public final Object invoke() {
        i iVar = this.a;
        kotlin.reflect.jvm.internal.impl.name.c cVarC = iVar.c();
        cw1.a aVar = iVar.b;
        if (cVarC == null) {
            return qw1.i.c(ErrorTypeKind.NOT_FOUND_FQNAME_FOR_JAVA_ANNOTATION, aVar.toString());
        }
        zv1.k kVar = iVar.a;
        kotlin.reflect.jvm.internal.impl.descriptors.d dVarB = kotlin.reflect.jvm.internal.impl.builtins.jvm.d.b(cVarC, kVar.a.o.d);
        if (dVarB == null) {
            kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.o oVarQ = aVar.q();
            zv1.d dVar = kVar.a;
            dVarB = dVar.k.a(oVarQ);
            if (dVarB == null) {
                dVarB = FindClassInModuleKt.c(dVar.o, new kotlin.reflect.jvm.internal.impl.name.b(cVarC.b(), cVarC.a.f()), dVar.d.c().l);
            }
        }
        return dVarB.n();
    }
}
