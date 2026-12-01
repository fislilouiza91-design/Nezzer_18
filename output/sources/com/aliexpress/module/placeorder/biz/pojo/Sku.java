package com.aliexpress.module.placeorder.biz.pojo;

import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class Sku implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private String brand;

    @Nullable
    private String brandId;

    @Nullable
    private String channelCode;

    @Nullable
    private String featureText;

    @JSONField(alternateNames = {"imageUrl"}, name = "pictureUrl")
    @Nullable
    private String pictureUrl;

    @Nullable
    private String productVariant;

    @Nullable
    private String shipFromCountry;

    @Nullable
    private String shipFromId;

    @Nullable
    private String skuId;

    @Nullable
    private String skuInfo;

    @Nullable
    public String getBrand() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2078293359") ? (String) iSurgeon.surgeon$dispatch("2078293359", new Object[]{this}) : this.brand;
    }

    @Nullable
    public String getBrandId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "69599786") ? (String) iSurgeon.surgeon$dispatch("69599786", new Object[]{this}) : this.brandId;
    }

    @Nullable
    public String getChannelCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1770295096") ? (String) iSurgeon.surgeon$dispatch("1770295096", new Object[]{this}) : this.channelCode;
    }

    @Nullable
    public String getFeatureText() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1822497643") ? (String) iSurgeon.surgeon$dispatch("1822497643", new Object[]{this}) : this.featureText;
    }

    @Nullable
    public String getPictureUrl() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1507923807") ? (String) iSurgeon.surgeon$dispatch("1507923807", new Object[]{this}) : this.pictureUrl;
    }

    @Nullable
    public String getProductVariant() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1349402012") ? (String) iSurgeon.surgeon$dispatch("-1349402012", new Object[]{this}) : this.productVariant;
    }

    @Nullable
    public String getShipFromCountry() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-567068712") ? (String) iSurgeon.surgeon$dispatch("-567068712", new Object[]{this}) : this.shipFromCountry;
    }

    @Nullable
    public String getShipFromId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2010529679") ? (String) iSurgeon.surgeon$dispatch("2010529679", new Object[]{this}) : this.shipFromId;
    }

    @Nullable
    public String getSkuId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1181322624") ? (String) iSurgeon.surgeon$dispatch("-1181322624", new Object[]{this}) : this.skuId;
    }

    @Nullable
    public String getSkuInfo() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1523311635") ? (String) iSurgeon.surgeon$dispatch("1523311635", new Object[]{this}) : this.skuInfo;
    }

    public void setBrand(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1801015065")) {
            iSurgeon.surgeon$dispatch("-1801015065", new Object[]{this, str});
        } else {
            this.brand = str;
        }
    }

    public void setBrandId(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "541339788")) {
            iSurgeon.surgeon$dispatch("541339788", new Object[]{this, str});
        } else {
            this.brandId = str;
        }
    }

    public void setChannelCode(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1039589182")) {
            iSurgeon.surgeon$dispatch("1039589182", new Object[]{this, str});
        } else {
            this.channelCode = str;
        }
    }

    public void setFeatureText(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1637099157")) {
            iSurgeon.surgeon$dispatch("-1637099157", new Object[]{this, str});
        } else {
            this.featureText = str;
        }
    }

    public void setPictureUrl(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1686081631")) {
            iSurgeon.surgeon$dispatch("1686081631", new Object[]{this, str});
        } else {
            this.pictureUrl = str;
        }
    }

    public void setProductVariant(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2001103866")) {
            iSurgeon.surgeon$dispatch("2001103866", new Object[]{this, str});
        } else {
            this.productVariant = str;
        }
    }

    public void setShipFromCountry(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-117447522")) {
            iSurgeon.surgeon$dispatch("-117447522", new Object[]{this, str});
        } else {
            this.shipFromCountry = str;
        }
    }

    public void setShipFromId(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "86994479")) {
            iSurgeon.surgeon$dispatch("86994479", new Object[]{this, str});
        } else {
            this.shipFromId = str;
        }
    }

    public void setSkuId(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "230104566")) {
            iSurgeon.surgeon$dispatch("230104566", new Object[]{this, str});
        } else {
            this.skuId = str;
        }
    }

    public void setSkuInfo(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1638233149")) {
            iSurgeon.surgeon$dispatch("-1638233149", new Object[]{this, str});
        } else {
            this.skuInfo = str;
        }
    }
}
