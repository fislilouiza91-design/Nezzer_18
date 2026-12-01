package wl1;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c<TResult> implements vl1.b<TResult> {
    public final vl1.c<TResult> a;
    public final a.ExecutorC0139a b;
    public final Object c = new Object();

    public c(a.ExecutorC0139a executorC0139a, vl1.c cVar) {
        this.a = cVar;
        this.b = executorC0139a;
    }

    @Override // vl1.b
    public final void a(g gVar) {
        this.b.execute(new b(this, gVar));
    }
}
