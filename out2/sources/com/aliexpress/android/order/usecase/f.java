package com.aliexpress.android.order.usecase;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final com.aliexpress.android.order.repo.d a;

    public f(@NotNull com.aliexpress.android.order.repo.d dVar) {
        this.a = dVar;
    }

    @Nullable
    public final Object a(@NotNull String str, @NotNull String str2, @NotNull SuspendLambda suspendLambda) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-858549713") ? iSurgeon.surgeon$dispatch("-858549713", new Object[]{this, str, str2, suspendLambda}) : this.a.d(str, str2, suspendLambda);
    }
}
