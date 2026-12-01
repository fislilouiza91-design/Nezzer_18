package com.aliexpress.android.placeorder.types.shipping.usshipping;

import androidx.annotation.Nullable;
import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.types.WithUtParams;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class ShippingOption extends WithUtParams implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    @JSONField(alternateNames = {"allItemIdAndCountStr"}, name = "allProductIdAndCountStr")
    private String allProductIdAndCountStr;

    @Nullable
    private String cornerMode;

    @Nullable
    @JSONField(name = "deliveryAddressExt")
    private DeliveryAddressInfoExt deliveryAddressInfoExt;

    @Nullable
    @JSONField(name = "freightExt")
    private String freightExt;

    @Nullable
    @JSONField(alternateNames = {"itemExt"}, name = "productExt")
    private ProductInfoExt productInfoExt;

    @Nullable
    @JSONField(name = "selectedFreightService")
    private FreightInfo selectedFreightService;

    @Nullable
    public String getAllProductIdAndCountStr() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "327872073") ? (String) iSurgeon.surgeon$dispatch("327872073", new Object[]{this}) : this.allProductIdAndCountStr;
    }

    @Nullable
    public String getCornerMode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "705396789") ? (String) iSurgeon.surgeon$dispatch("705396789", new Object[]{this}) : this.cornerMode;
    }

    @Nullable
    public DeliveryAddressInfoExt getDeliveryAddressInfoExt() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1452635023") ? (DeliveryAddressInfoExt) iSurgeon.surgeon$dispatch("-1452635023", new Object[]{this}) : this.deliveryAddressInfoExt;
    }

    @Nullable
    public String getFreightExt() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1608468613") ? (String) iSurgeon.surgeon$dispatch("-1608468613", new Object[]{this}) : this.freightExt;
    }

    @Nullable
    public ProductInfoExt getProductInfoExt() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1383821359") ? (ProductInfoExt) iSurgeon.surgeon$dispatch("-1383821359", new Object[]{this}) : this.productInfoExt;
    }

    @Nullable
    public FreightInfo getSelectedFreightService() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "686801895") ? (FreightInfo) iSurgeon.surgeon$dispatch("686801895", new Object[]{this}) : this.selectedFreightService;
    }

    public void setAllProductIdAndCountStr(@org.jetbrains.annotations.Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2075316147")) {
            iSurgeon.surgeon$dispatch("-2075316147", new Object[]{this, str});
        } else {
            this.allProductIdAndCountStr = str;
        }
    }

    public void setCornerMode(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1717419447")) {
            iSurgeon.surgeon$dispatch("-1717419447", new Object[]{this, str});
        } else {
            this.cornerMode = str;
        }
    }

    public void setDeliveryAddressInfoExt(@org.jetbrains.annotations.Nullable DeliveryAddressInfoExt deliveryAddressInfoExt) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1404771985")) {
            iSurgeon.surgeon$dispatch("-1404771985", new Object[]{this, deliveryAddressInfoExt});
        } else {
            this.deliveryAddressInfoExt = deliveryAddressInfoExt;
        }
    }

    public void setFreightExt(@org.jetbrains.annotations.Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-432802877")) {
            iSurgeon.surgeon$dispatch("-432802877", new Object[]{this, str});
        } else {
            this.freightExt = str;
        }
    }

    public void setProductInfoExt(@org.jetbrains.annotations.Nullable ProductInfoExt productInfoExt) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-303056755")) {
            iSurgeon.surgeon$dispatch("-303056755", new Object[]{this, productInfoExt});
        } else {
            this.productInfoExt = productInfoExt;
        }
    }

    public void setSelectedFreightService(@org.jetbrains.annotations.Nullable FreightInfo freightInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-223393897")) {
            iSurgeon.surgeon$dispatch("-223393897", new Object[]{this, freightInfo});
        } else {
            this.selectedFreightService = freightInfo;
        }
    }
}
