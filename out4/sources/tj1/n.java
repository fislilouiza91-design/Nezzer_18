package tj1;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class n extends j {
    public final /* synthetic */ s b;

    public n(s sVar) {
        this.b = sVar;
    }

    @Override // tj1.j
    public final void a() {
        synchronized (this.b.f) {
            try {
                if (this.b.k.get() > 0 && this.b.k.decrementAndGet() > 0) {
                    this.b.b.c("Leaving the connection open for other ongoing calls.", new Object[0]);
                    return;
                }
                s sVar = this.b;
                if (sVar.m != null) {
                    sVar.b.c("Unbind from service.", new Object[0]);
                    s sVar2 = this.b;
                    sVar2.a.unbindService(sVar2.l);
                    s sVar3 = this.b;
                    sVar3.g = false;
                    sVar3.m = null;
                    sVar3.l = null;
                }
                this.b.d();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
