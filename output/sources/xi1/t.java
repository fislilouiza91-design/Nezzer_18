package xi1;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class t implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g f73090a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ u f73091b;

    public t(u uVar, g gVar) {
        this.f73091b = uVar;
        this.f73090a = gVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f73091b.f73093b) {
            try {
                e eVar = this.f73091b.f73094c;
                if (eVar != null) {
                    eVar.onSuccess(this.f73090a.k());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
