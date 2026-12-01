package com.aliexpress.android.aesearch.recommend.module.waterfall;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.floor.product.repo.CardModalFeedbackRepoImpl;
import com.aliexpress.android.aesearch.common.floor.product.usecase.P4PUseCase;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class j {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final j a = new j();

    @NotNull
    public final cy.a a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-469793224") ? (cy.a) iSurgeon.surgeon$dispatch("-469793224", new Object[]{this}) : new cy.a(new CardModalFeedbackRepoImpl());
    }

    @NotNull
    public final P4PUseCase b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1563723902") ? (P4PUseCase) iSurgeon.surgeon$dispatch("-1563723902", new Object[]{this}) : new P4PUseCase(new ay.c());
    }
}
