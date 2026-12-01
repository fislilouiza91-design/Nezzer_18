package com.google.android.play.core.splitinstall.internal;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class e1 extends a1 {
    public final /* synthetic */ f b;

    public e1(f fVar) {
        this.b = fVar;
    }

    @Override // com.google.android.play.core.splitinstall.internal.a1
    public final void a() {
        synchronized (this.b.f) {
            try {
                if (this.b.k.get() > 0 && this.b.k.decrementAndGet() > 0) {
                    this.b.b.d("Leaving the connection open for other ongoing calls.", new Object[0]);
                    return;
                }
                f fVar = this.b;
                if (fVar.m != null) {
                    fVar.b.d("Unbind from service.", new Object[0]);
                    f fVar2 = this.b;
                    fVar2.a.unbindService(fVar2.l);
                    f fVar3 = this.b;
                    fVar3.g = false;
                    fVar3.m = null;
                    fVar3.l = null;
                }
                this.b.e();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
