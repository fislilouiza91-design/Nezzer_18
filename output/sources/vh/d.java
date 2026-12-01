package vh;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f71513a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ hj.a f71514b;

    public d(e eVar, f fVar, hj.a aVar) {
        this.f71513a = fVar;
        this.f71514b = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        e.a(this.f71513a, this.f71514b);
    }
}
