package com.google.android.gms.internal.wallet;

import android.os.Bundle;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.wallet.PaymentData;
import xi1.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
final class zzad extends zzac {
    public final h<PaymentData> a;

    public zzad(h<PaymentData> hVar) {
        this.a = hVar;
    }

    @Override // com.google.android.gms.internal.wallet.zzac, com.google.android.gms.internal.wallet.zzv
    public final void zza(Status status, PaymentData paymentData, Bundle bundle) {
        int i = com.google.android.gms.wallet.c.c;
        boolean zIsSuccess = status.isSuccess();
        h<PaymentData> hVar = this.a;
        if (zIsSuccess) {
            hVar.b(paymentData);
        } else {
            hVar.a(com.google.android.gms.common.internal.a.a(status));
        }
    }
}
