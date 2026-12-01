package kotlin.reflect.jvm.internal.impl.builtins.jvm;

import kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt;
import kotlin.reflect.jvm.internal.impl.descriptors.c0;
import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import tv1.h0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class k implements kv1.a {
    public final JvmBuiltInsCustomizer a;
    public final LockBasedStorageManager b;

    public k(JvmBuiltInsCustomizer jvmBuiltInsCustomizer, LockBasedStorageManager lockBasedStorageManager) {
        this.a = jvmBuiltInsCustomizer;
        this.b = lockBasedStorageManager;
    }

    @Override // kv1.a
    public final Object invoke() {
        JvmBuiltInsCustomizer jvmBuiltInsCustomizer = this.a;
        h0 h0Var = jvmBuiltInsCustomizer.g().a;
        g.d.getClass();
        return FindClassInModuleKt.c(h0Var, g.h, new c0(this.b, jvmBuiltInsCustomizer.g().a)).n();
    }
}
