package tj1;

import xi1.b0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class m extends j {
    public final /* synthetic */ xi1.h b;
    public final /* synthetic */ j c;
    public final /* synthetic */ s d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(s sVar, xi1.h hVar, xi1.h hVar2, j jVar) {
        super(hVar);
        this.d = sVar;
        this.b = hVar2;
        this.c = jVar;
    }

    @Override // tj1.j
    public final void a() {
        synchronized (this.d.f) {
            try {
                s sVar = this.d;
                xi1.h hVar = this.b;
                sVar.e.add(hVar);
                b0 b0Var = hVar.a;
                k kVar = new k();
                kVar.a = sVar;
                kVar.b = hVar;
                b0Var.c(kVar);
                if (this.d.k.getAndIncrement() > 0) {
                    this.d.b.c("Already connected to the service.", new Object[0]);
                }
                s.b(this.d, this.c);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
