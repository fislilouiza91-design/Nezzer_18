package kotlin.reflect.jvm.internal.impl.types;

import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class k0 extends t1 {

    @NotNull
    public final LockBasedStorageManager b;

    @NotNull
    public final kv1.a<e0> c;

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.storage.i<e0> d;

    public k0(@NotNull LockBasedStorageManager storageManager, @NotNull kv1.a aVar) {
        kotlin.jvm.internal.i.f(storageManager, "storageManager");
        this.b = storageManager;
        this.c = aVar;
        this.d = new LockBasedStorageManager.h(storageManager, aVar);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.e0
    /* JADX INFO: renamed from: H0 */
    public final e0 K0(kotlin.reflect.jvm.internal.impl.types.checker.f kotlinTypeRefiner) {
        kotlin.jvm.internal.i.f(kotlinTypeRefiner, "kotlinTypeRefiner");
        return new k0(this.b, new j0(kotlinTypeRefiner, this));
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.t1
    @NotNull
    public final e0 J0() {
        return this.d.invoke();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.t1
    public final boolean K0() {
        return ((LockBasedStorageManager.f) this.d).b();
    }
}
