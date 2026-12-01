package kotlin.reflect.jvm.internal.impl.storage;

import kotlin.collections.EmptyList;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class d extends LockBasedStorageManager.h<Object> {
    public final /* synthetic */ EmptyList d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(LockBasedStorageManager lockBasedStorageManager, kv1.a aVar, EmptyList emptyList) {
        super(lockBasedStorageManager, aVar);
        this.d = emptyList;
        if (lockBasedStorageManager != null) {
        } else {
            LockBasedStorageManager.h.a(0);
            throw null;
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager.f
    @NotNull
    public final LockBasedStorageManager.l<Object> d(boolean z) {
        return new LockBasedStorageManager.l<>(this.d, false);
    }
}
