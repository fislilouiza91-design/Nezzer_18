package yv1;

import kotlin.reflect.jvm.internal.impl.descriptors.f1;
import kotlin.reflect.jvm.internal.impl.descriptors.z;
import kotlin.reflect.jvm.internal.impl.types.e0;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class f implements kv1.l {
    public static final f a = new f();

    @Override // kv1.l
    public final Object invoke(Object obj) {
        e0 type;
        z module = (z) obj;
        Object obj2 = g.a;
        kotlin.jvm.internal.i.f(module, "module");
        f1 f1VarB = b.b(e.b, module.j().j(qv1.n.a.t));
        return (f1VarB == null || (type = f1VarB.getType()) == null) ? qw1.i.c(ErrorTypeKind.UNMAPPED_ANNOTATION_TARGET_TYPE, new String[0]) : type;
    }
}
