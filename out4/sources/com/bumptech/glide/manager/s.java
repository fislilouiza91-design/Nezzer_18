package com.bumptech.glide.manager;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class s implements Runnable {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ q.d.a b;

    public s(q.d.a aVar, boolean z) {
        this.b = aVar;
        this.a = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        q.d.a aVar = this.b;
        aVar.getClass();
        uf1.m.a();
        q.d dVar = q.d.this;
        boolean z = dVar.a;
        boolean z2 = this.a;
        dVar.a = z2;
        if (z != z2) {
            dVar.b.a(z2);
        }
    }
}
