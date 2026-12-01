package eg1;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class h implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f52214a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k f52215b;

    public h(k kVar, long j12) {
        this.f52215b = kVar;
        this.f52214a = j12;
    }

    @Override // java.lang.Runnable
    public final void run() {
        k kVar = this.f52215b;
        if (kVar.f52227g.isFinishing()) {
            return;
        }
        kVar.f52226f = this.f52214a;
    }
}
