package com.google.android.gms.common.api.internal;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.Status;
import com.google.errorprone.annotations.ResultIgnorabilityUnspecified;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@KeepForSdk
public final class p {
    @KeepForSdk
    public static <ResultT> void a(@NonNull Status status, @Nullable ResultT resultt, @NonNull xi1.h<ResultT> hVar) {
        if (status.isSuccess()) {
            hVar.b(resultt);
        } else {
            hVar.a(com.google.android.gms.common.internal.a.a(status));
        }
    }

    @ResultIgnorabilityUnspecified
    @KeepForSdk
    public static <ResultT> boolean b(@NonNull Status status, @Nullable ResultT resultt, @NonNull xi1.h<ResultT> hVar) {
        return status.isSuccess() ? hVar.d(resultt) : hVar.c(com.google.android.gms.common.internal.a.a(status));
    }
}
