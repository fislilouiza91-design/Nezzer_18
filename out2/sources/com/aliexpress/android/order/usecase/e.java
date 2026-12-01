package com.aliexpress.android.order.usecase;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x70.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final com.aliexpress.android.order.repo.d a;

    public e(@NotNull com.aliexpress.android.order.repo.d dVar) {
        this.a = dVar;
    }

    @Nullable
    public final Object a(@NotNull h hVar, @NotNull SuspendLambda suspendLambda) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1008337671") ? iSurgeon.surgeon$dispatch("-1008337671", new Object[]{this, hVar, suspendLambda}) : this.a.e(hVar, suspendLambda);
    }
}
