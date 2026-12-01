package com.google.android.gms.common.internal;

import androidx.annotation.NonNull;
import com.google.android.gms.common.ConnectionResult;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class s implements b.InterfaceC0025b {
    public final /* synthetic */ com.google.android.gms.common.api.internal.l a;

    public s(com.google.android.gms.common.api.internal.l lVar) {
        this.a = lVar;
    }

    @Override // com.google.android.gms.common.internal.b.InterfaceC0025b
    public final void onConnectionFailed(@NonNull ConnectionResult connectionResult) {
        this.a.onConnectionFailed(connectionResult);
    }
}
