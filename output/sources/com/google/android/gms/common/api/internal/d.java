package com.google.android.gms.common.api.internal;

import android.os.RemoteException;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.a.b;
import com.google.android.gms.common.api.j;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@KeepForSdk
public abstract class d<R extends com.google.android.gms.common.api.j, A extends com.google.android.gms.common.api.a.b> extends BasePendingResult<R> implements e<R> {
    @KeepForSdk
    public abstract void i(@NonNull A a12) throws RemoteException;

    @KeepForSdk
    public final void j(@NonNull Status status) {
        com.google.android.gms.common.internal.g.a("Failed result must not be success", !status.isSuccess());
        a(c(status));
    }
}
