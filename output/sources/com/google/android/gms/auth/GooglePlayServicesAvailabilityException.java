package com.google.android.gms.auth;

import android.content.Intent;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class GooglePlayServicesAvailabilityException extends UserRecoverableAuthException {
    private final int zza;

    public GooglePlayServicesAvailabilityException(int i12, @Nullable String str, @Nullable Intent intent) {
        super(str, intent);
        this.zza = i12;
    }

    public int getConnectionStatusCode() {
        return this.zza;
    }
}
