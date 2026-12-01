package kotlin.reflect.jvm.internal.impl.types;

import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class g0 implements kv1.l {
    public final e1 a;
    public final List b;
    public final nw1.j c;

    public g0(List list, c1 c1Var, e1 e1Var, nw1.j jVar, boolean z) {
        this.a = e1Var;
        this.b = list;
        this.c = jVar;
    }

    @Override // kv1.l
    public final Object invoke(Object obj) {
        kotlin.reflect.jvm.internal.impl.types.checker.f kotlinTypeRefiner = (kotlin.reflect.jvm.internal.impl.types.checker.f) obj;
        kotlin.jvm.internal.i.f(kotlinTypeRefiner, "kotlinTypeRefiner");
        kotlin.reflect.jvm.internal.impl.descriptors.f fVarB = this.a.b();
        if (fVarB != null) {
            kotlinTypeRefiner.d(fVarB);
        }
        return null;
    }
}
