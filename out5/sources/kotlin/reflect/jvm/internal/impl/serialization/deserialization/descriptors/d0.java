package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class d0 extends a {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(@NotNull LockBasedStorageManager storageManager, @NotNull kv1.a aVar) {
        super(storageManager, aVar);
        kotlin.jvm.internal.i.f(storageManager, "storageManager");
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.a, rv1.g
    public final boolean isEmpty() {
        return false;
    }
}
