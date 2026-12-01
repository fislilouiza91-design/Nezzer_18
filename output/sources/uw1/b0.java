package uw1;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b0 implements kv1.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c0 f71056a;

    public b0(c0 c0Var) {
        this.f71056a = c0Var;
    }

    @Override // kv1.l
    public final Object invoke(Object obj) {
        String it = (String) obj;
        kotlin.jvm.internal.i.f(it, "it");
        return Integer.valueOf(this.f71056a.f71058b.getAndIncrement());
    }
}
