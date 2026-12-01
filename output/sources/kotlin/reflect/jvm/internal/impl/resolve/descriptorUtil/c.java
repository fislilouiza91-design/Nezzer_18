package kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil;

import java.util.Collection;
import kotlin.collections.EmptyList;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class c implements xw1.b.c {
    @Override // xw1.b.c
    public final Iterable a(Object obj) {
        Collection<? extends CallableMemberDescriptor> collectionK;
        CallableMemberDescriptor callableMemberDescriptor = (CallableMemberDescriptor) obj;
        return (callableMemberDescriptor == null || (collectionK = callableMemberDescriptor.k()) == null) ? EmptyList.INSTANCE : collectionK;
    }
}
