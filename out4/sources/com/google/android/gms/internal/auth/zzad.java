package com.google.android.gms.internal.auth;

import android.accounts.Account;
import androidx.annotation.Nullable;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
final class zzad extends zzah {
    final /* synthetic */ b zza;

    public zzad(b bVar) {
    }

    @Override // com.google.android.gms.internal.auth.zzah, com.google.android.gms.auth.account.zzb
    public final void zzb(@Nullable Account account) {
        if (account != null) {
            Status status = Status.RESULT_SUCCESS_CACHE;
        } else {
            int i = e.a;
        }
        throw null;
    }
}
