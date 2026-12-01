package com.google.android.gms.internal.wallet;

import android.os.Bundle;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.p;
import xi1.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
final class zzab extends zzac {
    public final h<Boolean> a;

    public zzab(h<Boolean> hVar) {
        this.a = hVar;
    }

    @Override // com.google.android.gms.internal.wallet.zzac, com.google.android.gms.internal.wallet.zzv
    public final void zza(int i, boolean z, Bundle bundle) {
        p.a(new Status(i), Boolean.valueOf(z), this.a);
    }

    @Override // com.google.android.gms.internal.wallet.zzac, com.google.android.gms.internal.wallet.zzv
    public final void zza(Status status, boolean z, Bundle bundle) {
        p.a(status, Boolean.valueOf(z), this.a);
    }
}
