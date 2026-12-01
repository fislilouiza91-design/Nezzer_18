package com.google.android.gms.common.api.internal;

import android.app.Activity;
import android.content.Intent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@KeepForSdk
public interface i {
    @Nullable
    @KeepForSdk
    Activity M1();

    @Nullable
    @KeepForSdk
    LifecycleCallback W(@NonNull Class cls, @NonNull String str);

    @KeepForSdk
    void startActivityForResult(@NonNull Intent intent, int i12);

    @KeepForSdk
    void v(@NonNull String str, @NonNull LifecycleCallback lifecycleCallback);
}
