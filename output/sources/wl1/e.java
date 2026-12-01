package wl1;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class e<TResult> implements vl1.b<TResult> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final vl1.d f72217a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a.ExecutorC1044a f72218b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f72219c = new Object();

    public e(a.ExecutorC1044a executorC1044a, vl1.d dVar) {
        this.f72217a = dVar;
        this.f72218b = executorC1044a;
    }

    @Override // vl1.b
    public final void a(g gVar) {
        if (gVar.d()) {
            return;
        }
        this.f72218b.execute(new d(this, gVar));
    }
}
