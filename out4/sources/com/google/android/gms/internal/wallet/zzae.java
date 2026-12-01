package com.google.android.gms.internal.wallet;

import android.app.PendingIntent;
import android.os.Bundle;
import com.google.android.gms.common.api.Status;
import xi1.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
final class zzae extends zzac {
    public final h<com.google.android.gms.wallet.b> a;

    public zzae(h<com.google.android.gms.wallet.b> hVar) {
        this.a = hVar;
    }

    @Override // com.google.android.gms.internal.wallet.zzac, com.google.android.gms.internal.wallet.zzv
    public final void zza(int i, Bundle bundle) {
        PendingIntent pendingIntent = (PendingIntent) bundle.getParcelable("com.google.android.gms.wallet.EXTRA_PENDING_INTENT");
        Status status = (pendingIntent == null || i != 6) ? new Status(i) : new Status(i, "Need to resolve PendingIntent", pendingIntent);
        com.google.android.gms.wallet.b bVar = new com.google.android.gms.wallet.b();
        int i2 = com.google.android.gms.wallet.c.c;
        boolean zIsSuccess = status.isSuccess();
        h<com.google.android.gms.wallet.b> hVar = this.a;
        if (zIsSuccess) {
            hVar.b(bVar);
        } else {
            hVar.a(com.google.android.gms.common.internal.a.a(status));
        }
    }
}
