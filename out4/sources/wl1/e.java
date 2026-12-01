package wl1;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class e<TResult> implements vl1.b<TResult> {
    public final vl1.d a;
    public final a.ExecutorC0139a b;
    public final Object c = new Object();

    public e(a.ExecutorC0139a executorC0139a, vl1.d dVar) {
        this.a = dVar;
        this.b = executorC0139a;
    }

    @Override // vl1.b
    public final void a(g gVar) {
        if (gVar.d()) {
            return;
        }
        this.b.execute(new d(this, gVar));
    }
}
