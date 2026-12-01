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
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 \u00152\u00020\u0001:\u0002\u0016\u0017B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR$\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\nR$\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0018"}, d2 = {"Lcom/aliexpress/android/order/types/OrderTimeTipModel;", "Ljava/io/Serializable;", "<init>", "()V", InitSecurityBridge.BLANK_STRING, AEDetailRichTextBannerItem.TYPE_ICON, "Ljava/lang/String;", "getIcon", "()Ljava/lang/String;", "setIcon", "(Ljava/lang/String;)V", "schema", "getSchema", "setSchema", "Lcom/aliexpress/android/order/types/OrderTimeTipModel$PopupData;", "popupData", "Lcom/aliexpress/android/order/types/OrderTimeTipModel$PopupData;", "getPopupData", "()Lcom/aliexpress/android/order/types/OrderTimeTipModel$PopupData;", "setPopupData", "(Lcom/aliexpress/android/order/types/OrderTimeTipModel$PopupData;)V", "Companion", "a", "PopupData", "harness-order_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
@JSONType(asm = false)
public final class OrderTimeTipModel implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final long serialVersionUID = 1;

    @JSONField(name = AEDetailRichTextBannerItem.TYPE_ICON)
    @Nullable
    private String icon;

    @JSONField(name = "popupData")
    @Nullable
    private PopupData popupData;

    @JSONField(name = "schema")
    @Nullable
    private String schema;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\b\u0007\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR$\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\n¨\u0006\u0010"}, d2 = {"Lcom/aliexpress/android/order/types/OrderTimeTipModel$PopupData;", "Ljava/io/Serializable;", "<init>", "()V", InitSecurityBridge.BLANK_STRING, "title", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "content", "getContent", "setContent", "Companion", "a", "harness-order_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    @JSONType(asm = false)
    public static final class PopupData implements Serializable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
        private static final long serialVersionUID = 1;

        @JSONField(name = "content")
        @Nullable
        private String content;

        @JSONField(name = "title")
        @Nullable
        private String title;

        @Nullable
        public final String getContent() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-821541097") ? (String) iSurgeon.surgeon$dispatch("-821541097", new Object[]{this}) : this.content;
        }

        @Nullable
        public final String getTitle() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1651095498") ? (String) iSurgeon.surgeon$dispatch("-1651095498", new Object[]{this}) : this.title;
        }

        public final void setContent(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1314223809")) {
                iSurgeon.surgeon$dispatch("-1314223809", new Object[]{this, str});
            } else {
                this.content = str;
            }
        }

        public final void setTitle(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1447952640")) {
                iSurgeon.surgeon$dispatch("-1447952640", new Object[]{this, str});
            } else {
                this.title = str;
            }
        }
    }

    @Nullable
    public final String getIcon() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1540156605") ? (String) iSurgeon.surgeon$dispatch("-1540156605", new Object[]{this}) : this.icon;
    }

    @Nullable
    public final PopupData getPopupData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-904846446") ? (PopupData) iSurgeon.surgeon$dispatch("-904846446", new Object[]{this}) : this.popupData;
    }

    @Nullable
    public final String getSchema() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1160641365") ? (String) iSurgeon.surgeon$dispatch("-1160641365", new Object[]{this}) : this.schema;
    }

    public final void setIcon(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-792971269")) {
            iSurgeon.surgeon$dispatch("-792971269", new Object[]{this, str});
        } else {
            this.icon = str;
        }
    }

    public final void setPopupData(@Nullable PopupData popupData) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "775734084")) {
            iSurgeon.surgeon$dispatch("775734084", new Object[]{this, popupData});
        } else {
            this.popupData = popupData;
        }
    }

    public final void setSchema(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1279731347")) {
            iSurgeon.surgeon$dispatch("1279731347", new Object[]{this, str});
        } else {
            this.schema = str;
        }
    }
}
