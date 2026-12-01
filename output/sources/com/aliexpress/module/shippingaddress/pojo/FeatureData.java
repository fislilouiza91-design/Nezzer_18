package com.aliexpress.module.shippingaddress.pojo;

import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0011\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001e\u0010\f\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\u0006\"\u0004\b\r\u0010\bR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0011\"\u0004\b\u0016\u0010\u0013R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0011\"\u0004\b\u0019\u0010\u0013R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0011\"\u0004\b\u001c\u0010\u0013R\u001a\u0010\u001d\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0006\"\u0004\b\u001f\u0010\b¨\u0006 "}, d2 = {"Lcom/aliexpress/module/shippingaddress/pojo/FeatureData;", "Ljava/io/Serializable;", "()V", "anchorToPassportFormWhenAppear", "", "getAnchorToPassportFormWhenAppear", "()Z", "setAnchorToPassportFormWhenAppear", "(Z)V", "fromOrder", "getFromOrder", "setFromOrder", "isShipTo", "setShipTo", "shipToCityId", "", "getShipToCityId", "()Ljava/lang/String;", "setShipToCityId", "(Ljava/lang/String;)V", "shipToCityName", "getShipToCityName", "setShipToCityName", "shipToProvinceId", "getShipToProvinceId", "setShipToProvinceId", "shipToProvinceName", "getShipToProvinceName", "setShipToProvinceName", "showPassportForm", "getShowPassportForm", "setShowPassportForm", "module-shipping-address_release"}, k = 1, mv = {1, 4, 2})
public final class FeatureData implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private boolean anchorToPassportFormWhenAppear;
    private boolean fromOrder;

    @JSONField(name = "isShipTo")
    private boolean isShipTo = true;

    @Nullable
    private String shipToCityId;

    @Nullable
    private String shipToCityName;

    @Nullable
    private String shipToProvinceId;

    @Nullable
    private String shipToProvinceName;
    private boolean showPassportForm;

    public final boolean getAnchorToPassportFormWhenAppear() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1119688304") ? ((Boolean) iSurgeon.surgeon$dispatch("1119688304", new Object[]{this})).booleanValue() : this.anchorToPassportFormWhenAppear;
    }

    public final boolean getFromOrder() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1316103785") ? ((Boolean) iSurgeon.surgeon$dispatch("1316103785", new Object[]{this})).booleanValue() : this.fromOrder;
    }

    @Nullable
    public final String getShipToCityId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "569570076") ? (String) iSurgeon.surgeon$dispatch("569570076", new Object[]{this}) : this.shipToCityId;
    }

    @Nullable
    public final String getShipToCityName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1966879500") ? (String) iSurgeon.surgeon$dispatch("1966879500", new Object[]{this}) : this.shipToCityName;
    }

    @Nullable
    public final String getShipToProvinceId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1127646625") ? (String) iSurgeon.surgeon$dispatch("1127646625", new Object[]{this}) : this.shipToProvinceId;
    }

    @Nullable
    public final String getShipToProvinceName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1407531089") ? (String) iSurgeon.surgeon$dispatch("1407531089", new Object[]{this}) : this.shipToProvinceName;
    }

    public final boolean getShowPassportForm() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-296963758") ? ((Boolean) iSurgeon.surgeon$dispatch("-296963758", new Object[]{this})).booleanValue() : this.showPassportForm;
    }

    public final boolean isShipTo() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1674869750") ? ((Boolean) iSurgeon.surgeon$dispatch("1674869750", new Object[]{this})).booleanValue() : this.isShipTo;
    }

    public final void setAnchorToPassportFormWhenAppear(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "12866548")) {
            iSurgeon.surgeon$dispatch("12866548", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.anchorToPassportFormWhenAppear = z12;
        }
    }

    public final void setFromOrder(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "313114499")) {
            iSurgeon.surgeon$dispatch("313114499", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.fromOrder = z12;
        }
    }

    public final void setShipTo(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "18374294")) {
            iSurgeon.surgeon$dispatch("18374294", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.isShipTo = z12;
        }
    }

    public final void setShipToCityId(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "874684226")) {
            iSurgeon.surgeon$dispatch("874684226", new Object[]{this, str});
        } else {
            this.shipToCityId = str;
        }
    }

    public final void setShipToCityName(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1726615634")) {
            iSurgeon.surgeon$dispatch("1726615634", new Object[]{this, str});
        } else {
            this.shipToCityName = str;
        }
    }

    public final void setShipToProvinceId(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-574487715")) {
            iSurgeon.surgeon$dispatch("-574487715", new Object[]{this, str});
        } else {
            this.shipToProvinceId = str;
        }
    }

    public final void setShipToProvinceName(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "641784237")) {
            iSurgeon.surgeon$dispatch("641784237", new Object[]{this, str});
        } else {
            this.shipToProvinceName = str;
        }
    }

    public final void setShowPassportForm(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1436375634")) {
            iSurgeon.surgeon$dispatch("1436375634", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.showPassportForm = z12;
        }
    }
}
