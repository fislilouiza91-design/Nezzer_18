package com.aliexpress.android.placeorder.types;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.io.Serializable;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0010\t\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 12\u00020\u0001:\u00012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR$\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\nR$\u0010\u000e\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u0006\u001a\u0004\b\u000f\u0010\b\"\u0004\b\u0010\u0010\nR$\u0010\u0011\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0006\u001a\u0004\b\u0012\u0010\b\"\u0004\b\u0013\u0010\nR$\u0010\u0014\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0006\u001a\u0004\b\u0015\u0010\b\"\u0004\b\u0016\u0010\nR$\u0010\u0017\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0006\u001a\u0004\b\u0018\u0010\b\"\u0004\b\u0019\u0010\nR$\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R$\u0010!\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\u0006\u001a\u0004\b\"\u0010\b\"\u0004\b#\u0010\nR$\u0010$\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010\u0006\u001a\u0004\b%\u0010\b\"\u0004\b&\u0010\nR$\u0010'\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010\u0006\u001a\u0004\b(\u0010\b\"\u0004\b)\u0010\nR$\u0010+\u001a\u0004\u0018\u00010*8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100¨\u00063"}, d2 = {"Lcom/aliexpress/android/placeorder/types/PickUpPointData;", "Ljava/io/Serializable;", "<init>", "()V", InitSecurityBridge.BLANK_STRING, "pointPrefix", "Ljava/lang/String;", "getPointPrefix", "()Ljava/lang/String;", "setPointPrefix", "(Ljava/lang/String;)V", "pointName", "getPointName", "setPointName", "pointAddress", "getPointAddress", "setPointAddress", "pointId", "getPointId", "setPointId", "pointAddressSnapshotId", "getPointAddressSnapshotId", "setPointAddressSnapshotId", "selectPointUrl", "getSelectPointUrl", "setSelectPointUrl", InitSecurityBridge.BLANK_STRING, "homeAddressId", "Ljava/lang/Long;", "getHomeAddressId", "()Ljava/lang/Long;", "setHomeAddressId", "(Ljava/lang/Long;)V", "expressCode", "getExpressCode", "setExpressCode", "hitHomeDeliveryText", "getHitHomeDeliveryText", "setHitHomeDeliveryText", "toastString", "getToastString", "setToastString", "Lcom/aliexpress/android/placeorder/types/WithUtParams$UtParams;", "utParams", "Lcom/aliexpress/android/placeorder/types/WithUtParams$UtParams;", "getUtParams", "()Lcom/aliexpress/android/placeorder/types/WithUtParams$UtParams;", "setUtParams", "(Lcom/aliexpress/android/placeorder/types/WithUtParams$UtParams;)V", "Companion", "a", "harness-placeorder_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class PickUpPointData implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final long serialVersionUID = 1;

    @Nullable
    private String expressCode;

    @Nullable
    private String hitHomeDeliveryText;

    @Nullable
    private Long homeAddressId;

    @Nullable
    private String pointAddress;

    @Nullable
    private String pointAddressSnapshotId;

    @Nullable
    private String pointId;

    @Nullable
    private String pointName;

    @Nullable
    private String pointPrefix;

    @Nullable
    private String selectPointUrl;

    @Nullable
    private String toastString;

    @androidx.annotation.Nullable
    @Nullable
    private WithUtParams.UtParams utParams;

    @Nullable
    public final String getExpressCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1784473235") ? (String) iSurgeon.surgeon$dispatch("1784473235", new Object[]{this}) : this.expressCode;
    }

    @Nullable
    public final String getHitHomeDeliveryText() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1395074423") ? (String) iSurgeon.surgeon$dispatch("-1395074423", new Object[]{this}) : this.hitHomeDeliveryText;
    }

    @Nullable
    public final Long getHomeAddressId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-205935909") ? (Long) iSurgeon.surgeon$dispatch("-205935909", new Object[]{this}) : this.homeAddressId;
    }

    @Nullable
    public final String getPointAddress() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-569622108") ? (String) iSurgeon.surgeon$dispatch("-569622108", new Object[]{this}) : this.pointAddress;
    }

    @Nullable
    public final String getPointAddressSnapshotId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "649861891") ? (String) iSurgeon.surgeon$dispatch("649861891", new Object[]{this}) : this.pointAddressSnapshotId;
    }

    @Nullable
    public final String getPointId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "437949025") ? (String) iSurgeon.surgeon$dispatch("437949025", new Object[]{this}) : this.pointId;
    }

    @Nullable
    public final String getPointName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "33101073") ? (String) iSurgeon.surgeon$dispatch("33101073", new Object[]{this}) : this.pointName;
    }

    @Nullable
    public final String getPointPrefix() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1763631320") ? (String) iSurgeon.surgeon$dispatch("1763631320", new Object[]{this}) : this.pointPrefix;
    }

    @Nullable
    public final String getSelectPointUrl() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-641553029") ? (String) iSurgeon.surgeon$dispatch("-641553029", new Object[]{this}) : this.selectPointUrl;
    }

    @Nullable
    public final String getToastString() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1453196626") ? (String) iSurgeon.surgeon$dispatch("-1453196626", new Object[]{this}) : this.toastString;
    }

    @Nullable
    public final WithUtParams.UtParams getUtParams() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-939602787") ? (WithUtParams.UtParams) iSurgeon.surgeon$dispatch("-939602787", new Object[]{this}) : this.utParams;
    }

    public final void setExpressCode(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1479111491")) {
            iSurgeon.surgeon$dispatch("1479111491", new Object[]{this, str});
        } else {
            this.expressCode = str;
        }
    }

    public final void setHitHomeDeliveryText(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1377055245")) {
            iSurgeon.surgeon$dispatch("1377055245", new Object[]{this, str});
        } else {
            this.hitHomeDeliveryText = str;
        }
    }

    public final void setHomeAddressId(@Nullable Long l) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1198242885")) {
            iSurgeon.surgeon$dispatch("1198242885", new Object[]{this, l});
        } else {
            this.homeAddressId = l;
        }
    }

    public final void setPointAddress(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-80535110")) {
            iSurgeon.surgeon$dispatch("-80535110", new Object[]{this, str});
        } else {
            this.pointAddress = str;
        }
    }

    public final void setPointAddressSnapshotId(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "119698235")) {
            iSurgeon.surgeon$dispatch("119698235", new Object[]{this, str});
        } else {
            this.pointAddressSnapshotId = str;
        }
    }

    public final void setPointId(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-924735691")) {
            iSurgeon.surgeon$dispatch("-924735691", new Object[]{this, str});
        } else {
            this.pointId = str;
        }
    }

    public final void setPointName(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-939071611")) {
            iSurgeon.surgeon$dispatch("-939071611", new Object[]{this, str});
        } else {
            this.pointName = str;
        }
    }

    public final void setPointPrefix(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "833012126")) {
            iSurgeon.surgeon$dispatch("833012126", new Object[]{this, str});
        } else {
            this.pointPrefix = str;
        }
    }

    public final void setSelectPointUrl(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1825381437")) {
            iSurgeon.surgeon$dispatch("-1825381437", new Object[]{this, str});
        } else {
            this.selectPointUrl = str;
        }
    }

    public final void setToastString(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-104406392")) {
            iSurgeon.surgeon$dispatch("-104406392", new Object[]{this, str});
        } else {
            this.toastString = str;
        }
    }

    public final void setUtParams(@Nullable WithUtParams.UtParams utParams) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1227912861")) {
            iSurgeon.surgeon$dispatch("-1227912861", new Object[]{this, utParams});
        } else {
            this.utParams = utParams;
        }
    }
}
