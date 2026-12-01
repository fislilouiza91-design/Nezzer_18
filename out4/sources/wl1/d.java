package wl1;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d implements Runnable {
    public final /* synthetic */ g a;
    public final /* synthetic */ e b;

    public d(e eVar, g gVar) {
        this.b = eVar;
        this.a = gVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.b.c) {
            this.b.a.onFailure(this.a.a());
        }
    }
}
