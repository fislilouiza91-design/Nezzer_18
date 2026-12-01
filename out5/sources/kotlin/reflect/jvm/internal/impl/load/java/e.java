package kotlin.reflect.jvm.internal.impl.load.java;

import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class e implements kv1.l {
    public static final e a = new e();

    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    @Override // kv1.l
    public final Object invoke(Object obj) {
        boolean z;
        CallableMemberDescriptor it = (CallableMemberDescriptor) obj;
        int i = f.l;
        kotlin.jvm.internal.i.f(it, "it");
        if (it instanceof kotlin.reflect.jvm.internal.impl.descriptors.t) {
            if (kotlin.collections.y.A(SpecialGenericSignatures.f, kotlin.reflect.jvm.internal.impl.load.kotlin.a0.b(it))) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }
}
