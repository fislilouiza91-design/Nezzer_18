package kotlin.reflect.jvm.internal.impl.renderer;

import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.e0;
import kotlin.reflect.jvm.internal.impl.types.i1;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class p implements kv1.l {
    public final s a;

    public p(s sVar) {
        this.a = sVar;
    }

    @Override // kv1.l
    public final Object invoke(Object obj) {
        i1 it = (i1) obj;
        kotlin.jvm.internal.i.f(it, "it");
        if (it.a()) {
            return "*";
        }
        e0 type = it.getType();
        kotlin.jvm.internal.i.e(type, "getType(...)");
        String strY = this.a.Y(type);
        if (it.b() == Variance.INVARIANT) {
            return strY;
        }
        return it.b() + ' ' + strY;
    }
}
