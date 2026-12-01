package wl1;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c<TResult> implements vl1.b<TResult> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final vl1.c<TResult> f72212a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a.ExecutorC1044a f72213b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f72214c = new Object();

    public c(a.ExecutorC1044a executorC1044a, vl1.c cVar) {
        this.f72212a = cVar;
        this.f72213b = executorC1044a;
    }

    @Override // vl1.b
    public final void a(g gVar) {
        this.f72213b.execute(new b(this, gVar));
    }
}
