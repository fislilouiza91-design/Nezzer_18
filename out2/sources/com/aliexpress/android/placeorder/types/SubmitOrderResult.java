package com.aliexpress.android.placeorder.types;

import android.taobao.windvane.webview.c;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.countrypickerv2.CyPrCtPickerV2ResultParams;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0003\u0004\u0005B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/aliexpress/android/placeorder/types/SubmitOrderResult;", "Ljava/io/Serializable;", "()V", "CheckoutData", "ExtraInfo", "RenderData", "Lcom/aliexpress/android/placeorder/types/SubmitOrderResult$CheckoutData;", "Lcom/aliexpress/android/placeorder/types/SubmitOrderResult$RenderData;", "harness-placeorder_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public abstract class SubmitOrderResult implements Serializable {

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010%\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\"\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\"\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001c\u0010\r\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001f\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u000f\"\u0004\b\u0018\u0010\u0011¨\u0006\u0019"}, d2 = {"Lcom/aliexpress/android/placeorder/types/SubmitOrderResult$CheckoutData;", "Lcom/aliexpress/android/placeorder/types/SubmitOrderResult;", "()V", "checkoutIds", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, "getCheckoutIds", "()Ljava/util/List;", "setCheckoutIds", "(Ljava/util/List;)V", "orderIds", "getOrderIds", "setOrderIds", "paymentId", "getPaymentId", "()Ljava/lang/String;", "setPaymentId", "(Ljava/lang/String;)V", "paymentParams", InitSecurityBridge.BLANK_STRING, "getPaymentParams", "()Ljava/util/Map;", "traceID", "getTraceID", "setTraceID", "harness-placeorder_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class CheckoutData extends SubmitOrderResult {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        private List<String> checkoutIds;

        @Nullable
        private List<String> orderIds;

        @Nullable
        private String paymentId;

        @NotNull
        private final Map<String, String> paymentParams;

        @Nullable
        private String traceID;

        public CheckoutData() {
            super(null);
            this.paymentParams = new LinkedHashMap();
        }

        @Nullable
        public final List<String> getCheckoutIds() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1633119186") ? (List) iSurgeon.surgeon$dispatch("-1633119186", new Object[]{this}) : this.checkoutIds;
        }

        @Nullable
        public final List<String> getOrderIds() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-2134130286") ? (List) iSurgeon.surgeon$dispatch("-2134130286", new Object[]{this}) : this.orderIds;
        }

        @Nullable
        public final String getPaymentId() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-156218378") ? (String) iSurgeon.surgeon$dispatch("-156218378", new Object[]{this}) : this.paymentId;
        }

        @NotNull
        public final Map<String, String> getPaymentParams() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-320681580") ? (Map) iSurgeon.surgeon$dispatch("-320681580", new Object[]{this}) : this.paymentParams;
        }

        @Nullable
        public final String getTraceID() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1176206251") ? (String) iSurgeon.surgeon$dispatch("-1176206251", new Object[]{this}) : this.traceID;
        }

        public final void setCheckoutIds(@Nullable List<String> list) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-146745354")) {
                iSurgeon.surgeon$dispatch("-146745354", new Object[]{this, list});
            } else {
                this.checkoutIds = list;
            }
        }

        public final void setOrderIds(@Nullable List<String> list) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2071892602")) {
                iSurgeon.surgeon$dispatch("2071892602", new Object[]{this, list});
            } else {
                this.orderIds = list;
            }
        }

        public final void setPaymentId(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1781960000")) {
                iSurgeon.surgeon$dispatch("1781960000", new Object[]{this, str});
            } else {
                this.paymentId = str;
            }
        }

        public final void setTraceID(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "576058305")) {
                iSurgeon.surgeon$dispatch("576058305", new Object[]{this, str});
            } else {
                this.traceID = str;
            }
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0016\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/aliexpress/android/placeorder/types/SubmitOrderResult$ExtraInfo;", "Ljava/io/Serializable;", "()V", "businessErrorCode", InitSecurityBridge.BLANK_STRING, "getBusinessErrorCode", "()Ljava/lang/String;", "setBusinessErrorCode", "(Ljava/lang/String;)V", "dialogData", "Lcom/aliexpress/android/placeorder/types/DialogData;", "getDialogData", "()Lcom/aliexpress/android/placeorder/types/DialogData;", "setDialogData", "(Lcom/aliexpress/android/placeorder/types/DialogData;)V", "msgInfo", "getMsgInfo", "setMsgInfo", "harness-placeorder_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static class ExtraInfo implements Serializable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        private String businessErrorCode;

        @Nullable
        private DialogData dialogData;

        @Nullable
        private String msgInfo;

        @Nullable
        public final String getBusinessErrorCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1068957786") ? (String) iSurgeon.surgeon$dispatch("1068957786", new Object[]{this}) : this.businessErrorCode;
        }

        @Nullable
        public final DialogData getDialogData() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-221250201") ? (DialogData) iSurgeon.surgeon$dispatch("-221250201", new Object[]{this}) : this.dialogData;
        }

        @Nullable
        public final String getMsgInfo() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-265214092") ? (String) iSurgeon.surgeon$dispatch("-265214092", new Object[]{this}) : this.msgInfo;
        }

        public final void setBusinessErrorCode(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-211052196")) {
                iSurgeon.surgeon$dispatch("-211052196", new Object[]{this, str});
            } else {
                this.businessErrorCode = str;
            }
        }

        public final void setDialogData(@Nullable DialogData dialogData) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1620034209")) {
                iSurgeon.surgeon$dispatch("-1620034209", new Object[]{this, dialogData});
            } else {
                this.dialogData = dialogData;
            }
        }

        public final void setMsgInfo(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1247955838")) {
                iSurgeon.surgeon$dispatch("-1247955838", new Object[]{this, str});
            } else {
                this.msgInfo = str;
            }
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/aliexpress/android/placeorder/types/SubmitOrderResult$RenderData;", "Lcom/aliexpress/android/placeorder/types/SubmitOrderResult;", "renderJson", "Lcom/alibaba/fastjson/JSONObject;", "(Lcom/alibaba/fastjson/JSONObject;)V", "getRenderJson", "()Lcom/alibaba/fastjson/JSONObject;", "component1", "copy", "equals", InitSecurityBridge.BLANK_STRING, CyPrCtPickerV2ResultParams.TYPE_OTHER, InitSecurityBridge.BLANK_STRING, "hashCode", InitSecurityBridge.BLANK_STRING, "toString", InitSecurityBridge.BLANK_STRING, "harness-placeorder_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class RenderData extends SubmitOrderResult {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        private final JSONObject renderJson;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RenderData(@NotNull JSONObject jSONObject) {
            super(null);
            i.f(jSONObject, "renderJson");
            this.renderJson = jSONObject;
        }

        public static /* synthetic */ RenderData copy$default(RenderData renderData, JSONObject jSONObject, int i, Object obj) {
            if ((i & 1) != 0) {
                jSONObject = renderData.renderJson;
            }
            return renderData.copy(jSONObject);
        }

        @NotNull
        public final JSONObject component1() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1306078865") ? (JSONObject) iSurgeon.surgeon$dispatch("1306078865", new Object[]{this}) : this.renderJson;
        }

        @NotNull
        public final RenderData copy(@NotNull JSONObject renderJson) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-770344187")) {
                return (RenderData) iSurgeon.surgeon$dispatch("-770344187", new Object[]{this, renderJson});
            }
            i.f(renderJson, "renderJson");
            return new RenderData(renderJson);
        }

        public boolean equals(@Nullable Object other) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "848812294")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("848812294", new Object[]{this, other})).booleanValue();
            }
            if (this == other) {
                return true;
            }
            return (other instanceof RenderData) && i.a(this.renderJson, ((RenderData) other).renderJson);
        }

        @NotNull
        public final JSONObject getRenderJson() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1275312433") ? (JSONObject) iSurgeon.surgeon$dispatch("1275312433", new Object[]{this}) : this.renderJson;
        }

        public int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "722639037") ? ((Integer) iSurgeon.surgeon$dispatch("722639037", new Object[]{this})).intValue() : this.renderJson.hashCode();
        }

        @NotNull
        public String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1655053543") ? (String) iSurgeon.surgeon$dispatch("1655053543", new Object[]{this}) : c.b(new StringBuilder("RenderData(renderJson="), this.renderJson, ')');
        }
    }

    public /* synthetic */ SubmitOrderResult(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private SubmitOrderResult() {
    }
}
