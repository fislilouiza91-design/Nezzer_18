package com.aliexpress.module.placeorder.biz.components.shipping_option.data;

import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class ProductInfoExt implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @JSONField(alternateNames = {"itemCount"}, name = "productCount")
    private long productCount = 1;

    @JSONField(alternateNames = {"itemId"}, name = "productId")
    @Nullable
    private String productId;

    @JSONField(alternateNames = {"itemMaxLimit"}, name = "productMaxLimit")
    @Nullable
    private String productMaxLimit;

    @Nullable
    private POAmount sellingAmount;

    @Nullable
    private String shipFromCountry;

    @Nullable
    private String shipFromID;

    @Nullable
    private String shopCartId;

    public long getProductCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "842700155") ? ((Long) iSurgeon.surgeon$dispatch("842700155", new Object[]{this})).longValue() : this.productCount;
    }

    @Nullable
    public String getProductId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1279170777") ? (String) iSurgeon.surgeon$dispatch("-1279170777", new Object[]{this}) : this.productId;
    }

    @Nullable
    public String getProductMaxLimit() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-199470077") ? (String) iSurgeon.surgeon$dispatch("-199470077", new Object[]{this}) : this.productMaxLimit;
    }

    @Nullable
    public POAmount getSellingAmount() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "932139202") ? (POAmount) iSurgeon.surgeon$dispatch("932139202", new Object[]{this}) : this.sellingAmount;
    }

    @Nullable
    public String getShipFromCountry() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "71043309") ? (String) iSurgeon.surgeon$dispatch("71043309", new Object[]{this}) : this.shipFromCountry;
    }

    @Nullable
    public String getShipFromID() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1252285126") ? (String) iSurgeon.surgeon$dispatch("-1252285126", new Object[]{this}) : this.shipFromID;
    }

    @Nullable
    public String getShopCartId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "469715082") ? (String) iSurgeon.surgeon$dispatch("469715082", new Object[]{this}) : this.shopCartId;
    }

    public void setProductCount(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1189796055")) {
            iSurgeon.surgeon$dispatch("-1189796055", new Object[]{this, Long.valueOf(j12)});
        } else {
            this.productCount = j12;
        }
    }

    public void setProductId(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1330173999")) {
            iSurgeon.surgeon$dispatch("1330173999", new Object[]{this, str});
        } else {
            this.productId = str;
        }
    }

    public void setProductMaxLimit(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1606791725")) {
            iSurgeon.surgeon$dispatch("-1606791725", new Object[]{this, str});
        } else {
            this.productMaxLimit = str;
        }
    }

    public void setSellingAmount(@Nullable POAmount pOAmount) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1387162096")) {
            iSurgeon.surgeon$dispatch("1387162096", new Object[]{this, pOAmount});
        } else {
            this.sellingAmount = pOAmount;
        }
    }

    public void setShipFromCountry(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1810811351")) {
            iSurgeon.surgeon$dispatch("-1810811351", new Object[]{this, str});
        } else {
            this.shipFromCountry = str;
        }
    }

    public void setShipFromID(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2018950628")) {
            iSurgeon.surgeon$dispatch("2018950628", new Object[]{this, str});
        } else {
            this.shipFromID = str;
        }
    }

    public void setShopCartId(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-433617772")) {
            iSurgeon.surgeon$dispatch("-433617772", new Object[]{this, str});
        } else {
            this.shopCartId = str;
        }
    }
}
