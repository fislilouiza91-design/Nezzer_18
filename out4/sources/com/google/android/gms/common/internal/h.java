package com.google.android.gms.common.internal;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@KeepForSdk
public final class h {

    @Nullable
    public static h b;
    public static final RootTelemetryConfiguration c = new RootTelemetryConfiguration(0, false, false, 0, 0);

    @Nullable
    public RootTelemetryConfiguration a;

    @NonNull
    @KeepForSdk
    public static synchronized h a() {
        try {
            if (b == null) {
                b = new h();
            }
        } catch (Throwable th) {
            throw th;
        }
        return b;
    }
}
