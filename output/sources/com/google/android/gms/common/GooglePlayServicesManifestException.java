package com.google.android.gms.common;

import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepName;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@KeepName
public class GooglePlayServicesManifestException extends IllegalStateException {
    private final int zza;

    public GooglePlayServicesManifestException(int i12, @NonNull String str) {
        super(str);
        this.zza = i12;
    }

    public int getActualVersion() {
        return this.zza;
    }

    public int getExpectedVersion() {
        return i.f43395a;
    }
}
