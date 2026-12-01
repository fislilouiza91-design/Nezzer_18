package tj1;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final /* synthetic */ class k implements xi1.c {
    public Object a;
    public Object b;

    @Override // xi1.c
    public void a(xi1.g gVar) {
        s sVar = (s) this.a;
        xi1.h hVar = (xi1.h) this.b;
        synchronized (sVar.f) {
            sVar.e.remove(hVar);
        }
    }
}
