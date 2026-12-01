package com.aliexpress.android.moduleaisku.data.model;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.countrypickerv2.CyPrCtPickerV2ResultParams;
import com.aliexpress.component.ship.service.pojo.SelectedShippingInfo;
import d20.c;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0012\b\u0002\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0013\u0010\f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0005HÆ\u0003J)\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0012\b\u0002\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001b\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0016"}, d2 = {"Lcom/aliexpress/android/moduleaisku/data/model/AISkuShippingResponseData;", "Ljava/io/Serializable;", "selectedShippingInfo", "Lcom/aliexpress/component/ship/service/pojo/SelectedShippingInfo;", "shippingDataList", InitSecurityBridge.BLANK_STRING, "(Lcom/aliexpress/component/ship/service/pojo/SelectedShippingInfo;Ljava/util/List;)V", "getSelectedShippingInfo", "()Lcom/aliexpress/component/ship/service/pojo/SelectedShippingInfo;", "getShippingDataList", "()Ljava/util/List;", "component1", "component2", "copy", "equals", InitSecurityBridge.BLANK_STRING, CyPrCtPickerV2ResultParams.TYPE_OTHER, InitSecurityBridge.BLANK_STRING, "hashCode", InitSecurityBridge.BLANK_STRING, "toString", InitSecurityBridge.BLANK_STRING, "module-aisku_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class AISkuShippingResponseData implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private final SelectedShippingInfo selectedShippingInfo;

    @Nullable
    private final List<SelectedShippingInfo> shippingDataList;

    /* JADX WARN: Multi-variable type inference failed */
    public AISkuShippingResponseData() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AISkuShippingResponseData copy$default(AISkuShippingResponseData aISkuShippingResponseData, SelectedShippingInfo selectedShippingInfo, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            selectedShippingInfo = aISkuShippingResponseData.selectedShippingInfo;
        }
        if ((i & 2) != 0) {
            list = aISkuShippingResponseData.shippingDataList;
        }
        return aISkuShippingResponseData.copy(selectedShippingInfo, list);
    }

    @Nullable
    public final SelectedShippingInfo component1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-178409613") ? (SelectedShippingInfo) iSurgeon.surgeon$dispatch("-178409613", new Object[]{this}) : this.selectedShippingInfo;
    }

    @Nullable
    public final List<SelectedShippingInfo> component2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1635966160") ? (List) iSurgeon.surgeon$dispatch("1635966160", new Object[]{this}) : this.shippingDataList;
    }

    @NotNull
    public final AISkuShippingResponseData copy(@Nullable SelectedShippingInfo selectedShippingInfo, @Nullable List<SelectedShippingInfo> shippingDataList) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1274144162") ? (AISkuShippingResponseData) iSurgeon.surgeon$dispatch("-1274144162", new Object[]{this, selectedShippingInfo, shippingDataList}) : new AISkuShippingResponseData(selectedShippingInfo, shippingDataList);
    }

    public boolean equals(@Nullable Object other) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1045088653")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1045088653", new Object[]{this, other})).booleanValue();
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof AISkuShippingResponseData)) {
            return false;
        }
        AISkuShippingResponseData aISkuShippingResponseData = (AISkuShippingResponseData) other;
        return i.a(this.selectedShippingInfo, aISkuShippingResponseData.selectedShippingInfo) && i.a(this.shippingDataList, aISkuShippingResponseData.shippingDataList);
    }

    @Nullable
    public final SelectedShippingInfo getSelectedShippingInfo() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-384914772") ? (SelectedShippingInfo) iSurgeon.surgeon$dispatch("-384914772", new Object[]{this}) : this.selectedShippingInfo;
    }

    @Nullable
    public final List<SelectedShippingInfo> getShippingDataList() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1338488587") ? (List) iSurgeon.surgeon$dispatch("-1338488587", new Object[]{this}) : this.shippingDataList;
    }

    public int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-760383676")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-760383676", new Object[]{this})).intValue();
        }
        SelectedShippingInfo selectedShippingInfo = this.selectedShippingInfo;
        int iHashCode = (selectedShippingInfo == null ? 0 : selectedShippingInfo.hashCode()) * 31;
        List<SelectedShippingInfo> list = this.shippingDataList;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-850313920")) {
            return (String) iSurgeon.surgeon$dispatch("-850313920", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("AISkuShippingResponseData(selectedShippingInfo=");
        sb.append(this.selectedShippingInfo);
        sb.append(", shippingDataList=");
        return c.a(sb, this.shippingDataList, ')');
    }

    public AISkuShippingResponseData(@Nullable SelectedShippingInfo selectedShippingInfo, @Nullable List<SelectedShippingInfo> list) {
        this.selectedShippingInfo = selectedShippingInfo;
        this.shippingDataList = list;
    }

    public /* synthetic */ AISkuShippingResponseData(SelectedShippingInfo selectedShippingInfo, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : selectedShippingInfo, (i & 2) != 0 ? null : list);
    }
}
