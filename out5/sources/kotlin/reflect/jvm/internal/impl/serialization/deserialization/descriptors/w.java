package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import kotlin.collections.o0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class w implements kv1.a {
    public final t.b a;
    public final t b;

    public w(t.b bVar, t tVar) {
        this.a = bVar;
        this.b = tVar;
    }

    @Override // kv1.a
    public final Object invoke() {
        return o0.c(this.a.b.keySet(), this.b.p());
    }
}
