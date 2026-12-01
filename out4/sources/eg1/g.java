package eg1;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class g implements Runnable {
    public final /* synthetic */ long a;
    public final /* synthetic */ k b;

    public g(k kVar, long j) {
        this.b = kVar;
        this.a = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        k kVar = this.b;
        if (kVar.g.isFinishing()) {
            return;
        }
        long j = this.a - kVar.e;
        kVar.e = j;
        kVar.a.put("total", Double.valueOf(j));
    }
}
