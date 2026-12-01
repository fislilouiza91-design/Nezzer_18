package dw1;

import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class f1 implements kv1.l {
    public final kotlin.reflect.jvm.internal.impl.descriptors.f1 a;

    public f1(kotlin.reflect.jvm.internal.impl.descriptors.f1 f1Var) {
        this.a = f1Var;
    }

    @Override // kv1.l
    public final Object invoke(Object obj) {
        CallableMemberDescriptor it = (CallableMemberDescriptor) obj;
        kotlin.jvm.internal.i.f(it, "it");
        kotlin.reflect.jvm.internal.impl.types.e0 type = it.e().get(this.a.getIndex()).getType();
        kotlin.jvm.internal.i.e(type, "getType(...)");
        return type;
    }
}
