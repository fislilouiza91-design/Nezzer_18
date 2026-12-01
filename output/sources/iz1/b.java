package iz1;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f56727a;

    public b(boolean z12) {
        this.f56727a = z12;
    }

    @Override // java.lang.Runnable
    public final void run() {
        for (a.b bVar : a.f56724e) {
            try {
                if (this.f56727a) {
                    bVar.foreground();
                } else {
                    bVar.background();
                }
            } catch (Exception unused) {
            }
        }
    }
}
