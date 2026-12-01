package kotlin.reflect.jvm.internal;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class f2 implements kv1.a {
    public final e2.b a;

    public f2(e2.b bVar) {
        this.a = bVar;
    }

    @Override // kv1.a
    public final Object invoke() {
        e2.b bVar = this.a;
        tv1.n0 getter = bVar.n().i().getGetter();
        return getter == null ? iw1.g.c(bVar.n().i(), rv1.g.a.a) : getter;
    }
}
