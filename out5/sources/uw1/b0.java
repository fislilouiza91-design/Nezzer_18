package uw1;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b0 implements kv1.l {
    public final c0 a;

    public b0(c0 c0Var) {
        this.a = c0Var;
    }

    @Override // kv1.l
    public final Object invoke(Object obj) {
        String it = (String) obj;
        kotlin.jvm.internal.i.f(it, "it");
        return Integer.valueOf(this.a.b.getAndIncrement());
    }
}
