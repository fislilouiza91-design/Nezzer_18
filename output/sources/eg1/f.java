package eg1;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f52210a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k f52211b;

    public f(k kVar, long j12) {
        this.f52211b = kVar;
        this.f52210a = j12;
    }

    @Override // java.lang.Runnable
    public final void run() {
        k kVar = this.f52211b;
        if (kVar.f52227g.isFinishing()) {
            return;
        }
        kVar.f52225e = this.f52210a;
    }
}
