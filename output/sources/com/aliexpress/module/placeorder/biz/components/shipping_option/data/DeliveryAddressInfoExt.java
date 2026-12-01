package com.aliexpress.module.placeorder.biz.components.shipping_option.data;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class DeliveryAddressInfoExt implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private String addressType;

    @Nullable
    private String selectedServiceGroupName;

    @Nullable
    private String shipToCity;

    @Nullable
    private String shipToCityId;

    @Nullable
    private String shipToCountry;

    @Nullable
    private String shipToProvince;

    @Nullable
    private String shipToProvinceId;
    private boolean supportPickup;
    private boolean supportPostOffice;

    @Nullable
    public String getAddressType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1220974458") ? (String) iSurgeon.surgeon$dispatch("1220974458", new Object[]{this}) : this.addressType;
    }

    @Nullable
    public String getSelectedServiceGroupName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1347782") ? (String) iSurgeon.surgeon$dispatch("-1347782", new Object[]{this}) : this.selectedServiceGroupName;
    }

    @Nullable
    public String getShipToCity() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-329205460") ? (String) iSurgeon.surgeon$dispatch("-329205460", new Object[]{this}) : this.shipToCity;
    }

    @Nullable
    public String getShipToCityId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1450607271") ? (String) iSurgeon.surgeon$dispatch("1450607271", new Object[]{this}) : this.shipToCityId;
    }

    @Nullable
    public String getShipToCountry() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1732105515") ? (String) iSurgeon.surgeon$dispatch("1732105515", new Object[]{this}) : this.shipToCountry;
    }

    @Nullable
    public String getShipToProvince() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1463225201") ? (String) iSurgeon.surgeon$dispatch("1463225201", new Object[]{this}) : this.shipToProvince;
    }

    @Nullable
    public String getShipToProvinceId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1694586796") ? (String) iSurgeon.surgeon$dispatch("1694586796", new Object[]{this}) : this.shipToProvinceId;
    }

    public boolean isSupportPickup() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2043860657") ? ((Boolean) iSurgeon.surgeon$dispatch("-2043860657", new Object[]{this})).booleanValue() : this.supportPickup;
    }

    public boolean isSupportPostOffice() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "763727695") ? ((Boolean) iSurgeon.surgeon$dispatch("763727695", new Object[]{this})).booleanValue() : this.supportPostOffice;
    }

    public void setAddressType(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1190518588")) {
            iSurgeon.surgeon$dispatch("1190518588", new Object[]{this, str});
        } else {
            this.addressType = str;
        }
    }

    public void setSelectedServiceGroupName(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1472370916")) {
            iSurgeon.surgeon$dispatch("1472370916", new Object[]{this, str});
        } else {
            this.selectedServiceGroupName = str;
        }
    }

    public void setShipToCity(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "569649202")) {
            iSurgeon.surgeon$dispatch("569649202", new Object[]{this, str});
        } else {
            this.shipToCity = str;
        }
    }

    public void setShipToCityId(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1877933801")) {
            iSurgeon.surgeon$dispatch("-1877933801", new Object[]{this, str});
        } else {
            this.shipToCityId = str;
        }
    }

    public void setShipToCountry(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "286999723")) {
            iSurgeon.surgeon$dispatch("286999723", new Object[]{this, str});
        } else {
            this.shipToCountry = str;
        }
    }

    public void setShipToProvince(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1001765747")) {
            iSurgeon.surgeon$dispatch("-1001765747", new Object[]{this, str});
        } else {
            this.shipToProvince = str;
        }
    }

    public void setShipToProvinceId(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-179211598")) {
            iSurgeon.surgeon$dispatch("-179211598", new Object[]{this, str});
        } else {
            this.shipToProvinceId = str;
        }
    }

    public void setSupportPickup(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-694098625")) {
            iSurgeon.surgeon$dispatch("-694098625", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.supportPickup = z12;
        }
    }

    public void setSupportPostOffice(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "195568703")) {
            iSurgeon.surgeon$dispatch("195568703", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.supportPostOffice = z12;
        }
    }
}
