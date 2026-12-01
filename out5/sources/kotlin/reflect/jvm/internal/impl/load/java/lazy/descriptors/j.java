package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class j implements kv1.a {
    public final m a;

    public j(m mVar) {
        this.a = mVar;
    }

    @Override // kv1.a
    public final Object invoke() {
        m mVar = this.a;
        if (DescriptorUtilsKt.f(mVar) != null) {
            mVar.g.a.w.getClass();
        }
        return null;
    }
}
