package com.aliexpress.android.placeorder.types;

import android.taobao.windvane.extra.uc.m;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.countrypickerv2.CyPrCtPickerV2ResultParams;
import java.io.Serializable;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B[\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0018\b\u0002\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\t¢\u0006\u0002\u0010\u000bJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0019\u0010\u0019\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\tHÆ\u0003J_\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\u0018\b\u0002\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\tHÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\nHÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R!\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000f¨\u0006!"}, d2 = {"Lcom/aliexpress/android/placeorder/types/BuyItem;", "Ljava/io/Serializable;", "cartId", InitSecurityBridge.BLANK_STRING, "itemId", "quantity", "skuId", "deliveryOption", "attrs", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "getAttrs", "()Ljava/util/Map;", "getCartId", "()Ljava/lang/String;", "getDeliveryOption", "getItemId", "getQuantity", "getSkuId", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", InitSecurityBridge.BLANK_STRING, CyPrCtPickerV2ResultParams.TYPE_OTHER, "hashCode", InitSecurityBridge.BLANK_STRING, "toString", "harness-placeorder_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class BuyItem implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private final Map<String, Object> attrs;

    @Nullable
    private final String cartId;

    @Nullable
    private final String deliveryOption;

    @Nullable
    private final String itemId;

    @Nullable
    private final String quantity;

    @Nullable
    private final String skuId;

    public BuyItem() {
        this(null, null, null, null, null, null, 63, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BuyItem copy$default(BuyItem buyItem, String str, String str2, String str3, String str4, String str5, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            str = buyItem.cartId;
        }
        if ((i & 2) != 0) {
            str2 = buyItem.itemId;
        }
        if ((i & 4) != 0) {
            str3 = buyItem.quantity;
        }
        if ((i & 8) != 0) {
            str4 = buyItem.skuId;
        }
        if ((i & 16) != 0) {
            str5 = buyItem.deliveryOption;
        }
        if ((i & 32) != 0) {
            map = buyItem.attrs;
        }
        String str6 = str5;
        Map map2 = map;
        return buyItem.copy(str, str2, str3, str4, str6, map2);
    }

    @Nullable
    public final String component1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-817762373") ? (String) iSurgeon.surgeon$dispatch("-817762373", new Object[]{this}) : this.cartId;
    }

    @Nullable
    public final String component2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-606411460") ? (String) iSurgeon.surgeon$dispatch("-606411460", new Object[]{this}) : this.itemId;
    }

    @Nullable
    public final String component3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-395060547") ? (String) iSurgeon.surgeon$dispatch("-395060547", new Object[]{this}) : this.quantity;
    }

    @Nullable
    public final String component4() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-183709634") ? (String) iSurgeon.surgeon$dispatch("-183709634", new Object[]{this}) : this.skuId;
    }

    @Nullable
    public final String component5() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "27641279") ? (String) iSurgeon.surgeon$dispatch("27641279", new Object[]{this}) : this.deliveryOption;
    }

    @Nullable
    public final Map<String, Object> component6() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "86232981") ? (Map) iSurgeon.surgeon$dispatch("86232981", new Object[]{this}) : this.attrs;
    }

    @NotNull
    public final BuyItem copy(@Nullable String cartId, @Nullable String itemId, @Nullable String quantity, @Nullable String skuId, @Nullable String deliveryOption, @Nullable Map<String, ? extends Object> attrs) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-48663818") ? (BuyItem) iSurgeon.surgeon$dispatch("-48663818", new Object[]{this, cartId, itemId, quantity, skuId, deliveryOption, attrs}) : new BuyItem(cartId, itemId, quantity, skuId, deliveryOption, attrs);
    }

    public boolean equals(@Nullable Object other) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1880227354")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1880227354", new Object[]{this, other})).booleanValue();
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof BuyItem)) {
            return false;
        }
        BuyItem buyItem = (BuyItem) other;
        return i.a(this.cartId, buyItem.cartId) && i.a(this.itemId, buyItem.itemId) && i.a(this.quantity, buyItem.quantity) && i.a(this.skuId, buyItem.skuId) && i.a(this.deliveryOption, buyItem.deliveryOption) && i.a(this.attrs, buyItem.attrs);
    }

    @Nullable
    public final Map<String, Object> getAttrs() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1409865954") ? (Map) iSurgeon.surgeon$dispatch("1409865954", new Object[]{this}) : this.attrs;
    }

    @Nullable
    public final String getCartId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1458143744") ? (String) iSurgeon.surgeon$dispatch("-1458143744", new Object[]{this}) : this.cartId;
    }

    @Nullable
    public final String getDeliveryOption() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2139705810") ? (String) iSurgeon.surgeon$dispatch("-2139705810", new Object[]{this}) : this.deliveryOption;
    }

    @Nullable
    public final String getItemId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1336625741") ? (String) iSurgeon.surgeon$dispatch("-1336625741", new Object[]{this}) : this.itemId;
    }

    @Nullable
    public final String getQuantity() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1841348688") ? (String) iSurgeon.surgeon$dispatch("-1841348688", new Object[]{this}) : this.quantity;
    }

    @Nullable
    public final String getSkuId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1902392759") ? (String) iSurgeon.surgeon$dispatch("-1902392759", new Object[]{this}) : this.skuId;
    }

    public int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1333697071")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1333697071", new Object[]{this})).intValue();
        }
        String str = this.cartId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.itemId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.quantity;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.skuId;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.deliveryOption;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Map<String, Object> map = this.attrs;
        return iHashCode5 + (map != null ? map.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-730817965")) {
            return (String) iSurgeon.surgeon$dispatch("-730817965", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("BuyItem(cartId=");
        sb.append(this.cartId);
        sb.append(", itemId=");
        sb.append(this.itemId);
        sb.append(", quantity=");
        sb.append(this.quantity);
        sb.append(", skuId=");
        sb.append(this.skuId);
        sb.append(", deliveryOption=");
        sb.append(this.deliveryOption);
        sb.append(", attrs=");
        return m.b(sb, this.attrs, ')');
    }

    public BuyItem(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable Map<String, ? extends Object> map) {
        this.cartId = str;
        this.itemId = str2;
        this.quantity = str3;
        this.skuId = str4;
        this.deliveryOption = str5;
        this.attrs = map;
    }

    public /* synthetic */ BuyItem(String str, String str2, String str3, String str4, String str5, Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? null : map);
    }
}
