package com.aliexpress.module.smart.sku.anc.bottombarV2.galaxybottom;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class l<T> implements androidx.p004lifecycle.f0<T> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l f37402a = new l();

    @Override // androidx.p004lifecycle.f0
    public final void onChanged(@Nullable T t7) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2026855667")) {
            iSurgeon.surgeon$dispatch("-2026855667", new Object[]{this, t7});
        }
    }
}
