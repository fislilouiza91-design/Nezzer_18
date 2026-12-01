package eg1;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class h implements Runnable {
    public final /* synthetic */ long a;
    public final /* synthetic */ k b;

    public h(k kVar, long j) {
        this.b = kVar;
        this.a = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        k kVar = this.b;
        if (kVar.g.isFinishing()) {
            return;
        }
        kVar.f = this.a;
    }
}
