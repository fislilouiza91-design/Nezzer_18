package eg1;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class g implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f52212a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k f52213b;

    public g(k kVar, long j12) {
        this.f52213b = kVar;
        this.f52212a = j12;
    }

    @Override // java.lang.Runnable
    public final void run() {
        k kVar = this.f52213b;
        if (kVar.f52227g.isFinishing()) {
            return;
        }
        long j12 = this.f52212a - kVar.f52225e;
        kVar.f52225e = j12;
        kVar.f52221a.put("total", Double.valueOf(j12));
    }
}
