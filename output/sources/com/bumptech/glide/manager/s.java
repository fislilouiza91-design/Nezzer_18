package com.bumptech.glide.manager;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class s implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f41828a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ q.d.a f41829b;

    public s(q.d.a aVar, boolean z12) {
        this.f41829b = aVar;
        this.f41828a = z12;
    }

    @Override // java.lang.Runnable
    public final void run() {
        q.d.a aVar = this.f41829b;
        aVar.getClass();
        uf1.m.a();
        q.d dVar = q.d.this;
        boolean z12 = dVar.f41813a;
        boolean z13 = this.f41828a;
        dVar.f41813a = z13;
        if (z12 != z13) {
            dVar.f41814b.a(z13);
        }
    }
}
