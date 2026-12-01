package zv1;

import cw1.t;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.w;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class i implements kv1.a {
    public final j a;
    public final t b;

    public i(j jVar, t tVar) {
        this.a = jVar;
        this.b = tVar;
    }

    @Override // kv1.a
    public final Object invoke() {
        return new w(this.a.a, this.b);
    }
}
