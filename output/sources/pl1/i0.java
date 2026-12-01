package pl1;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class i0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a f65818a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f65819b;

    public i0(a aVar, Object obj) {
        this.f65818a = aVar;
        this.f65819b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        a aVar = this.f65818a;
        if (aVar != null) {
            aVar.onSuccess(this.f65819b);
        }
    }
}
