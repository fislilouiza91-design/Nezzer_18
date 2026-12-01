package iz1;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b implements Runnable {
    public final /* synthetic */ boolean a;

    public b(boolean z) {
        this.a = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        for (a.b bVar : a.e) {
            try {
                if (this.a) {
                    bVar.foreground();
                } else {
                    bVar.background();
                }
            } catch (Exception unused) {
            }
        }
    }
}
