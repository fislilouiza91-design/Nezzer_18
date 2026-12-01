package com.aliexpress.module.shopcart.addOnMiniCart.api.pojo.result.common.item;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.shopcart.addOnMiniCart.api.pojo.result.common.Amount;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class ItemBigPromo implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public Boolean atCartList;
    public Boolean bigPromo;
    public Boolean bigPromoActive;
    public Amount bigPromoPrice;
    public Boolean bigPromoWarmUp;
    public Boolean preSale;
    public Amount preSalePrice;

    public ItemBigPromo() {
        Boolean bool = Boolean.FALSE;
        this.bigPromo = bool;
        this.bigPromoActive = bool;
        this.bigPromoWarmUp = bool;
        this.atCartList = bool;
    }

    public Boolean getAtCartList() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1370281619") ? (Boolean) iSurgeon.surgeon$dispatch("-1370281619", new Object[]{this}) : this.atCartList;
    }

    public Boolean getBigPromo() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1617285009") ? (Boolean) iSurgeon.surgeon$dispatch("-1617285009", new Object[]{this}) : this.bigPromo;
    }

    public Boolean getBigPromoActive() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1670485833") ? (Boolean) iSurgeon.surgeon$dispatch("1670485833", new Object[]{this}) : this.bigPromoActive;
    }

    public Amount getBigPromoPrice() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-896606605") ? (Amount) iSurgeon.surgeon$dispatch("-896606605", new Object[]{this}) : this.bigPromoPrice;
    }

    public Boolean getBigPromoWarmUp() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1809204879") ? (Boolean) iSurgeon.surgeon$dispatch("1809204879", new Object[]{this}) : this.bigPromoWarmUp;
    }

    public Boolean getPreSale() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "516908444") ? (Boolean) iSurgeon.surgeon$dispatch("516908444", new Object[]{this}) : this.preSale;
    }

    public Amount getPreSalePrice() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-241200416") ? (Amount) iSurgeon.surgeon$dispatch("-241200416", new Object[]{this}) : this.preSalePrice;
    }

    public void setAtCartList(Boolean bool) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1798196631")) {
            iSurgeon.surgeon$dispatch("-1798196631", new Object[]{this, bool});
        } else {
            this.atCartList = bool;
        }
    }

    public void setBigPromo(Boolean bool) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-530620761")) {
            iSurgeon.surgeon$dispatch("-530620761", new Object[]{this, bool});
        } else {
            this.bigPromo = bool;
        }
    }

    public void setBigPromoActive(Boolean bool) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "558078477")) {
            iSurgeon.surgeon$dispatch("558078477", new Object[]{this, bool});
        } else {
            this.bigPromoActive = bool;
        }
    }

    public void setBigPromoPrice(Amount amount) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2125821849")) {
            iSurgeon.surgeon$dispatch("-2125821849", new Object[]{this, amount});
        } else {
            this.bigPromoPrice = amount;
        }
    }

    public void setBigPromoWarmUp(Boolean bool) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "563401607")) {
            iSurgeon.surgeon$dispatch("563401607", new Object[]{this, bool});
        } else {
            this.bigPromoWarmUp = bool;
        }
    }

    public void setPreSale(Boolean bool) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1007223422")) {
            iSurgeon.surgeon$dispatch("-1007223422", new Object[]{this, bool});
        } else {
            this.preSale = bool;
        }
    }

    public void setPreSalePrice(Amount amount) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "369609218")) {
            iSurgeon.surgeon$dispatch("369609218", new Object[]{this, amount});
        } else {
            this.preSalePrice = amount;
        }
    }
}
