package kotlin.reflect.jvm.internal;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class a1 implements kv1.a {
    public final d1 a;
    public final String b;

    public a1(d1 d1Var, String str) {
        this.a = d1Var;
        this.b = str;
    }

    @Override // kv1.a
    public final Object invoke() {
        d1 d1Var = this.a;
        return d1Var.g.findFunctionDescriptor(this.b, d1Var.h);
    }
}
