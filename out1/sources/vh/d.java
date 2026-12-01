package vh;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f16685a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ hj.a f16686b;

    public d(e eVar, f fVar, hj.a aVar) {
        this.f16685a = fVar;
        this.f16686b = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        e.a(this.f16685a, this.f16686b);
    }
}
