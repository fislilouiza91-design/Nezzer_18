package pl1;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class i0 implements Runnable {
    public final /* synthetic */ a a;
    public final /* synthetic */ Object b;

    public i0(a aVar, Object obj) {
        this.a = aVar;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        a aVar = this.a;
        if (aVar != null) {
            aVar.onSuccess(this.b);
        }
    }
}
