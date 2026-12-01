package mtopsdk.network.impl;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class k implements Runnable {
    public final /* synthetic */ g a;

    public k(g gVar) {
        this.a = gVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        by1.f fVar = new by1.f();
        g gVar = this.a;
        fVar.c = gVar.C;
        fVar.a = gVar.a.get();
        fVar.b = gVar.b.get();
        cy1.c.a aVar = new cy1.c.a();
        aVar.a = gVar.D.a;
        aVar.b = -9;
        aVar.c = -9;
        aVar.e = gVar.z;
        aVar.h = new byte[0];
        aVar.i = fVar;
        gVar.E.a(aVar.a());
    }
}
