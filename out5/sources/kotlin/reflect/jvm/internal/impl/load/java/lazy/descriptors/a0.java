package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class a0 implements kv1.a {
    public final h0 a;
    public final cw1.n b;
    public final Ref$ObjectRef c;

    public a0(h0 h0Var, cw1.n nVar, Ref$ObjectRef ref$ObjectRef) {
        this.a = h0Var;
        this.b = nVar;
        this.c = ref$ObjectRef;
    }

    @Override // kv1.a
    public final Object invoke() {
        h0 h0Var = this.a;
        LockBasedStorageManager lockBasedStorageManager = h0Var.b.a.a;
        b0 b0Var = new b0(h0Var, this.b, this.c);
        lockBasedStorageManager.getClass();
        return new LockBasedStorageManager.f(lockBasedStorageManager, b0Var);
    }
}
