package com.google.android.gms.common.internal;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@KeepForSdk
public final class h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public static h f43453b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final RootTelemetryConfiguration f43454c = new RootTelemetryConfiguration(0, false, false, 0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public RootTelemetryConfiguration f43455a;

    @NonNull
    @KeepForSdk
    public static synchronized h a() {
        try {
            if (f43453b == null) {
                f43453b = new h();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f43453b;
    }
}
