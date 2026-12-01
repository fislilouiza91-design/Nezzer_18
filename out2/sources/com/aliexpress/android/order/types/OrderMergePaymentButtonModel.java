package com.aliexpress.android.order.types;

import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.fastjson.annotation.JSONType;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.pojo.AEDetailRichTextBannerItem;
import java.io.Serializable;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.i0;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 \u001b2\u00020\u0001:\u0002\u001c\u001dB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR$\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\nR$\u0010\u000e\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u0006\u001a\u0004\b\u000f\u0010\b\"\u0004\b\u0010\u0010\nR$\u0010\u0011\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0006\u001a\u0004\b\u0012\u0010\b\"\u0004\b\u0013\u0010\nR$\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006\u001e"}, d2 = {"Lcom/aliexpress/android/order/types/OrderMergePaymentButtonModel;", "Ljava/io/Serializable;", "<init>", "()V", InitSecurityBridge.BLANK_STRING, AEDetailRichTextBannerItem.TYPE_TEXT, "Ljava/lang/String;", "getText", "()Ljava/lang/String;", "setText", "(Ljava/lang/String;)V", "displayType", "getDisplayType", "setDisplayType", "actionType", "getActionType", "setActionType", "href", "getHref", "setHref", "Lcom/aliexpress/android/order/types/OrderMergePaymentButtonModel$UtParams;", "utParams", "Lcom/aliexpress/android/order/types/OrderMergePaymentButtonModel$UtParams;", "getUtParams", "()Lcom/aliexpress/android/order/types/OrderMergePaymentButtonModel$UtParams;", "setUtParams", "(Lcom/aliexpress/android/order/types/OrderMergePaymentButtonModel$UtParams;)V", "Companion", "a", "UtParams", "harness-order_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
@JSONType(asm = false)
public final class OrderMergePaymentButtonModel implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final long serialVersionUID = 1;

    @JSONField(name = "actionType")
    @Nullable
    private String actionType;

    @JSONField(name = "displayType")
    @Nullable
    private String displayType;

    @JSONField(name = "href")
    @Nullable
    private String href;

    @JSONField(name = AEDetailRichTextBannerItem.TYPE_TEXT)
    @Nullable
    private String text;

    @JSONField(name = "utParams")
    @Nullable
    private UtParams utParams;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\b\t\b\u0007\u0018\u0000 \u00122\u00020\u0001:\u0001\u0013B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR.\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0014"}, d2 = {"Lcom/aliexpress/android/order/types/OrderMergePaymentButtonModel$UtParams;", "Ljava/io/Serializable;", "<init>", "()V", InitSecurityBridge.BLANK_STRING, "clickName", "Ljava/lang/String;", "getClickName", "()Ljava/lang/String;", "setClickName", "(Ljava/lang/String;)V", InitSecurityBridge.BLANK_STRING, "args", "Ljava/util/Map;", "getArgs", "()Ljava/util/Map;", "setArgs", "(Ljava/util/Map;)V", "Companion", "a", "harness-order_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    @JSONType(asm = false)
    public static final class UtParams implements Serializable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
        private static final long serialVersionUID = 1;

        @JSONField(name = "clickName")
        @NotNull
        private String clickName = InitSecurityBridge.BLANK_STRING;

        @JSONField(name = "args")
        @NotNull
        private Map<String, String> args = i0.e();

        @NotNull
        public final Map<String, String> getArgs() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "534186355") ? (Map) iSurgeon.surgeon$dispatch("534186355", new Object[]{this}) : this.args;
        }

        @NotNull
        public final String getClickName() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "548351044") ? (String) iSurgeon.surgeon$dispatch("548351044", new Object[]{this}) : this.clickName;
        }

        public final void setArgs(@NotNull Map<String, String> map) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "84895763")) {
                iSurgeon.surgeon$dispatch("84895763", new Object[]{this, map});
            } else {
                i.f(map, "<set-?>");
                this.args = map;
            }
        }

        public final void setClickName(@NotNull String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2146191694")) {
                iSurgeon.surgeon$dispatch("-2146191694", new Object[]{this, str});
            } else {
                i.f(str, "<set-?>");
                this.clickName = str;
            }
        }
    }

    @Nullable
    public final String getActionType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "94290050") ? (String) iSurgeon.surgeon$dispatch("94290050", new Object[]{this}) : this.actionType;
    }

    @Nullable
    public final String getDisplayType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "297679776") ? (String) iSurgeon.surgeon$dispatch("297679776", new Object[]{this}) : this.displayType;
    }

    @Nullable
    public final String getHref() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-281028899") ? (String) iSurgeon.surgeon$dispatch("-281028899", new Object[]{this}) : this.href;
    }

    @Nullable
    public final String getText() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1491597345") ? (String) iSurgeon.surgeon$dispatch("-1491597345", new Object[]{this}) : this.text;
    }

    @Nullable
    public final UtParams getUtParams() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1077569708") ? (UtParams) iSurgeon.surgeon$dispatch("-1077569708", new Object[]{this}) : this.utParams;
    }

    public final void setActionType(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "813108124")) {
            iSurgeon.surgeon$dispatch("813108124", new Object[]{this, str});
        } else {
            this.actionType = str;
        }
    }

    public final void setDisplayType(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1661812778")) {
            iSurgeon.surgeon$dispatch("-1661812778", new Object[]{this, str});
        } else {
            this.displayType = str;
        }
    }

    public final void setHref(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-414718047")) {
            iSurgeon.surgeon$dispatch("-414718047", new Object[]{this, str});
        } else {
            this.href = str;
        }
    }

    public final void setText(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "712365791")) {
            iSurgeon.surgeon$dispatch("712365791", new Object[]{this, str});
        } else {
            this.text = str;
        }
    }

    public final void setUtParams(@Nullable UtParams utParams) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-578357660")) {
            iSurgeon.surgeon$dispatch("-578357660", new Object[]{this, utParams});
        } else {
            this.utParams = utParams;
        }
    }
}
