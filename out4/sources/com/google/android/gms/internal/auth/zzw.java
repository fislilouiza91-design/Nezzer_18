package com.google.android.gms.internal.auth;

import android.os.Bundle;
import androidx.annotation.Nullable;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
final class zzw extends zzn {
    final /* synthetic */ xi1.h zza;

    public zzw(a aVar, xi1.h hVar) {
        this.zza = hVar;
    }

    @Override // com.google.android.gms.internal.auth.zzo
    public final void zzb(Status status, @Nullable Bundle bundle) {
        a.c(status, bundle, this.zza);
    }
}
