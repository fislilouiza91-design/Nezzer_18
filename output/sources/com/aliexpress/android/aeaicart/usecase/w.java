package com.aliexpress.android.aeaicart.usecase;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.task.task.BusinessResult;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class w implements b61.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ProductAHEFloorUseCase$RealDialogDispatcher$showPriceReductionDialog$1$onConfirm$1 f17227a;

    public w(ProductAHEFloorUseCase$RealDialogDispatcher$showPriceReductionDialog$1$onConfirm$1 productAHEFloorUseCase$RealDialogDispatcher$showPriceReductionDialog$1$onConfirm$1) {
        this.f17227a = productAHEFloorUseCase$RealDialogDispatcher$showPriceReductionDialog$1$onConfirm$1;
    }

    @Override // b61.b
    public final void onBusinessResult(@Nullable BusinessResult businessResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-490483030")) {
            iSurgeon.surgeon$dispatch("-490483030", new Object[]{this, businessResult});
        } else {
            invoke();
        }
    }
}
