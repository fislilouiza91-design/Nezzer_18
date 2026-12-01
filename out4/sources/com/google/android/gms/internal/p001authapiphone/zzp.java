package com.google.android.gms.internal.p001authapiphone;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.p;
import xi1.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
final class zzp extends zzd {
    final /* synthetic */ h zza;

    public zzp(d dVar, h hVar) {
        this.zza = hVar;
    }

    @Override // com.google.android.gms.internal.p001authapiphone.zze
    public final void zzb(Status status, int i) {
        p.a(status, Integer.valueOf(i), this.zza);
    }
}
