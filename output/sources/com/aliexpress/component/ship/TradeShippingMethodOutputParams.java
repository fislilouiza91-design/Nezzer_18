package com.aliexpress.component.ship;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class TradeShippingMethodOutputParams implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public boolean isProductSelected;
    public String newCountry;
    public int newQuantity;
    public String newServiceGroupName;
    public String newServiceName;
    public String oldCountry;
    public int oldQuantity;
    public String oldServiceGroupName;
    public String oldServiceName;
    public String productId;
    public String selectedShopcartIds;
    public String shipFromId;
    public String shopCartId;

    public TradeShippingMethodOutputParams(String str, String str2, String str3, String str4, String str5, String str6, int i12, int i13, String str7, String str8, boolean z12) {
        this.shopCartId = str;
        this.selectedShopcartIds = str2;
        this.productId = str3;
        this.shipFromId = str4;
        this.oldCountry = str5;
        this.newCountry = str6;
        this.oldQuantity = i12;
        this.newQuantity = i13;
        this.oldServiceName = str7;
        this.newServiceName = str8;
        this.isProductSelected = z12;
    }

    public boolean getIsProductSelected() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1544475670") ? ((Boolean) iSurgeon.surgeon$dispatch("1544475670", new Object[]{this})).booleanValue() : this.isProductSelected;
    }

    public String getNewCountry() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1333258466") ? (String) iSurgeon.surgeon$dispatch("-1333258466", new Object[]{this}) : this.newCountry;
    }

    public int getNewQuantity() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1164749382") ? ((Integer) iSurgeon.surgeon$dispatch("-1164749382", new Object[]{this})).intValue() : this.newQuantity;
    }

    public String getNewServiceGroupName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-834103389") ? (String) iSurgeon.surgeon$dispatch("-834103389", new Object[]{this}) : this.newServiceGroupName;
    }

    public String getNewServiceName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2012880152") ? (String) iSurgeon.surgeon$dispatch("-2012880152", new Object[]{this}) : this.newServiceName;
    }

    public String getOldCountry() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-220170697") ? (String) iSurgeon.surgeon$dispatch("-220170697", new Object[]{this}) : this.oldCountry;
    }

    public int getOldQuantity() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1881733421") ? ((Integer) iSurgeon.surgeon$dispatch("-1881733421", new Object[]{this})).intValue() : this.oldQuantity;
    }

    public String getOldServiceGroupName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-887675734") ? (String) iSurgeon.surgeon$dispatch("-887675734", new Object[]{this}) : this.oldServiceGroupName;
    }

    public String getOldServiceName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "444009857") ? (String) iSurgeon.surgeon$dispatch("444009857", new Object[]{this}) : this.oldServiceName;
    }

    public String getProductId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-677629672") ? (String) iSurgeon.surgeon$dispatch("-677629672", new Object[]{this}) : this.productId;
    }

    public String getSelectedShopcartIds() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1694645099") ? (String) iSurgeon.surgeon$dispatch("-1694645099", new Object[]{this}) : this.selectedShopcartIds;
    }

    public String getShipFromId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1611085431") ? (String) iSurgeon.surgeon$dispatch("-1611085431", new Object[]{this}) : this.shipFromId;
    }

    public String getShopCartId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1937620153") ? (String) iSurgeon.surgeon$dispatch("1937620153", new Object[]{this}) : this.shopCartId;
    }

    public void setNewServiceGroupName(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1587288115")) {
            iSurgeon.surgeon$dispatch("1587288115", new Object[]{this, str});
        } else {
            this.newServiceGroupName = str;
        }
    }

    public void setOldServiceGroupName(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-73454580")) {
            iSurgeon.surgeon$dispatch("-73454580", new Object[]{this, str});
        } else {
            this.oldServiceGroupName = str;
        }
    }
}
