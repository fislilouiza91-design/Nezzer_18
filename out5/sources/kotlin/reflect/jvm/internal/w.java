package kotlin.reflect.jvm.internal;

import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class w implements kv1.a {
    public final CallableMemberDescriptor a;
    public final int b;

    public w(CallableMemberDescriptor callableMemberDescriptor, int i) {
        this.a = callableMemberDescriptor;
        this.b = i;
    }

    @Override // kv1.a
    public final Object invoke() {
        kotlin.reflect.jvm.internal.impl.descriptors.f1 f1Var = this.a.e().get(this.b);
        kotlin.jvm.internal.i.e(f1Var, "get(...)");
        return f1Var;
    }
}
