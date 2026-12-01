package kotlin.reflect.jvm.internal.impl.load.java;

import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class d implements kv1.l {
    public static final d a = new d();

    @Override // kv1.l
    public final Object invoke(Object obj) {
        CallableMemberDescriptor it = (CallableMemberDescriptor) obj;
        int i = f.l;
        kotlin.jvm.internal.i.f(it, "it");
        return Boolean.valueOf(kotlin.collections.y.A(SpecialGenericSignatures.f, kotlin.reflect.jvm.internal.impl.load.kotlin.a0.b(it)));
    }
}
