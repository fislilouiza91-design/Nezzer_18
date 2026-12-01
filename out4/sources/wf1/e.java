package wf1;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class e implements Runnable {
    public final /* synthetic */ b a;
    public final /* synthetic */ Object b;

    public e(b bVar, Object obj) {
        this.a = bVar;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        b bVar = this.a;
        Object obj = this.b;
        bVar.b = obj;
        eg1.c.a aVar = bVar.i;
        if (aVar != null) {
            aVar.a(obj);
        }
    }
}
