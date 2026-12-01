package com.aliexpress.android.moduleaisku.data.model;

import aa0.z0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaisku.legacy.detail.data.productdetail.GalaxySKUPrice;
import com.aliexpress.android.moduleaisku.legacy.detail.data.sku.GalaxySKUPropertyValue;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.countrypickerv2.CyPrCtPickerV2ResultParams;
import java.io.Serializable;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0005¢\u0006\u0002\u0010\u0007J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0018\u0010\u000e\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\tJ.\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0012\b\u0002\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u001d\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0019"}, d2 = {"Lcom/aliexpress/android/moduleaisku/data/model/AISkuBackPdpSkuData;", "Ljava/io/Serializable;", "skuPrice", "Lcom/aliexpress/android/moduleaisku/legacy/detail/data/productdetail/GalaxySKUPrice;", "selectedSkuArray", InitSecurityBridge.BLANK_STRING, "Lcom/aliexpress/android/moduleaisku/legacy/detail/data/sku/GalaxySKUPropertyValue;", "(Lcom/aliexpress/android/moduleaisku/legacy/detail/data/productdetail/GalaxySKUPrice;[Lcom/aliexpress/android/moduleaisku/legacy/detail/data/sku/GalaxySKUPropertyValue;)V", "getSelectedSkuArray", "()[Lcom/aliexpress/android/moduleaisku/legacy/detail/data/sku/GalaxySKUPropertyValue;", "[Lcom/aliexpress/android/moduleaisku/legacy/detail/data/sku/GalaxySKUPropertyValue;", "getSkuPrice", "()Lcom/aliexpress/android/moduleaisku/legacy/detail/data/productdetail/GalaxySKUPrice;", "component1", "component2", "copy", "(Lcom/aliexpress/android/moduleaisku/legacy/detail/data/productdetail/GalaxySKUPrice;[Lcom/aliexpress/android/moduleaisku/legacy/detail/data/sku/GalaxySKUPropertyValue;)Lcom/aliexpress/android/moduleaisku/data/model/AISkuBackPdpSkuData;", "equals", InitSecurityBridge.BLANK_STRING, CyPrCtPickerV2ResultParams.TYPE_OTHER, InitSecurityBridge.BLANK_STRING, "hashCode", InitSecurityBridge.BLANK_STRING, "toString", InitSecurityBridge.BLANK_STRING, "module-aisku_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class AISkuBackPdpSkuData implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private final GalaxySKUPropertyValue[] selectedSkuArray;

    @Nullable
    private final GalaxySKUPrice skuPrice;

    public AISkuBackPdpSkuData(@Nullable GalaxySKUPrice galaxySKUPrice, @Nullable GalaxySKUPropertyValue[] galaxySKUPropertyValueArr) {
        this.skuPrice = galaxySKUPrice;
        this.selectedSkuArray = galaxySKUPropertyValueArr;
    }

    public static /* synthetic */ AISkuBackPdpSkuData copy$default(AISkuBackPdpSkuData aISkuBackPdpSkuData, GalaxySKUPrice galaxySKUPrice, GalaxySKUPropertyValue[] galaxySKUPropertyValueArr, int i, Object obj) {
        if ((i & 1) != 0) {
            galaxySKUPrice = aISkuBackPdpSkuData.skuPrice;
        }
        if ((i & 2) != 0) {
            galaxySKUPropertyValueArr = aISkuBackPdpSkuData.selectedSkuArray;
        }
        return aISkuBackPdpSkuData.copy(galaxySKUPrice, galaxySKUPropertyValueArr);
    }

    @Nullable
    public final GalaxySKUPrice component1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "590338883") ? (GalaxySKUPrice) iSurgeon.surgeon$dispatch("590338883", new Object[]{this}) : this.skuPrice;
    }

    @Nullable
    public final GalaxySKUPropertyValue[] component2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "679345049") ? (GalaxySKUPropertyValue[]) iSurgeon.surgeon$dispatch("679345049", new Object[]{this}) : this.selectedSkuArray;
    }

    @NotNull
    public final AISkuBackPdpSkuData copy(@Nullable GalaxySKUPrice skuPrice, @Nullable GalaxySKUPropertyValue[] selectedSkuArray) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1454037247") ? (AISkuBackPdpSkuData) iSurgeon.surgeon$dispatch("-1454037247", new Object[]{this, skuPrice, selectedSkuArray}) : new AISkuBackPdpSkuData(skuPrice, selectedSkuArray);
    }

    public boolean equals(@Nullable Object other) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "207630132")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("207630132", new Object[]{this, other})).booleanValue();
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof AISkuBackPdpSkuData)) {
            return false;
        }
        AISkuBackPdpSkuData aISkuBackPdpSkuData = (AISkuBackPdpSkuData) other;
        return i.a(this.skuPrice, aISkuBackPdpSkuData.skuPrice) && i.a(this.selectedSkuArray, aISkuBackPdpSkuData.selectedSkuArray);
    }

    @Nullable
    public final GalaxySKUPropertyValue[] getSelectedSkuArray() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1302035515") ? (GalaxySKUPropertyValue[]) iSurgeon.surgeon$dispatch("-1302035515", new Object[]{this}) : this.selectedSkuArray;
    }

    @Nullable
    public final GalaxySKUPrice getSkuPrice() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "376873805") ? (GalaxySKUPrice) iSurgeon.surgeon$dispatch("376873805", new Object[]{this}) : this.skuPrice;
    }

    public int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1836649195")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1836649195", new Object[]{this})).intValue();
        }
        GalaxySKUPrice galaxySKUPrice = this.skuPrice;
        int iHashCode = (galaxySKUPrice == null ? 0 : galaxySKUPrice.hashCode()) * 31;
        GalaxySKUPropertyValue[] galaxySKUPropertyValueArr = this.selectedSkuArray;
        return iHashCode + (galaxySKUPropertyValueArr != null ? Arrays.hashCode(galaxySKUPropertyValueArr) : 0);
    }

    @NotNull
    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1041724295")) {
            return (String) iSurgeon.surgeon$dispatch("-1041724295", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("AISkuBackPdpSkuData(skuPrice=");
        sb.append(this.skuPrice);
        sb.append(", selectedSkuArray=");
        return z0.b(sb, Arrays.toString(this.selectedSkuArray), ')');
    }
}
