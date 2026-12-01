package com.aliexpress.android.order.types;

import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.fastjson.annotation.JSONType;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.io.Serializable;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 '2\u00020\u0001:\u0001(B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR$\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R$\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R$\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR$\u0010!\u001a\u0004\u0018\u00010 8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&¨\u0006)"}, d2 = {"Lcom/aliexpress/android/order/types/OrderPageConfig;", "Ljava/io/Serializable;", "<init>", "()V", "Lcom/aliexpress/android/order/types/OrderResponseAction;", "response", "Lcom/aliexpress/android/order/types/OrderResponseAction;", "getResponse", "()Lcom/aliexpress/android/order/types/OrderResponseAction;", "setResponse", "(Lcom/aliexpress/android/order/types/OrderResponseAction;)V", InitSecurityBridge.BLANK_STRING, "refreshPage", "Ljava/lang/Boolean;", "getRefreshPage", "()Ljava/lang/Boolean;", "setRefreshPage", "(Ljava/lang/Boolean;)V", "Lcom/aliexpress/android/order/types/OrderBottomActionButtonModel$DialogData;", "exitPageDialog", "Lcom/aliexpress/android/order/types/OrderBottomActionButtonModel$DialogData;", "getExitPageDialog", "()Lcom/aliexpress/android/order/types/OrderBottomActionButtonModel$DialogData;", "setExitPageDialog", "(Lcom/aliexpress/android/order/types/OrderBottomActionButtonModel$DialogData;)V", InitSecurityBridge.BLANK_STRING, "orderStatus", "Ljava/lang/String;", "getOrderStatus", "()Ljava/lang/String;", "setOrderStatus", "(Ljava/lang/String;)V", "Lcom/aliexpress/android/order/types/OrderOpenPageInfo;", "openPageInfo", "Lcom/aliexpress/android/order/types/OrderOpenPageInfo;", "getOpenPageInfo", "()Lcom/aliexpress/android/order/types/OrderOpenPageInfo;", "setOpenPageInfo", "(Lcom/aliexpress/android/order/types/OrderOpenPageInfo;)V", "Companion", "a", "harness-order_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
@JSONType(asm = false)
public final class OrderPageConfig implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final long serialVersionUID = 1;

    @JSONField(name = "exitPageDialog")
    @Nullable
    private OrderBottomActionButtonModel.DialogData exitPageDialog;

    @JSONField(name = "openPageInfo")
    @Nullable
    private OrderOpenPageInfo openPageInfo;

    @JSONField(name = "orderStatus")
    @Nullable
    private String orderStatus;

    @JSONField(name = "refreshPage")
    @Nullable
    private Boolean refreshPage;

    @JSONField(name = "response")
    @Nullable
    private OrderResponseAction response;

    @Nullable
    public final OrderBottomActionButtonModel.DialogData getExitPageDialog() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-78965434") ? (OrderBottomActionButtonModel.DialogData) iSurgeon.surgeon$dispatch("-78965434", new Object[]{this}) : this.exitPageDialog;
    }

    @Nullable
    public final OrderOpenPageInfo getOpenPageInfo() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1218842959") ? (OrderOpenPageInfo) iSurgeon.surgeon$dispatch("-1218842959", new Object[]{this}) : this.openPageInfo;
    }

    @Nullable
    public final String getOrderStatus() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-532175998") ? (String) iSurgeon.surgeon$dispatch("-532175998", new Object[]{this}) : this.orderStatus;
    }

    @Nullable
    public final Boolean getRefreshPage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-865908239") ? (Boolean) iSurgeon.surgeon$dispatch("-865908239", new Object[]{this}) : this.refreshPage;
    }

    @Nullable
    public final OrderResponseAction getResponse() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1771726811") ? (OrderResponseAction) iSurgeon.surgeon$dispatch("1771726811", new Object[]{this}) : this.response;
    }

    public final void setExitPageDialog(@Nullable OrderBottomActionButtonModel.DialogData dialogData) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "610536754")) {
            iSurgeon.surgeon$dispatch("610536754", new Object[]{this, dialogData});
        } else {
            this.exitPageDialog = dialogData;
        }
    }

    public final void setOpenPageInfo(@Nullable OrderOpenPageInfo orderOpenPageInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1311229113")) {
            iSurgeon.surgeon$dispatch("1311229113", new Object[]{this, orderOpenPageInfo});
        } else {
            this.openPageInfo = orderOpenPageInfo;
        }
    }

    public final void setOrderStatus(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1617537996")) {
            iSurgeon.surgeon$dispatch("-1617537996", new Object[]{this, str});
        } else {
            this.orderStatus = str;
        }
    }

    public final void setRefreshPage(@Nullable Boolean bool) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-644658739")) {
            iSurgeon.surgeon$dispatch("-644658739", new Object[]{this, bool});
        } else {
            this.refreshPage = bool;
        }
    }

    public final void setResponse(@Nullable OrderResponseAction orderResponseAction) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1065846895")) {
            iSurgeon.surgeon$dispatch("1065846895", new Object[]{this, orderResponseAction});
        } else {
            this.response = orderResponseAction;
        }
    }
}
