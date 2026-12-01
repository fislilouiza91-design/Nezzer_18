package kotlin.reflect.jvm.internal;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class d2 implements kv1.a {
    public final e2 a;

    public d2(e2 e2Var) {
        this.a = e2Var;
    }

    @Override // kv1.a
    public final Object invoke() {
        e2 e2Var = this.a;
        return e2Var.g.findPropertyDescriptor(e2Var.h, e2Var.i);
    }
}
