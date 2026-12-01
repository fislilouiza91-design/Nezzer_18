package tj1;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class q extends j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ r f69376b;

    public q(r rVar) {
        this.f69376b = rVar;
    }

    @Override // tj1.j
    public final void a() {
        s sVar = this.f69376b.f69377a;
        sVar.f69380b.c("unlinkToDeath", new Object[0]);
        sVar.f69391m.asBinder().unlinkToDeath(sVar.f69388j, 0);
        sVar.f69391m = null;
        sVar.f69385g = false;
    }
}
