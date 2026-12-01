package com.google.android.gms.internal.auth;

import androidx.annotation.Nullable;
import com.google.android.gms.auth.AccountChangeEventsResponse;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
final class zzz extends zzl {
    final /* synthetic */ xi1.h zza;

    public zzz(a aVar, xi1.h hVar) {
        this.zza = hVar;
    }

    @Override // com.google.android.gms.internal.auth.zzm
    public final void zzb(Status status, @Nullable AccountChangeEventsResponse accountChangeEventsResponse) {
        a.c(status, accountChangeEventsResponse, this.zza);
    }
}
