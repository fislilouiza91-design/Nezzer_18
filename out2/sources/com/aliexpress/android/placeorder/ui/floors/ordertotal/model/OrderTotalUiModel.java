package com.aliexpress.android.placeorder.ui.floors.ordertotal.model;

import android.taobao.windvane.embed.a;
import androidx.credentials.d1;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.types.ordertotal.UtParams;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.countrypickerv2.CyPrCtPickerV2ResultParams;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BI\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0002\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0007HÆ\u0003J\u000f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\fHÆ\u0003JM\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fHÆ\u0001J\u0013\u0010\u001f\u001a\u00020\u00072\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006$"}, d2 = {"Lcom/aliexpress/android/placeorder/ui/floors/ordertotal/model/OrderTotalUiModel;", InitSecurityBridge.BLANK_STRING, "payText", InitSecurityBridge.BLANK_STRING, "placeOrderText", "payButtonColor", "payAvailable", InitSecurityBridge.BLANK_STRING, "priceRows", InitSecurityBridge.BLANK_STRING, "Lcom/aliexpress/android/placeorder/ui/floors/ordertotal/model/PriceRowUiModel;", "utParams", "Lcom/aliexpress/android/placeorder/types/ordertotal/UtParams;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/util/List;Lcom/aliexpress/android/placeorder/types/ordertotal/UtParams;)V", "getPayAvailable", "()Z", "getPayButtonColor", "()Ljava/lang/String;", "getPayText", "getPlaceOrderText", "getPriceRows", "()Ljava/util/List;", "getUtParams", "()Lcom/aliexpress/android/placeorder/types/ordertotal/UtParams;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", CyPrCtPickerV2ResultParams.TYPE_OTHER, "hashCode", InitSecurityBridge.BLANK_STRING, "toString", "harness-placeorder_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class OrderTotalUiModel {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private final boolean payAvailable;

    @NotNull
    private final String payButtonColor;

    @NotNull
    private final String payText;

    @NotNull
    private final String placeOrderText;

    @NotNull
    private final List<PriceRowUiModel> priceRows;

    @Nullable
    private final UtParams utParams;

    public OrderTotalUiModel() {
        this(null, null, null, false, null, null, 63, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrderTotalUiModel copy$default(OrderTotalUiModel orderTotalUiModel, String str, String str2, String str3, boolean z, List list, UtParams utParams, int i, Object obj) {
        if ((i & 1) != 0) {
            str = orderTotalUiModel.payText;
        }
        if ((i & 2) != 0) {
            str2 = orderTotalUiModel.placeOrderText;
        }
        if ((i & 4) != 0) {
            str3 = orderTotalUiModel.payButtonColor;
        }
        if ((i & 8) != 0) {
            z = orderTotalUiModel.payAvailable;
        }
        if ((i & 16) != 0) {
            list = orderTotalUiModel.priceRows;
        }
        if ((i & 32) != 0) {
            utParams = orderTotalUiModel.utParams;
        }
        List list2 = list;
        UtParams utParams2 = utParams;
        return orderTotalUiModel.copy(str, str2, str3, z, list2, utParams2);
    }

    @NotNull
    public final String component1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "261259224") ? (String) iSurgeon.surgeon$dispatch("261259224", new Object[]{this}) : this.payText;
    }

    @NotNull
    public final String component2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "472610137") ? (String) iSurgeon.surgeon$dispatch("472610137", new Object[]{this}) : this.placeOrderText;
    }

    @NotNull
    public final String component3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "683961050") ? (String) iSurgeon.surgeon$dispatch("683961050", new Object[]{this}) : this.payButtonColor;
    }

    public final boolean component4() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1212998935") ? ((Boolean) iSurgeon.surgeon$dispatch("-1212998935", new Object[]{this})).booleanValue() : this.payAvailable;
    }

    @NotNull
    public final List<PriceRowUiModel> component5() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "841044611") ? (List) iSurgeon.surgeon$dispatch("841044611", new Object[]{this}) : this.priceRows;
    }

    @Nullable
    public final UtParams component6() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1193625573") ? (UtParams) iSurgeon.surgeon$dispatch("1193625573", new Object[]{this}) : this.utParams;
    }

    @NotNull
    public final OrderTotalUiModel copy(@NotNull String payText, @NotNull String placeOrderText, @NotNull String payButtonColor, boolean payAvailable, @NotNull List<PriceRowUiModel> priceRows, @Nullable UtParams utParams) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1708874675")) {
            return (OrderTotalUiModel) iSurgeon.surgeon$dispatch("-1708874675", new Object[]{this, payText, placeOrderText, payButtonColor, Boolean.valueOf(payAvailable), priceRows, utParams});
        }
        i.f(payText, "payText");
        i.f(placeOrderText, "placeOrderText");
        i.f(payButtonColor, "payButtonColor");
        i.f(priceRows, "priceRows");
        return new OrderTotalUiModel(payText, placeOrderText, payButtonColor, payAvailable, priceRows, utParams);
    }

    public boolean equals(@Nullable Object other) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-699946211")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-699946211", new Object[]{this, other})).booleanValue();
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrderTotalUiModel)) {
            return false;
        }
        OrderTotalUiModel orderTotalUiModel = (OrderTotalUiModel) other;
        return i.a(this.payText, orderTotalUiModel.payText) && i.a(this.placeOrderText, orderTotalUiModel.placeOrderText) && i.a(this.payButtonColor, orderTotalUiModel.payButtonColor) && this.payAvailable == orderTotalUiModel.payAvailable && i.a(this.priceRows, orderTotalUiModel.priceRows) && i.a(this.utParams, orderTotalUiModel.utParams);
    }

    public final boolean getPayAvailable() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "760296795") ? ((Boolean) iSurgeon.surgeon$dispatch("760296795", new Object[]{this})).booleanValue() : this.payAvailable;
    }

    @NotNull
    public final String getPayButtonColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2042712207") ? (String) iSurgeon.surgeon$dispatch("-2042712207", new Object[]{this}) : this.payButtonColor;
    }

    @NotNull
    public final String getPayText() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2093847741") ? (String) iSurgeon.surgeon$dispatch("-2093847741", new Object[]{this}) : this.payText;
    }

    @NotNull
    public final String getPlaceOrderText() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-316309828") ? (String) iSurgeon.surgeon$dispatch("-316309828", new Object[]{this}) : this.placeOrderText;
    }

    @NotNull
    public final List<PriceRowUiModel> getPriceRows() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "844676215") ? (List) iSurgeon.surgeon$dispatch("844676215", new Object[]{this}) : this.priceRows;
    }

    @Nullable
    public final UtParams getUtParams() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-379186539") ? (UtParams) iSurgeon.surgeon$dispatch("-379186539", new Object[]{this}) : this.utParams;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r2v6, types: [int] */
    public int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-985696044")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-985696044", new Object[]{this})).intValue();
        }
        int iA = d1.a(d1.a(this.payText.hashCode() * 31, 31, this.placeOrderText), 31, this.payButtonColor);
        boolean z = this.payAvailable;
        int iB = a.b((iA + (z ? 1 : z)) * 31, 31, this.priceRows);
        UtParams utParams = this.utParams;
        return iB + (utParams != null ? utParams.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "888180144")) {
            return (String) iSurgeon.surgeon$dispatch("888180144", new Object[]{this});
        }
        return "OrderTotalUiModel(payText=" + this.payText + ", placeOrderText=" + this.placeOrderText + ", payButtonColor=" + this.payButtonColor + ", payAvailable=" + this.payAvailable + ", priceRows=" + this.priceRows + ", utParams=" + this.utParams + ')';
    }

    public OrderTotalUiModel(@NotNull String str, @NotNull String str2, @NotNull String str3, boolean z, @NotNull List<PriceRowUiModel> list, @Nullable UtParams utParams) {
        i.f(str, "payText");
        i.f(str2, "placeOrderText");
        i.f(str3, "payButtonColor");
        i.f(list, "priceRows");
        this.payText = str;
        this.placeOrderText = str2;
        this.payButtonColor = str3;
        this.payAvailable = z;
        this.priceRows = list;
        this.utParams = utParams;
    }

    public OrderTotalUiModel(String str, String str2, String str3, boolean z, List list, UtParams utParams, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "Pay now" : str, (i & 2) != 0 ? "Place order" : str2, (i & 4) != 0 ? "#F00633" : str3, (i & 8) != 0 ? true : z, (i & 16) != 0 ? EmptyList.INSTANCE : list, (i & 32) != 0 ? null : utParams);
    }
}
