package com.alibaba.global.payment.ui.viewmodel;

import com.alibaba.global.payment.sdk.model.UltronParser;
import com.alibaba.global.payment.ui.pojo.OperationButtonGroupData;
import com.alibaba.global.payment.ui.viewholder2.PaymentResultContentOperationViewHolder;
import com.alibaba.global.payment.ui.viewholder2.PaymentResultFooterOperationViewHolder;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.android.ultron.common.model.IDMComponent;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a0 implements UltronParser.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.alibaba.global.payment.sdk.floorcontainer.UltronParser.b
    @Nullable
    public final hk.a b(@NotNull IDMComponent iDMComponent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "555062826")) {
            return (hk.a) iSurgeon.surgeon$dispatch("555062826", new Object[]{this, iDMComponent});
        }
        kotlin.jvm.internal.i.f(iDMComponent, "component");
        if (com.alibaba.global.payment.sdk.util.t.c(iDMComponent, "native$operation")) {
            return (OperationButtonGroupData.POSITION_TYPE_FOOT.equals(iDMComponent.getFields().getString("position")) || OperationButtonGroupData.POSITION_TYPE_FOOT.equals(iDMComponent.getFields().getString("positionTxt"))) ? new PaymentResultFooterOperationViewHolder.b(iDMComponent) : new PaymentResultContentOperationViewHolder.b(iDMComponent, "native$operation");
        }
        return null;
    }
}
