package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class k implements kv1.a {
    public final DeserializedClassDescriptor.a a;

    public k(DeserializedClassDescriptor.a aVar) {
        this.a = aVar;
    }

    @Override // kv1.a
    public final Object invoke() {
        nw1.d dVar = nw1.d.m;
        nw1.j.a.getClass();
        return this.a.i(dVar, nw1.i.a, NoLookupLocation.WHEN_GET_ALL_DESCRIPTORS);
    }
}
