package pl1;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class j0 implements Runnable {
    public final /* synthetic */ a a;
    public final /* synthetic */ int b;
    public final /* synthetic */ String c;

    public j0(a aVar, int i, String str) {
        this.a = aVar;
        this.b = i;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        a aVar = this.a;
        if (aVar != null) {
            aVar.onFailure(this.b, this.c);
        }
    }
}
