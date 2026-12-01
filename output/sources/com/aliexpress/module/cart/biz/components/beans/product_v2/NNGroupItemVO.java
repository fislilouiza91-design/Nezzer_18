package com.aliexpress.module.cart.biz.components.beans.product_v2;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class NNGroupItemVO implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String blankActionUrl;
    private String blankImgUrl;
    private List<ItemActionList> itemActionList;
    private String thresholdCount;
    private String tip;

    public static class ItemActionList implements Serializable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        private String imgUrl;
        private String itemUrl;

        public String getImgUrl() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1128030425") ? (String) iSurgeon.surgeon$dispatch("-1128030425", new Object[]{this}) : this.imgUrl;
        }

        public String getItemUrl() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-30550409") ? (String) iSurgeon.surgeon$dispatch("-30550409", new Object[]{this}) : this.itemUrl;
        }

        public void setImgUrl(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2004296809")) {
                iSurgeon.surgeon$dispatch("-2004296809", new Object[]{this, str});
            } else {
                this.imgUrl = str;
            }
        }

        public void setItemUrl(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1731651039")) {
                iSurgeon.surgeon$dispatch("1731651039", new Object[]{this, str});
            } else {
                this.itemUrl = str;
            }
        }
    }

    public String getBlankActionUrl() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1724350079") ? (String) iSurgeon.surgeon$dispatch("1724350079", new Object[]{this}) : this.blankActionUrl;
    }

    public String getBlankImgUrl() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "942312572") ? (String) iSurgeon.surgeon$dispatch("942312572", new Object[]{this}) : this.blankImgUrl;
    }

    public List<ItemActionList> getItemActionList() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "405165672") ? (List) iSurgeon.surgeon$dispatch("405165672", new Object[]{this}) : this.itemActionList;
    }

    public String getThresholdCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1512560642") ? (String) iSurgeon.surgeon$dispatch("-1512560642", new Object[]{this}) : this.thresholdCount;
    }

    public String getTip() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "778287479") ? (String) iSurgeon.surgeon$dispatch("778287479", new Object[]{this}) : this.tip;
    }

    public void setBlankActionUrl(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1496829121")) {
            iSurgeon.surgeon$dispatch("-1496829121", new Object[]{this, str});
        } else {
            this.blankActionUrl = str;
        }
    }

    public void setBlankImgUrl(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1141934714")) {
            iSurgeon.surgeon$dispatch("1141934714", new Object[]{this, str});
        } else {
            this.blankImgUrl = str;
        }
    }

    public void setItemActionList(List<ItemActionList> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "978661732")) {
            iSurgeon.surgeon$dispatch("978661732", new Object[]{this, list});
        } else {
            this.itemActionList = list;
        }
    }

    public void setThresholdCount(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1238153632")) {
            iSurgeon.surgeon$dispatch("1238153632", new Object[]{this, str});
        } else {
            this.thresholdCount = str;
        }
    }

    public void setTip(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-224343841")) {
            iSurgeon.surgeon$dispatch("-224343841", new Object[]{this, str});
        } else {
            this.tip = str;
        }
    }
}
