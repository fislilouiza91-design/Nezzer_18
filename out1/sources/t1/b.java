package t1;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o1.e.a f15936a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f15937b;

    public b(o1.e.a aVar, int i10) {
        this.f15936a = aVar;
        this.f15937b = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        androidx.core.content.res.a.e eVar = this.f15936a.f14924a;
        if (eVar != null) {
            eVar.lambda$callbackFailAsync$1(this.f15937b);
        }
    }
}
