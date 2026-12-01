package com.google.android.gms.internal.auth;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.IStatusCallback;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
final class zzx extends IStatusCallback.Stub {
    final /* synthetic */ xi1.h zza;

    public zzx(a aVar, xi1.h hVar) {
        this.zza = hVar;
    }

    @Override // com.google.android.gms.common.api.internal.IStatusCallback
    public final void onResult(Status status) {
        a.c(status, null, this.zza);
    }
}
