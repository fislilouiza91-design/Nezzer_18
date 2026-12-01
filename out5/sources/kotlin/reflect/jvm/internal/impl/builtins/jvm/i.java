package kotlin.reflect.jvm.internal.impl.builtins.jvm;

import tv1.h0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class i implements kv1.a {
    public final h0 a;

    public i(h0 h0Var) {
        this.a = h0Var;
    }

    @Override // kv1.a
    public final Object invoke() {
        return new JvmBuiltIns.a(this.a);
    }
}
