package com.google.android.gms.common.api.internal;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class y implements c.a {
    public final /* synthetic */ g a;

    public y(g gVar) {
        this.a = gVar;
    }

    @Override // com.google.android.gms.common.api.internal.c.a
    public final void a(boolean z) {
        mi1.e eVar = this.a.n;
        eVar.sendMessage(eVar.obtainMessage(1, Boolean.valueOf(z)));
    }
}
