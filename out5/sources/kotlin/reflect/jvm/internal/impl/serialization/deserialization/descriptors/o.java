package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$EnumEntry;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class o implements kv1.a {
    public final DeserializedClassDescriptor a;
    public final ProtoBuf$EnumEntry b;

    public o(DeserializedClassDescriptor deserializedClassDescriptor, ProtoBuf$EnumEntry protoBuf$EnumEntry) {
        this.a = deserializedClassDescriptor;
        this.b = protoBuf$EnumEntry;
    }

    @Override // kv1.a
    public final Object invoke() {
        DeserializedClassDescriptor deserializedClassDescriptor = this.a;
        return kotlin.collections.y.i0(deserializedClassDescriptor.l.a.e.b(deserializedClassDescriptor.w, this.b));
    }
}
