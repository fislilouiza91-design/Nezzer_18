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
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0007\u0018\u0000 \"2\u00020\u0001:\u0002#$B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR$\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\nR$\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\"\u0010\u0016\u001a\u00020\u00158\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR$\u0010\u001c\u001a\u0004\u0018\u00010\u00158\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!¨\u0006%"}, d2 = {"Lcom/aliexpress/android/order/types/AmountItem;", "Ljava/io/Serializable;", "<init>", "()V", InitSecurityBridge.BLANK_STRING, "title", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "value", "getValue", "setValue", "Lcom/aliexpress/android/order/types/AmountItem$Amount;", "amount", "Lcom/aliexpress/android/order/types/AmountItem$Amount;", "getAmount", "()Lcom/aliexpress/android/order/types/AmountItem$Amount;", "setAmount", "(Lcom/aliexpress/android/order/types/AmountItem$Amount;)V", InitSecurityBridge.BLANK_STRING, "reduce", "Z", "getReduce", "()Z", "setReduce", "(Z)V", "highlight", "Ljava/lang/Boolean;", "getHighlight", "()Ljava/lang/Boolean;", "setHighlight", "(Ljava/lang/Boolean;)V", "Companion", "Amount", "a", "harness-order_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
@JSONType(asm = false)
public final class AmountItem implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final long serialVersionUID = 1;

    @JSONField(name = "amount")
    @Nullable
    private Amount amount;

    @JSONField(name = "highlight")
    @Nullable
    private Boolean highlight;

    @JSONField(name = "reduce")
    private boolean reduce;

    @JSONField(name = "title")
    @Nullable
    private String title;

    @JSONField(name = "value")
    @Nullable
    private String value;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u0000 \u00122\u00020\u0001:\u0001\u0013B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR$\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0014"}, d2 = {"Lcom/aliexpress/android/order/types/AmountItem$Amount;", "Ljava/io/Serializable;", "<init>", "()V", InitSecurityBridge.BLANK_STRING, "value", "Ljava/lang/Double;", "getValue", "()Ljava/lang/Double;", "setValue", "(Ljava/lang/Double;)V", InitSecurityBridge.BLANK_STRING, "currency", "Ljava/lang/String;", "getCurrency", "()Ljava/lang/String;", "setCurrency", "(Ljava/lang/String;)V", "Companion", "a", "harness-order_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    @JSONType(asm = false)
    public static final class Amount implements Serializable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
        private static final long serialVersionUID = 1;

        @JSONField(name = "currency")
        @Nullable
        private String currency;

        @JSONField(name = "value")
        @Nullable
        private Double value;

        @Nullable
        public final String getCurrency() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1582267475") ? (String) iSurgeon.surgeon$dispatch("1582267475", new Object[]{this}) : this.currency;
        }

        @Nullable
        public final Double getValue() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "631221093") ? (Double) iSurgeon.surgeon$dispatch("631221093", new Object[]{this}) : this.value;
        }

        public final void setCurrency(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1923323627")) {
                iSurgeon.surgeon$dispatch("1923323627", new Object[]{this, str});
            } else {
                this.currency = str;
            }
        }

        public final void setValue(@Nullable Double d) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "403055153")) {
                iSurgeon.surgeon$dispatch("403055153", new Object[]{this, d});
            } else {
                this.value = d;
            }
        }
    }

    @Nullable
    public final Amount getAmount() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1854524172") ? (Amount) iSurgeon.surgeon$dispatch("-1854524172", new Object[]{this}) : this.amount;
    }

    @Nullable
    public final Boolean getHighlight() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "980835765") ? (Boolean) iSurgeon.surgeon$dispatch("980835765", new Object[]{this}) : this.highlight;
    }

    public final boolean getReduce() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1420445764") ? ((Boolean) iSurgeon.surgeon$dispatch("-1420445764", new Object[]{this})).booleanValue() : this.reduce;
    }

    @Nullable
    public final String getTitle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "486963596") ? (String) iSurgeon.surgeon$dispatch("486963596", new Object[]{this}) : this.title;
    }

    @Nullable
    public final String getValue() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1367252443") ? (String) iSurgeon.surgeon$dispatch("-1367252443", new Object[]{this}) : this.value;
    }

    public final void setAmount(@Nullable Amount amount) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2086520482")) {
            iSurgeon.surgeon$dispatch("-2086520482", new Object[]{this, amount});
        } else {
            this.amount = amount;
        }
    }

    public final void setHighlight(@Nullable Boolean bool) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1737933943")) {
            iSurgeon.surgeon$dispatch("-1737933943", new Object[]{this, bool});
        } else {
            this.highlight = bool;
        }
    }

    public final void setReduce(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-309968856")) {
            iSurgeon.surgeon$dispatch("-309968856", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.reduce = z;
        }
    }

    public final void setTitle(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "407369834")) {
            iSurgeon.surgeon$dispatch("407369834", new Object[]{this, str});
        } else {
            this.title = str;
        }
    }

    public final void setValue(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1238752527")) {
            iSurgeon.surgeon$dispatch("-1238752527", new Object[]{this, str});
        } else {
            this.value = str;
        }
    }
}
