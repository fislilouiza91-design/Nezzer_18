package com.aliexpress.module.product.service.pojo;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.apibase.pojo.Amount;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class ShippingInfo {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String allProductIdAndCount;
    private String cityId;
    private String cityName;
    private String country;
    public String extPrice;
    private boolean isSupportPickup;
    private boolean isSupportPostOffice;
    private String language;
    private Amount maxPrice;
    private Amount minPrice;
    private String productId;
    private String promotionTip;
    private String provinceId;
    private String provinceName;
    private String quantity;
    private String shipfromId;
    private UserSceneEnum userScene;

    public String getAllProductIdAndCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1142860106") ? (String) iSurgeon.surgeon$dispatch("-1142860106", new Object[]{this}) : this.allProductIdAndCount;
    }

    public String getCityId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1535161029") ? (String) iSurgeon.surgeon$dispatch("-1535161029", new Object[]{this}) : this.cityId;
    }

    public String getCityName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2045083285") ? (String) iSurgeon.surgeon$dispatch("-2045083285", new Object[]{this}) : this.cityName;
    }

    public String getCountry() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-632398569") ? (String) iSurgeon.surgeon$dispatch("-632398569", new Object[]{this}) : this.country;
    }

    public String getLanguage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "428361005") ? (String) iSurgeon.surgeon$dispatch("428361005", new Object[]{this}) : this.language;
    }

    public Amount getMaxPrice() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1348104973") ? (Amount) iSurgeon.surgeon$dispatch("1348104973", new Object[]{this}) : this.maxPrice;
    }

    public Amount getMinPrice() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "464526459") ? (Amount) iSurgeon.surgeon$dispatch("464526459", new Object[]{this}) : this.minPrice;
    }

    public String getProductId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1305072747") ? (String) iSurgeon.surgeon$dispatch("1305072747", new Object[]{this}) : this.productId;
    }

    public String getPromotionTip() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "4747725") ? (String) iSurgeon.surgeon$dispatch("4747725", new Object[]{this}) : this.promotionTip;
    }

    public String getProvinceId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1782925248") ? (String) iSurgeon.surgeon$dispatch("-1782925248", new Object[]{this}) : this.provinceId;
    }

    public String getProvinceName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "371670832") ? (String) iSurgeon.surgeon$dispatch("371670832", new Object[]{this}) : this.provinceName;
    }

    public String getQuantity() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-209420576") ? (String) iSurgeon.surgeon$dispatch("-209420576", new Object[]{this}) : this.quantity;
    }

    public String getShipfromId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "715781238") ? (String) iSurgeon.surgeon$dispatch("715781238", new Object[]{this}) : this.shipfromId;
    }

    public UserSceneEnum getUserScene() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1600945922") ? (UserSceneEnum) iSurgeon.surgeon$dispatch("1600945922", new Object[]{this}) : this.userScene;
    }

    public boolean isSupportPickup() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1897197660") ? ((Boolean) iSurgeon.surgeon$dispatch("-1897197660", new Object[]{this})).booleanValue() : this.isSupportPickup;
    }

    public boolean isSupportPostOffice() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1032733476") ? ((Boolean) iSurgeon.surgeon$dispatch("1032733476", new Object[]{this})).booleanValue() : this.isSupportPostOffice;
    }

    public void setAllProductIdAndCount(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2011235608")) {
            iSurgeon.surgeon$dispatch("-2011235608", new Object[]{this, str});
        } else {
            this.allProductIdAndCount = str;
        }
    }

    public void setCityId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1740443645")) {
            iSurgeon.surgeon$dispatch("-1740443645", new Object[]{this, str});
        } else {
            this.cityId = str;
        }
    }

    public void setCityName(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1144599763")) {
            iSurgeon.surgeon$dispatch("1144599763", new Object[]{this, str});
        } else {
            this.cityName = str;
        }
    }

    public void setCountry(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "254227263")) {
            iSurgeon.surgeon$dispatch("254227263", new Object[]{this, str});
        } else {
            this.country = str;
        }
    }

    public void setLanguage(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "511961425")) {
            iSurgeon.surgeon$dispatch("511961425", new Object[]{this, str});
        } else {
            this.language = str;
        }
    }

    public void setMaxPrice(Amount amount) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1177109917")) {
            iSurgeon.surgeon$dispatch("1177109917", new Object[]{this, amount});
        } else {
            this.maxPrice = amount;
        }
    }

    public void setMinPrice(Amount amount) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-444020241")) {
            iSurgeon.surgeon$dispatch("-444020241", new Object[]{this, amount});
        } else {
            this.minPrice = amount;
        }
    }

    public void setProductId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-162655381")) {
            iSurgeon.surgeon$dispatch("-162655381", new Object[]{this, str});
        } else {
            this.productId = str;
        }
    }

    public void setPromotionTip(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "545060529")) {
            iSurgeon.surgeon$dispatch("545060529", new Object[]{this, str});
        } else {
            this.promotionTip = str;
        }
    }

    public void setProvinceId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1545991266")) {
            iSurgeon.surgeon$dispatch("-1545991266", new Object[]{this, str});
        } else {
            this.provinceId = str;
        }
    }

    public void setProvinceName(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-965225042")) {
            iSurgeon.surgeon$dispatch("-965225042", new Object[]{this, str});
        } else {
            this.provinceName = str;
        }
    }

    public void setQuantity(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2079398402")) {
            iSurgeon.surgeon$dispatch("-2079398402", new Object[]{this, str});
        } else {
            this.quantity = str;
        }
    }

    public void setShipfromId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1395501528")) {
            iSurgeon.surgeon$dispatch("-1395501528", new Object[]{this, str});
        } else {
            this.shipfromId = str;
        }
    }

    public void setSupportPickup(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1484879276")) {
            iSurgeon.surgeon$dispatch("-1484879276", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.isSupportPickup = z12;
        }
    }

    public void setSupportPostOffice(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1012086484")) {
            iSurgeon.surgeon$dispatch("1012086484", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.isSupportPostOffice = z12;
        }
    }

    public void setUserScene(UserSceneEnum userSceneEnum) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2010886324")) {
            iSurgeon.surgeon$dispatch("2010886324", new Object[]{this, userSceneEnum});
        } else {
            this.userScene = userSceneEnum;
        }
    }
}
