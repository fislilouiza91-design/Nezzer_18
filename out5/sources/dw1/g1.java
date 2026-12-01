package dw1;

import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class g1 implements kv1.l {
    public static final g1 a = new g1();

    @Override // kv1.l
    public final Object invoke(Object obj) {
        CallableMemberDescriptor it = (CallableMemberDescriptor) obj;
        kotlin.jvm.internal.i.f(it, "it");
        kotlin.reflect.jvm.internal.impl.types.e0 returnType = it.getReturnType();
        kotlin.jvm.internal.i.c(returnType);
        return returnType;
    }
}
