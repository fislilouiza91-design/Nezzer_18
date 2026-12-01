package com.google.android.play.core.splitinstall;

import androidx.annotation.Nullable;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public enum zzo implements x {
    INSTANCE;

    private static final AtomicReference zzb = new AtomicReference(null);

    @Override // com.google.android.play.core.splitinstall.x
    @Nullable
    public final y zza() {
        return (y) zzb.get();
    }

    public final void zzb(y yVar) {
        zzb.set(yVar);
    }
}
