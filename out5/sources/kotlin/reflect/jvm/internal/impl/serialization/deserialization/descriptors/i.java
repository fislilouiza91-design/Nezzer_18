package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class i implements kv1.a {
    public final DeserializedClassDescriptor a;

    public i(DeserializedClassDescriptor deserializedClassDescriptor) {
        this.a = deserializedClassDescriptor;
    }

    @Override // kv1.a
    public final Object invoke() {
        DeserializedClassDescriptor deserializedClassDescriptor = this.a;
        return kotlin.collections.y.i0(deserializedClassDescriptor.l.a.e.a(deserializedClassDescriptor.w));
    }
}
