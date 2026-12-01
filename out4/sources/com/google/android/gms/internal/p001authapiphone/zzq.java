package com.google.android.gms.internal.p001authapiphone;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.p;
import xi1.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
final class zzq extends zzf {
    final /* synthetic */ h zza;

    public zzq(d dVar, h hVar) {
        this.zza = hVar;
    }

    @Override // com.google.android.gms.internal.p001authapiphone.zzg
    public final void zzb(Status status, boolean z) {
        p.a(status, Boolean.valueOf(z), this.zza);
    }
}
