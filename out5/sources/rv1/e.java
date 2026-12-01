package rv1;

import kotlin.reflect.jvm.internal.impl.descriptors.z;
import kotlin.reflect.jvm.internal.impl.types.Variance;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class e implements kv1.l {
    public final qv1.l a;

    public e(qv1.l lVar) {
        this.a = lVar;
    }

    @Override // kv1.l
    public final Object invoke(Object obj) {
        z module = (z) obj;
        kotlin.jvm.internal.i.f(module, "module");
        return module.j().i(Variance.INVARIANT, this.a.u());
    }
}
