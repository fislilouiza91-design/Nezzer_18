package com.google.android.play.core.splitinstall.internal;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d extends a1 {
    public final /* synthetic */ e b;

    public d(e eVar) {
        this.b = eVar;
    }

    @Override // com.google.android.play.core.splitinstall.internal.a1
    public final void a() {
        f fVar = this.b.a;
        fVar.b.d("unlinkToDeath", new Object[0]);
        fVar.m.asBinder().unlinkToDeath(fVar.j, 0);
        fVar.m = null;
        fVar.g = false;
    }
}
