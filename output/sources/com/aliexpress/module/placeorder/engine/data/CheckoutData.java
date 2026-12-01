package com.aliexpress.module.placeorder.engine.data;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.analysis.v3.SpanField;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010%\n\u0002\b\u0007\b\u0016\u0018\u00002\u00020\u0001:\u0001\u0019B\u0005¢\u0006\u0002\u0010\u0002R\"\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\"\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001c\u0010\r\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001f\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u000f\"\u0004\b\u0018\u0010\u0011¨\u0006\u001a"}, d2 = {"Lcom/aliexpress/module/placeorder/engine/data/CheckoutData;", "Ljava/io/Serializable;", "()V", "checkoutIds", "", "", "getCheckoutIds", "()Ljava/util/List;", "setCheckoutIds", "(Ljava/util/List;)V", "orderIds", "getOrderIds", "setOrderIds", "paymentId", "getPaymentId", "()Ljava/lang/String;", "setPaymentId", "(Ljava/lang/String;)V", "paymentParams", "", "getPaymentParams", "()Ljava/util/Map;", SpanField.TRACE_ID, "getTraceID", "setTraceID", "ExtraInfo", "engine_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public class CheckoutData implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private List<String> checkoutIds;

    @Nullable
    private List<String> orderIds;

    @Nullable
    private String paymentId;

    @NotNull
    private final Map<String, String> paymentParams = new LinkedHashMap();

    @Nullable
    private String traceID;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0016\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/aliexpress/module/placeorder/engine/data/CheckoutData$ExtraInfo;", "Ljava/io/Serializable;", "()V", "businessErrorCode", "", "getBusinessErrorCode", "()Ljava/lang/String;", "setBusinessErrorCode", "(Ljava/lang/String;)V", "dialogData", "Lcom/aliexpress/module/placeorder/engine/data/PODialogData;", "getDialogData", "()Lcom/aliexpress/module/placeorder/engine/data/PODialogData;", "setDialogData", "(Lcom/aliexpress/module/placeorder/engine/data/PODialogData;)V", "msgInfo", "getMsgInfo", "setMsgInfo", "engine_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static class ExtraInfo implements Serializable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        private String businessErrorCode;

        @Nullable
        private PODialogData dialogData;

        @Nullable
        private String msgInfo;

        @Nullable
        public final String getBusinessErrorCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-956311055") ? (String) iSurgeon.surgeon$dispatch("-956311055", new Object[]{this}) : this.businessErrorCode;
        }

        @Nullable
        public final PODialogData getDialogData() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "61815656") ? (PODialogData) iSurgeon.surgeon$dispatch("61815656", new Object[]{this}) : this.dialogData;
        }

        @Nullable
        public final String getMsgInfo() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1271283253") ? (String) iSurgeon.surgeon$dispatch("-1271283253", new Object[]{this}) : this.msgInfo;
        }

        public final void setBusinessErrorCode(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1430123173")) {
                iSurgeon.surgeon$dispatch("1430123173", new Object[]{this, str});
            } else {
                this.businessErrorCode = str;
            }
        }

        public final void setDialogData(@Nullable PODialogData pODialogData) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1596490532")) {
                iSurgeon.surgeon$dispatch("-1596490532", new Object[]{this, pODialogData});
            } else {
                this.dialogData = pODialogData;
            }
        }

        public final void setMsgInfo(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1923638539")) {
                iSurgeon.surgeon$dispatch("1923638539", new Object[]{this, str});
            } else {
                this.msgInfo = str;
            }
        }
    }

    @Nullable
    public final List<String> getCheckoutIds() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1853691109") ? (List) iSurgeon.surgeon$dispatch("-1853691109", new Object[]{this}) : this.checkoutIds;
    }

    @Nullable
    public final List<String> getOrderIds() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-249980475") ? (List) iSurgeon.surgeon$dispatch("-249980475", new Object[]{this}) : this.orderIds;
    }

    @Nullable
    public final String getPaymentId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-376790301") ? (String) iSurgeon.surgeon$dispatch("-376790301", new Object[]{this}) : this.paymentId;
    }

    @NotNull
    public final Map<String, String> getPaymentParams() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1431523399") ? (Map) iSurgeon.surgeon$dispatch("1431523399", new Object[]{this}) : this.paymentParams;
    }

    @Nullable
    public final String getTraceID() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1397863042") ? (String) iSurgeon.surgeon$dispatch("1397863042", new Object[]{this}) : this.traceID;
    }

    public final void setCheckoutIds(@Nullable List<String> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1605459625")) {
            iSurgeon.surgeon$dispatch("1605459625", new Object[]{this, list});
        } else {
            this.checkoutIds = list;
        }
    }

    public final void setOrderIds(@Nullable List<String> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "350994599")) {
            iSurgeon.surgeon$dispatch("350994599", new Object[]{this, list});
        } else {
            this.orderIds = list;
        }
    }

    public final void setPaymentId(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-760802317")) {
            iSurgeon.surgeon$dispatch("-760802317", new Object[]{this, str});
        } else {
            this.paymentId = str;
        }
    }

    public final void setTraceID(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1232172236")) {
            iSurgeon.surgeon$dispatch("-1232172236", new Object[]{this, str});
        } else {
            this.traceID = str;
        }
    }
}
