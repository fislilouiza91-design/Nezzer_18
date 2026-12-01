package kotlin.reflect.jvm.internal.impl.types;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class m1 extends l1 {
    public final /* synthetic */ l1 b;

    public m1(l1 l1Var) {
        this.b = l1Var;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.l1
    public final rv1.g c(rv1.g annotations) {
        kotlin.jvm.internal.i.f(annotations, "annotations");
        return this.b.c(annotations);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.l1
    public final i1 d(e0 e0Var) {
        return this.b.d(e0Var);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.l1
    public final boolean e() {
        return this.b.e();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.l1
    public final e0 f(e0 topLevelType, Variance position) {
        kotlin.jvm.internal.i.f(topLevelType, "topLevelType");
        kotlin.jvm.internal.i.f(position, "position");
        return this.b.f(topLevelType, position);
    }
}
