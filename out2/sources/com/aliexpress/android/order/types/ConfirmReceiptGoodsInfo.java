package com.aliexpress.android.order.types;

import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.fastjson.annotation.JSONType;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.pojo.AEDetailRichTextBannerItem;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 \u001f2\u00020\u0001:\u0002 !B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR$\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\nR$\u0010\u000e\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u0006\u001a\u0004\b\u000f\u0010\b\"\u0004\b\u0010\u0010\nR$\u0010\u0011\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0006\u001a\u0004\b\u0012\u0010\b\"\u0004\b\u0013\u0010\nR$\u0010\u0014\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0006\u001a\u0004\b\u0015\u0010\b\"\u0004\b\u0016\u0010\nR*\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u00178\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006\""}, d2 = {"Lcom/aliexpress/android/order/types/ConfirmReceiptGoodsInfo;", "Ljava/io/Serializable;", "<init>", "()V", InitSecurityBridge.BLANK_STRING, "title", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "selectTip", "getSelectTip", "setSelectTip", "allText", "getAllText", "setAllText", "confirmText", "getConfirmText", "setConfirmText", "orderId", "getOrderId", "setOrderId", InitSecurityBridge.BLANK_STRING, "Lcom/aliexpress/android/order/types/ConfirmReceiptGoodsInfo$SubOrderItem;", "subList", "Ljava/util/List;", "getSubList", "()Ljava/util/List;", "setSubList", "(Ljava/util/List;)V", "Companion", "a", "SubOrderItem", "harness-order_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
@JSONType(asm = false)
public final class ConfirmReceiptGoodsInfo implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final long serialVersionUID = 1;

    @JSONField(name = "allText")
    @Nullable
    private String allText;

    @JSONField(name = "confirmText")
    @Nullable
    private String confirmText;

    @JSONField(name = "orderId")
    @Nullable
    private String orderId;

    @JSONField(name = "selectTip")
    @Nullable
    private String selectTip;

    @JSONField(name = "subList")
    @Nullable
    private List<SubOrderItem> subList;

    @JSONField(name = "title")
    @Nullable
    private String title;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\r\b\u0007\u0018\u0000 )2\u00020\u0001:\u0002*+B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR$\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\nR$\u0010\u000e\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u0006\u001a\u0004\b\u000f\u0010\b\"\u0004\b\u0010\u0010\nR*\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00118\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R$\u0010\u0019\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u0006\u001a\u0004\b\u001a\u0010\b\"\u0004\b\u001b\u0010\nR$\u0010\u001c\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u0006\u001a\u0004\b\u001d\u0010\b\"\u0004\b\u001e\u0010\nR\"\u0010 \u001a\u00020\u001f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\"\u0010&\u001a\u00020\u001f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b&\u0010!\u001a\u0004\b'\u0010#\"\u0004\b(\u0010%¨\u0006,"}, d2 = {"Lcom/aliexpress/android/order/types/ConfirmReceiptGoodsInfo$SubOrderItem;", "Ljava/io/Serializable;", "<init>", "()V", InitSecurityBridge.BLANK_STRING, "subOrderId", "Ljava/lang/String;", "getSubOrderId", "()Ljava/lang/String;", "setSubOrderId", "(Ljava/lang/String;)V", "imageUrl", "getImageUrl", "setImageUrl", "title", "getTitle", "setTitle", InitSecurityBridge.BLANK_STRING, "Lcom/aliexpress/android/order/types/ConfirmReceiptGoodsInfo$SubOrderItem$SkuAttr;", "skuAttrs", "Ljava/util/List;", "getSkuAttrs", "()Ljava/util/List;", "setSkuAttrs", "(Ljava/util/List;)V", "price", "getPrice", "setPrice", "quantity", "getQuantity", "setQuantity", InitSecurityBridge.BLANK_STRING, "selected", "Z", "getSelected", "()Z", "setSelected", "(Z)V", "disableConfirmDelivery", "getDisableConfirmDelivery", "setDisableConfirmDelivery", "Companion", "a", "SkuAttr", "harness-order_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    @JSONType(asm = false)
    public static final class SubOrderItem implements Serializable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
        private static final long serialVersionUID = 1;

        @JSONField(name = "disableConfirmDelivery")
        private boolean disableConfirmDelivery;

        @JSONField(name = "itemImgUrl")
        @Nullable
        private String imageUrl;

        @JSONField(name = "itemPrice")
        @Nullable
        private String price;

        @JSONField(name = "quantity")
        @Nullable
        private String quantity;

        @JSONField(name = "selected")
        private boolean selected;

        @JSONField(name = "skuAttrs")
        @Nullable
        private List<SkuAttr> skuAttrs;

        @JSONField(name = "subOrderId")
        @Nullable
        private String subOrderId;

        @JSONField(name = "itemTitle")
        @Nullable
        private String title;

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\b\u0007\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR$\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\n¨\u0006\u0010"}, d2 = {"Lcom/aliexpress/android/order/types/ConfirmReceiptGoodsInfo$SubOrderItem$SkuAttr;", "Ljava/io/Serializable;", "<init>", "()V", InitSecurityBridge.BLANK_STRING, "name", "Ljava/lang/String;", "getName", "()Ljava/lang/String;", "setName", "(Ljava/lang/String;)V", AEDetailRichTextBannerItem.TYPE_TEXT, "getText", "setText", "Companion", "a", "harness-order_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        @JSONType(asm = false)
        public static final class SkuAttr implements Serializable {
            private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
            private static final long serialVersionUID = 1;

            @JSONField(name = "name")
            @Nullable
            private String name;

            @JSONField(name = AEDetailRichTextBannerItem.TYPE_TEXT)
            @Nullable
            private String text;

            @Nullable
            public final String getName() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "1138809973") ? (String) iSurgeon.surgeon$dispatch("1138809973", new Object[]{this}) : this.name;
            }

            @Nullable
            public final String getText() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-647626217") ? (String) iSurgeon.surgeon$dispatch("-647626217", new Object[]{this}) : this.text;
            }

            public final void setName(@Nullable String str) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "650614025")) {
                    iSurgeon.surgeon$dispatch("650614025", new Object[]{this, str});
                } else {
                    this.name = str;
                }
            }

            public final void setText(@Nullable String str) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1105666983")) {
                    iSurgeon.surgeon$dispatch("1105666983", new Object[]{this, str});
                } else {
                    this.text = str;
                }
            }
        }

        public final boolean getDisableConfirmDelivery() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1907371780") ? ((Boolean) iSurgeon.surgeon$dispatch("1907371780", new Object[]{this})).booleanValue() : this.disableConfirmDelivery;
        }

        @Nullable
        public final String getImageUrl() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "906205352") ? (String) iSurgeon.surgeon$dispatch("906205352", new Object[]{this}) : this.imageUrl;
        }

        @Nullable
        public final String getPrice() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-227874197") ? (String) iSurgeon.surgeon$dispatch("-227874197", new Object[]{this}) : this.price;
        }

        @Nullable
        public final String getQuantity() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1697495455") ? (String) iSurgeon.surgeon$dispatch("1697495455", new Object[]{this}) : this.quantity;
        }

        public final boolean getSelected() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-349996779") ? ((Boolean) iSurgeon.surgeon$dispatch("-349996779", new Object[]{this})).booleanValue() : this.selected;
        }

        @Nullable
        public final List<SkuAttr> getSkuAttrs() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "2094808448") ? (List) iSurgeon.surgeon$dispatch("2094808448", new Object[]{this}) : this.skuAttrs;
        }

        @Nullable
        public final String getSubOrderId() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1833423485") ? (String) iSurgeon.surgeon$dispatch("1833423485", new Object[]{this}) : this.subOrderId;
        }

        @Nullable
        public final String getTitle() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "301153786") ? (String) iSurgeon.surgeon$dispatch("301153786", new Object[]{this}) : this.title;
        }

        public final void setDisableConfirmDelivery(boolean z) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1273685536")) {
                iSurgeon.surgeon$dispatch("-1273685536", new Object[]{this, Boolean.valueOf(z)});
            } else {
                this.disableConfirmDelivery = z;
            }
        }

        public final void setImageUrl(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1854733002")) {
                iSurgeon.surgeon$dispatch("-1854733002", new Object[]{this, str});
            } else {
                this.imageUrl = str;
            }
        }

        public final void setPrice(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-277765269")) {
                iSurgeon.surgeon$dispatch("-277765269", new Object[]{this, str});
            } else {
                this.price = str;
            }
        }

        public final void setQuantity(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1200423711")) {
                iSurgeon.surgeon$dispatch("1200423711", new Object[]{this, str});
            } else {
                this.quantity = str;
            }
        }

        public final void setSelected(boolean z) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1349167377")) {
                iSurgeon.surgeon$dispatch("-1349167377", new Object[]{this, Boolean.valueOf(z)});
            } else {
                this.selected = z;
            }
        }

        public final void setSkuAttrs(@Nullable List<SkuAttr> list) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "25007180")) {
                iSurgeon.surgeon$dispatch("25007180", new Object[]{this, list});
            } else {
                this.skuAttrs = list;
            }
        }

        public final void setSubOrderId(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1108330239")) {
                iSurgeon.surgeon$dispatch("-1108330239", new Object[]{this, str});
            } else {
                this.subOrderId = str;
            }
        }

        public final void setTitle(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1057766980")) {
                iSurgeon.surgeon$dispatch("-1057766980", new Object[]{this, str});
            } else {
                this.title = str;
            }
        }
    }

    @Nullable
    public final String getAllText() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-907696995") ? (String) iSurgeon.surgeon$dispatch("-907696995", new Object[]{this}) : this.allText;
    }

    @Nullable
    public final String getConfirmText() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1207112380") ? (String) iSurgeon.surgeon$dispatch("1207112380", new Object[]{this}) : this.confirmText;
    }

    @Nullable
    public final String getOrderId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-630406216") ? (String) iSurgeon.surgeon$dispatch("-630406216", new Object[]{this}) : this.orderId;
    }

    @Nullable
    public final String getSelectTip() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2129882962") ? (String) iSurgeon.surgeon$dispatch("-2129882962", new Object[]{this}) : this.selectTip;
    }

    @Nullable
    public final List<SubOrderItem> getSubList() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1393057260") ? (List) iSurgeon.surgeon$dispatch("-1393057260", new Object[]{this}) : this.subList;
    }

    @Nullable
    public final String getTitle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1035551609") ? (String) iSurgeon.surgeon$dispatch("-1035551609", new Object[]{this}) : this.title;
    }

    public final void setAllText(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "309910649")) {
            iSurgeon.surgeon$dispatch("309910649", new Object[]{this, str});
        } else {
            this.allText = str;
        }
    }

    public final void setConfirmText(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "760794170")) {
            iSurgeon.surgeon$dispatch("760794170", new Object[]{this, str});
        } else {
            this.confirmText = str;
        }
    }

    public final void setOrderId(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "315990206")) {
            iSurgeon.surgeon$dispatch("315990206", new Object[]{this, str});
        } else {
            this.orderId = str;
        }
    }

    public final void setSelectTip(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "727900040")) {
            iSurgeon.surgeon$dispatch("727900040", new Object[]{this, str});
        } else {
            this.selectTip = str;
        }
    }

    public final void setSubList(@Nullable List<SubOrderItem> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1133155120")) {
            iSurgeon.surgeon$dispatch("-1133155120", new Object[]{this, list});
        } else {
            this.subList = list;
        }
    }

    public final void setTitle(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "454038735")) {
            iSurgeon.surgeon$dispatch("454038735", new Object[]{this, str});
        } else {
            this.title = str;
        }
    }
}
