package com.aliexpress.android.aeaicart.types.collectbill;

import android.taobao.windvane.webview.c;
import androidx.credentials.d1;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.countrypickerv2.CyPrCtPickerV2ResultParams;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\tHÆ\u0003J;\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0003J\t\u0010\u001d\u001a\u00020\tHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000e¨\u0006\u001f"}, d2 = {"Lcom/aliexpress/android/aeaicart/types/collectbill/CollectBillItem;", "Ljava/io/Serializable;", "cartId", InitSecurityBridge.BLANK_STRING, "imageUrl", InitSecurityBridge.BLANK_STRING, "title", "price", "quantity", InitSecurityBridge.BLANK_STRING, "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "getCartId", "()J", "getImageUrl", "()Ljava/lang/String;", "getPrice", "getQuantity", "()I", "getTitle", "component1", "component2", "component3", "component4", "component5", "copy", "equals", InitSecurityBridge.BLANK_STRING, CyPrCtPickerV2ResultParams.TYPE_OTHER, InitSecurityBridge.BLANK_STRING, "hashCode", "toString", "harness-ae-ai-cart_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class CollectBillItem implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private final long cartId;

    @NotNull
    private final String imageUrl;

    @NotNull
    private final String price;
    private final int quantity;

    @NotNull
    private final String title;

    public CollectBillItem(long j, @NotNull String str, @NotNull String str2, @NotNull String str3, int i) {
        i.f(str, "imageUrl");
        i.f(str2, "title");
        i.f(str3, "price");
        this.cartId = j;
        this.imageUrl = str;
        this.title = str2;
        this.price = str3;
        this.quantity = i;
    }

    public static /* synthetic */ CollectBillItem copy$default(CollectBillItem collectBillItem, long j, String str, String str2, String str3, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            j = collectBillItem.cartId;
        }
        long j2 = j;
        if ((i2 & 2) != 0) {
            str = collectBillItem.imageUrl;
        }
        String str4 = str;
        if ((i2 & 4) != 0) {
            str2 = collectBillItem.title;
        }
        String str5 = str2;
        if ((i2 & 8) != 0) {
            str3 = collectBillItem.price;
        }
        String str6 = str3;
        if ((i2 & 16) != 0) {
            i = collectBillItem.quantity;
        }
        return collectBillItem.copy(j2, str4, str5, str6, i);
    }

    public final long component1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-822248570") ? ((Long) iSurgeon.surgeon$dispatch("-822248570", new Object[]{this})).longValue() : this.cartId;
    }

    @NotNull
    public final String component2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-213007153") ? (String) iSurgeon.surgeon$dispatch("-213007153", new Object[]{this}) : this.imageUrl;
    }

    @NotNull
    public final String component3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1656240") ? (String) iSurgeon.surgeon$dispatch("-1656240", new Object[]{this}) : this.title;
    }

    @NotNull
    public final String component4() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "209694673") ? (String) iSurgeon.surgeon$dispatch("209694673", new Object[]{this}) : this.price;
    }

    public final int component5() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-822129407") ? ((Integer) iSurgeon.surgeon$dispatch("-822129407", new Object[]{this})).intValue() : this.quantity;
    }

    @NotNull
    public final CollectBillItem copy(long cartId, @NotNull String imageUrl, @NotNull String title, @NotNull String price, int quantity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2119227431")) {
            return (CollectBillItem) iSurgeon.surgeon$dispatch("2119227431", new Object[]{this, Long.valueOf(cartId), imageUrl, title, price, Integer.valueOf(quantity)});
        }
        i.f(imageUrl, "imageUrl");
        i.f(title, "title");
        i.f(price, "price");
        return new CollectBillItem(cartId, imageUrl, title, price, quantity);
    }

    public boolean equals(@Nullable Object other) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1293516953")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1293516953", new Object[]{this, other})).booleanValue();
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof CollectBillItem)) {
            return false;
        }
        CollectBillItem collectBillItem = (CollectBillItem) other;
        return this.cartId == collectBillItem.cartId && i.a(this.imageUrl, collectBillItem.imageUrl) && i.a(this.title, collectBillItem.title) && i.a(this.price, collectBillItem.price) && this.quantity == collectBillItem.quantity;
    }

    public final long getCartId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1700087577") ? ((Long) iSurgeon.surgeon$dispatch("-1700087577", new Object[]{this})).longValue() : this.cartId;
    }

    @NotNull
    public final String getImageUrl() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "972960134") ? (String) iSurgeon.surgeon$dispatch("972960134", new Object[]{this}) : this.imageUrl;
    }

    @NotNull
    public final String getPrice() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "967585357") ? (String) iSurgeon.surgeon$dispatch("967585357", new Object[]{this}) : this.price;
    }

    public final int getQuantity() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2094225526") ? ((Integer) iSurgeon.surgeon$dispatch("2094225526", new Object[]{this})).intValue() : this.quantity;
    }

    @NotNull
    public final String getTitle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1496613340") ? (String) iSurgeon.surgeon$dispatch("1496613340", new Object[]{this}) : this.title;
    }

    public int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-15458018")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-15458018", new Object[]{this})).intValue();
        }
        long j = this.cartId;
        return d1.a(d1.a(d1.a(((int) (j ^ (j >>> 32))) * 31, 31, this.imageUrl), 31, this.title), 31, this.price) + this.quantity;
    }

    @NotNull
    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-332643674")) {
            return (String) iSurgeon.surgeon$dispatch("-332643674", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("CollectBillItem(cartId=");
        sb.append(this.cartId);
        sb.append(", imageUrl=");
        sb.append(this.imageUrl);
        sb.append(", title=");
        sb.append(this.title);
        sb.append(", price=");
        sb.append(this.price);
        sb.append(", quantity=");
        return c.a(sb, this.quantity, ')');
    }

    public /* synthetic */ CollectBillItem(long j, String str, String str2, String str3, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, (i2 & 2) != 0 ? InitSecurityBridge.BLANK_STRING : str, (i2 & 4) != 0 ? InitSecurityBridge.BLANK_STRING : str2, (i2 & 8) != 0 ? InitSecurityBridge.BLANK_STRING : str3, (i2 & 16) != 0 ? 1 : i);
    }
}
