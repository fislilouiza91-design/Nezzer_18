package kotlin.reflect.jvm.internal.impl.builtins.jvm;

import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import tv1.h0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class h implements kv1.a {
    public final JvmBuiltIns a;
    public final LockBasedStorageManager b;

    public h(JvmBuiltIns jvmBuiltIns, LockBasedStorageManager lockBasedStorageManager) {
        this.a = jvmBuiltIns;
        this.b = lockBasedStorageManager;
    }

    @Override // kv1.a
    public final Object invoke() {
        JvmBuiltIns jvmBuiltIns = this.a;
        h0 h0VarL = jvmBuiltIns.l();
        kotlin.jvm.internal.i.e(h0VarL, "getBuiltInsModule(...)");
        return new JvmBuiltInsCustomizer(h0VarL, this.b, new j(jvmBuiltIns));
    }
}
