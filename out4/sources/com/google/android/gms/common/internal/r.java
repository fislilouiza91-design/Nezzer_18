package com.google.android.gms.common.internal;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class r implements b.a {
    public final /* synthetic */ com.google.android.gms.common.api.internal.f a;

    public r(com.google.android.gms.common.api.internal.f fVar) {
        this.a = fVar;
    }

    @Override // com.google.android.gms.common.internal.b.a
    public final void onConnected() {
        this.a.onConnected(null);
    }

    @Override // com.google.android.gms.common.internal.b.a
    public final void onConnectionSuspended(int i) {
        this.a.onConnectionSuspended(i);
    }
}
