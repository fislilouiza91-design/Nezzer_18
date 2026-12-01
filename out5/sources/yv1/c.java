package yv1;

import kotlin.reflect.jvm.internal.impl.types.n0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class c implements kv1.a {
    public final zv1.k a;
    public final d b;

    public c(zv1.k kVar, d dVar) {
        this.a = kVar;
        this.b = dVar;
    }

    @Override // kv1.a
    public final Object invoke() {
        n0 n0VarN = this.a.a.o.d.j(this.b.a).n();
        kotlin.jvm.internal.i.e(n0VarN, "getDefaultType(...)");
        return n0VarN;
    }
}
