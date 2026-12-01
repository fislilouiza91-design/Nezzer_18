package iw1;

import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class o implements kv1.l<CallableMemberDescriptor, kotlin.l> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k f56666a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ CallableMemberDescriptor f56667b;

    public o(k kVar, CallableMemberDescriptor callableMemberDescriptor) {
        this.f56666a = kVar;
        this.f56667b = callableMemberDescriptor;
    }

    @Override // kv1.l
    public final kotlin.l invoke(CallableMemberDescriptor callableMemberDescriptor) {
        CallableMemberDescriptor second = callableMemberDescriptor;
        k kVar = this.f56666a;
        CallableMemberDescriptor callableMemberDescriptor2 = this.f56667b;
        kotlin.jvm.internal.i.f(second, "second");
        kVar.b(callableMemberDescriptor2, second);
        return kotlin.l.f58020a;
    }
}
