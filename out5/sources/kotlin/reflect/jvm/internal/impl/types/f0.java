package kotlin.reflect.jvm.internal.impl.types;

import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class f0 implements kv1.l {
    public final e1 a;
    public final List b;

    public f0(e1 e1Var, List list, c1 c1Var, boolean z) {
        this.a = e1Var;
        this.b = list;
    }

    @Override // kv1.l
    public final Object invoke(Object obj) {
        kotlin.reflect.jvm.internal.impl.types.checker.f refiner = (kotlin.reflect.jvm.internal.impl.types.checker.f) obj;
        kotlin.jvm.internal.i.f(refiner, "refiner");
        kotlin.reflect.jvm.internal.impl.descriptors.f fVarB = this.a.b();
        if (fVarB != null) {
            refiner.d(fVarB);
        }
        return null;
    }
}
