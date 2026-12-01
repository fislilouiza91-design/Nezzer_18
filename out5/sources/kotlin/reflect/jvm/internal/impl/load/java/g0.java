package kotlin.reflect.jvm.internal.impl.load.java;

import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.t0;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class g0 implements kv1.l {
    public static final g0 a = new g0();

    @Override // kv1.l
    public final Object invoke(Object obj) {
        CallableMemberDescriptor it = (CallableMemberDescriptor) obj;
        kotlin.jvm.internal.i.f(it, "it");
        int i = c.l;
        t0 t0Var = (t0) it;
        return Boolean.valueOf(qv1.l.z(t0Var) && DescriptorUtilsKt.b(t0Var, new dw1.i0(t0Var, 1)) != null);
    }
}
