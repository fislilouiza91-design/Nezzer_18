package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Property;
import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class z implements kv1.a {
    public final h0 a;
    public final ProtoBuf$Property b;
    public final kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.y c;

    public z(h0 h0Var, ProtoBuf$Property protoBuf$Property, kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.y yVar) {
        this.a = h0Var;
        this.b = protoBuf$Property;
        this.c = yVar;
    }

    @Override // kv1.a
    public final Object invoke() {
        h0 h0Var = this.a;
        LockBasedStorageManager lockBasedStorageManager = h0Var.a.a.a;
        f0 f0Var = new f0(h0Var, this.b, this.c);
        lockBasedStorageManager.getClass();
        return new LockBasedStorageManager.f(lockBasedStorageManager, f0Var);
    }
}
