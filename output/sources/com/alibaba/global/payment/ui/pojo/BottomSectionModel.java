package com.alibaba.global.payment.ui.pojo;

import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R \u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR \u0010\t\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR \u0010\u000f\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/alibaba/global/payment/ui/pojo/BottomSectionModel;", "Ljava/io/Serializable;", "()V", "agreements", "Lcom/alibaba/global/payment/ui/pojo/OrderAgreements;", "getAgreements", "()Lcom/alibaba/global/payment/ui/pojo/OrderAgreements;", "setAgreements", "(Lcom/alibaba/global/payment/ui/pojo/OrderAgreements;)V", "button", "Lcom/alibaba/global/payment/ui/pojo/OrderSummaryButton;", "getButton", "()Lcom/alibaba/global/payment/ui/pojo/OrderSummaryButton;", "setButton", "(Lcom/alibaba/global/payment/ui/pojo/OrderSummaryButton;)V", "orderSummary", "Lcom/alibaba/global/payment/ui/pojo/OrderInfo;", "getOrderSummary", "()Lcom/alibaba/global/payment/ui/pojo/OrderInfo;", "setOrderSummary", "(Lcom/alibaba/global/payment/ui/pojo/OrderInfo;)V", "global-payment-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class BottomSectionModel implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @JSONField(name = "agreement")
    @Nullable
    private OrderAgreements agreements;

    @JSONField(name = "button")
    @Nullable
    private OrderSummaryButton button;

    @JSONField(name = "orderSummary")
    @Nullable
    private OrderInfo orderSummary;

    @Nullable
    public final OrderAgreements getAgreements() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-70183048") ? (OrderAgreements) iSurgeon.surgeon$dispatch("-70183048", new Object[]{this}) : this.agreements;
    }

    @Nullable
    public final OrderSummaryButton getButton() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "852949204") ? (OrderSummaryButton) iSurgeon.surgeon$dispatch("852949204", new Object[]{this}) : this.button;
    }

    @Nullable
    public final OrderInfo getOrderSummary() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "587965922") ? (OrderInfo) iSurgeon.surgeon$dispatch("587965922", new Object[]{this}) : this.orderSummary;
    }

    public final void setAgreements(@Nullable OrderAgreements orderAgreements) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1710661642")) {
            iSurgeon.surgeon$dispatch("1710661642", new Object[]{this, orderAgreements});
        } else {
            this.agreements = orderAgreements;
        }
    }

    public final void setButton(@Nullable OrderSummaryButton orderSummaryButton) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-5261010")) {
            iSurgeon.surgeon$dispatch("-5261010", new Object[]{this, orderSummaryButton});
        } else {
            this.button = orderSummaryButton;
        }
    }

    public final void setOrderSummary(@Nullable OrderInfo orderInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1020740682")) {
            iSurgeon.surgeon$dispatch("-1020740682", new Object[]{this, orderInfo});
        } else {
            this.orderSummary = orderInfo;
        }
    }
}
