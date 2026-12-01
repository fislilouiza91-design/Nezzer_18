package dw1;

import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.s1;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class i1 implements kv1.l {
    public static final i1 a = new i1();

    @Override // kv1.l
    public final Object invoke(Object obj) {
        kotlin.reflect.jvm.internal.impl.descriptors.f fVarB = ((s1) obj).F0().b();
        if (fVarB == null) {
            return Boolean.FALSE;
        }
        kotlin.reflect.jvm.internal.impl.name.f name = fVarB.getName();
        kotlin.reflect.jvm.internal.impl.name.c cVar = kotlin.reflect.jvm.internal.impl.builtins.jvm.c.f;
        return Boolean.valueOf(kotlin.jvm.internal.i.a(name, cVar.a.f()) && kotlin.jvm.internal.i.a(DescriptorUtilsKt.c(fVarB), cVar));
    }
}
