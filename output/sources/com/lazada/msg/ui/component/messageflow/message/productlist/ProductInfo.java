package com.lazada.msg.ui.component.messageflow.message.productlist;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class ProductInfo implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String prodIconUrl;
    private String prodId;
    private String prodPriceStr;
    private String prodTitle;
    private String prodUrlForAPP;
    private String prodUrlForPC;

    public String getProdIconUrl() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1438505867") ? (String) iSurgeon.surgeon$dispatch("1438505867", new Object[]{this}) : this.prodIconUrl;
    }

    public String getProdId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-682514788") ? (String) iSurgeon.surgeon$dispatch("-682514788", new Object[]{this}) : this.prodId;
    }

    public String getProdPriceStr() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1670908759") ? (String) iSurgeon.surgeon$dispatch("-1670908759", new Object[]{this}) : this.prodPriceStr;
    }

    public String getProdTitle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2114658605") ? (String) iSurgeon.surgeon$dispatch("2114658605", new Object[]{this}) : this.prodTitle;
    }

    public String getProdUrlForAPP() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1686995140") ? (String) iSurgeon.surgeon$dispatch("-1686995140", new Object[]{this}) : this.prodUrlForAPP;
    }

    public String getProdUrlForPC() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-172086194") ? (String) iSurgeon.surgeon$dispatch("-172086194", new Object[]{this}) : this.prodUrlForPC;
    }

    public void setProdIconUrl(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-655942325")) {
            iSurgeon.surgeon$dispatch("-655942325", new Object[]{this, str});
        } else {
            this.prodIconUrl = str;
        }
    }

    public void setProdId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1078213950")) {
            iSurgeon.surgeon$dispatch("-1078213950", new Object[]{this, str});
        } else {
            this.prodId = str;
        }
    }

    public void setProdPriceStr(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "139317077")) {
            iSurgeon.surgeon$dispatch("139317077", new Object[]{this, str});
        } else {
            this.prodPriceStr = str;
        }
    }

    public void setProdTitle(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-835297559")) {
            iSurgeon.surgeon$dispatch("-835297559", new Object[]{this, str});
        } else {
            this.prodTitle = str;
        }
    }

    public void setProdUrlForAPP(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1669061818")) {
            iSurgeon.surgeon$dispatch("1669061818", new Object[]{this, str});
        } else {
            this.prodUrlForAPP = str;
        }
    }

    public void setProdUrlForPC(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-641823664")) {
            iSurgeon.surgeon$dispatch("-641823664", new Object[]{this, str});
        } else {
            this.prodUrlForPC = str;
        }
    }
}
