package com.google.android.play.core.splitinstall.internal;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d1 extends a1 {
    public final /* synthetic */ xi1.h b;
    public final /* synthetic */ a1 c;
    public final /* synthetic */ f d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(f fVar, xi1.h hVar, xi1.h hVar2, a1 a1Var) {
        super(hVar);
        this.d = fVar;
        this.b = hVar2;
        this.c = a1Var;
    }

    @Override // com.google.android.play.core.splitinstall.internal.a1
    public final void a() {
        synchronized (this.d.f) {
            try {
                f fVar = this.d;
                xi1.h hVar = this.b;
                fVar.e.add(hVar);
                hVar.a.c(new b1(fVar, hVar));
                if (this.d.k.getAndIncrement() > 0) {
                    this.d.b.d("Already connected to the service.", new Object[0]);
                }
                f.b(this.d, this.c);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
