package tj1;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class n extends j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ s f69373b;

    public n(s sVar) {
        this.f69373b = sVar;
    }

    @Override // tj1.j
    public final void a() {
        synchronized (this.f69373b.f69384f) {
            try {
                if (this.f69373b.f69389k.get() > 0 && this.f69373b.f69389k.decrementAndGet() > 0) {
                    this.f69373b.f69380b.c("Leaving the connection open for other ongoing calls.", new Object[0]);
                    return;
                }
                s sVar = this.f69373b;
                if (sVar.f69391m != null) {
                    sVar.f69380b.c("Unbind from service.", new Object[0]);
                    s sVar2 = this.f69373b;
                    sVar2.f69379a.unbindService(sVar2.f69390l);
                    s sVar3 = this.f69373b;
                    sVar3.f69385g = false;
                    sVar3.f69391m = null;
                    sVar3.f69390l = null;
                }
                this.f69373b.d();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
