package xi1;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class t implements Runnable {
    public final /* synthetic */ g a;
    public final /* synthetic */ u b;

    public t(u uVar, g gVar) {
        this.b = uVar;
        this.a = gVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.b.b) {
            try {
                e eVar = this.b.c;
                if (eVar != null) {
                    eVar.onSuccess(this.a.k());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
