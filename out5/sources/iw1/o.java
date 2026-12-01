package iw1;

import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class o implements kv1.l<CallableMemberDescriptor, kotlin.l> {
    public final /* synthetic */ k a;
    public final /* synthetic */ CallableMemberDescriptor b;

    public o(k kVar, CallableMemberDescriptor callableMemberDescriptor) {
        this.a = kVar;
        this.b = callableMemberDescriptor;
    }

    @Override // kv1.l
    public final kotlin.l invoke(CallableMemberDescriptor callableMemberDescriptor) {
        CallableMemberDescriptor second = callableMemberDescriptor;
        k kVar = this.a;
        CallableMemberDescriptor callableMemberDescriptor2 = this.b;
        kotlin.jvm.internal.i.f(second, "second");
        kVar.b(callableMemberDescriptor2, second);
        return kotlin.l.a;
    }
}
