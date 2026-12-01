package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import kotlin.reflect.jvm.internal.impl.descriptors.c1;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class l implements kv1.a {
    public final m a;

    public l(m mVar) {
        this.a = mVar;
    }

    @Override // kv1.a
    public final Object invoke() {
        return c1.b(this.a);
    }
}
