package com.google.android.play.core.splitinstall.internal;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d extends a1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e f46237b;

    public d(e eVar) {
        this.f46237b = eVar;
    }

    @Override // com.google.android.play.core.splitinstall.internal.a1
    public final void a() {
        f fVar = this.f46237b.f46242a;
        fVar.f46251b.d("unlinkToDeath", new Object[0]);
        fVar.f46262m.asBinder().unlinkToDeath(fVar.f46259j, 0);
        fVar.f46262m = null;
        fVar.f46256g = false;
    }
}
