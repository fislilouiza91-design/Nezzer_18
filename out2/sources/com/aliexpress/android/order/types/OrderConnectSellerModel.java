package com.aliexpress.android.order.types;

import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.fastjson.annotation.JSONType;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.pojo.AEDetailRichTextBannerItem;
import java.io.Serializable;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 \u00182\u00020\u0001:\u0001\u0019B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR$\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\nR$\u0010\u000e\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u0006\u001a\u0004\b\u000f\u0010\b\"\u0004\b\u0010\u0010\nR$\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\u001a"}, d2 = {"Lcom/aliexpress/android/order/types/OrderConnectSellerModel;", "Ljava/io/Serializable;", "<init>", "()V", InitSecurityBridge.BLANK_STRING, "href", "Ljava/lang/String;", "getHref", "()Ljava/lang/String;", "setHref", "(Ljava/lang/String;)V", AEDetailRichTextBannerItem.TYPE_ICON, "getIcon", "setIcon", AEDetailRichTextBannerItem.TYPE_TEXT, "getText", "setText", "Lcom/aliexpress/android/order/types/OrderBottomActionButtonModel$UtParams;", "utParams", "Lcom/aliexpress/android/order/types/OrderBottomActionButtonModel$UtParams;", "getUtParams", "()Lcom/aliexpress/android/order/types/OrderBottomActionButtonModel$UtParams;", "setUtParams", "(Lcom/aliexpress/android/order/types/OrderBottomActionButtonModel$UtParams;)V", "Companion", "a", "harness-order_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
@JSONType(asm = false)
public final class OrderConnectSellerModel implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final long serialVersionUID = 1;

    @JSONField(name = "href")
    @Nullable
    private String href;

    @JSONField(name = AEDetailRichTextBannerItem.TYPE_ICON)
    @Nullable
    private String icon;

    @JSONField(name = AEDetailRichTextBannerItem.TYPE_TEXT)
    @Nullable
    private String text;

    @JSONField(name = "utParams")
    @Nullable
    private OrderBottomActionButtonModel.UtParams utParams;

    @Nullable
    public final String getHref() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "656753904") ? (String) iSurgeon.surgeon$dispatch("656753904", new Object[]{this}) : this.href;
    }

    @Nullable
    public final String getIcon() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1883230014") ? (String) iSurgeon.surgeon$dispatch("1883230014", new Object[]{this}) : this.icon;
    }

    @Nullable
    public final String getText() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-553814542") ? (String) iSurgeon.surgeon$dispatch("-553814542", new Object[]{this}) : this.text;
    }

    @Nullable
    public final OrderBottomActionButtonModel.UtParams getUtParams() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-898255052") ? (OrderBottomActionButtonModel.UtParams) iSurgeon.surgeon$dispatch("-898255052", new Object[]{this}) : this.utParams;
    }

    public final void setHref(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1408222226")) {
            iSurgeon.surgeon$dispatch("-1408222226", new Object[]{this, str});
        } else {
            this.href = str;
        }
    }

    public final void setIcon(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2042168480")) {
            iSurgeon.surgeon$dispatch("-2042168480", new Object[]{this, str});
        } else {
            this.icon = str;
        }
    }

    public final void setText(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-281138388")) {
            iSurgeon.surgeon$dispatch("-281138388", new Object[]{this, str});
        } else {
            this.text = str;
        }
    }

    public final void setUtParams(@Nullable OrderBottomActionButtonModel.UtParams utParams) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-807241154")) {
            iSurgeon.surgeon$dispatch("-807241154", new Object[]{this, utParams});
        } else {
            this.utParams = utParams;
        }
    }
}
