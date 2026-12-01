package com.google.android.gms.common;

import android.content.Intent;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class GooglePlayServicesRepairableException extends UserRecoverableException {
    private final int zza;

    public GooglePlayServicesRepairableException(int i12, @NonNull String str, @NonNull Intent intent) {
        super(str, intent);
        this.zza = i12;
    }

    public int getConnectionStatusCode() {
        return this.zza;
    }
}
