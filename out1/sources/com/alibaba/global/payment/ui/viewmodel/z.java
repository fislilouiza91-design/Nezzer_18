package com.alibaba.global.payment.ui.viewmodel;

import com.alibaba.global.payment.ui.pojo.PaymentMethodItemData;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class z extends hk.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public PaymentMethodItemData f11876c;

    @Nullable
    public final PaymentMethodItemData X0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-183349793") ? (PaymentMethodItemData) iSurgeon.surgeon$dispatch("-183349793", new Object[]{this}) : this.f11876c;
    }
}
