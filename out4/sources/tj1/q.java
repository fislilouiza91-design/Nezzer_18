package tj1;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class q extends j {
    public final /* synthetic */ r b;

    public q(r rVar) {
        this.b = rVar;
    }

    @Override // tj1.j
    public final void a() {
        s sVar = this.b.a;
        sVar.b.c("unlinkToDeath", new Object[0]);
        sVar.m.asBinder().unlinkToDeath(sVar.j, 0);
        sVar.m = null;
        sVar.g = false;
    }
}
