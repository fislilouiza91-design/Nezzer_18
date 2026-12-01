package com.google.android.play.core.splitinstall.internal;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class e1 extends a1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f f46248b;

    public e1(f fVar) {
        this.f46248b = fVar;
    }

    @Override // com.google.android.play.core.splitinstall.internal.a1
    public final void a() {
        synchronized (this.f46248b.f46255f) {
            try {
                if (this.f46248b.f46260k.get() > 0 && this.f46248b.f46260k.decrementAndGet() > 0) {
                    this.f46248b.f46251b.d("Leaving the connection open for other ongoing calls.", new Object[0]);
                    return;
                }
                f fVar = this.f46248b;
                if (fVar.f46262m != null) {
                    fVar.f46251b.d("Unbind from service.", new Object[0]);
                    f fVar2 = this.f46248b;
                    fVar2.f46250a.unbindService(fVar2.f46261l);
                    f fVar3 = this.f46248b;
                    fVar3.f46256g = false;
                    fVar3.f46262m = null;
                    fVar3.f46261l = null;
                }
                this.f46248b.e();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
