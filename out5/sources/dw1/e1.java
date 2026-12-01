package dw1;

import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class e1 implements kv1.l {
    public static final e1 a = new e1();

    @Override // kv1.l
    public final Object invoke(Object obj) {
        CallableMemberDescriptor it = (CallableMemberDescriptor) obj;
        kotlin.jvm.internal.i.f(it, "it");
        kotlin.reflect.jvm.internal.impl.descriptors.q0 q0VarJ = it.J();
        kotlin.jvm.internal.i.c(q0VarJ);
        kotlin.reflect.jvm.internal.impl.types.e0 type = q0VarJ.getType();
        kotlin.jvm.internal.i.e(type, "getType(...)");
        return type;
    }
}
