package com.aliexpress.android.moduleaisku.data.model.promotionbanner;

import androidx.annotation.Nullable;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AISkuPromotionBannerInfo implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public Boolean activityProduct;
    private int activityStatus;
    private AISkuBackground background;
    public JSONObject discountTips;
    private AISkuEndTimer endTimer;

    @Nullable
    public JSONObject extMap;

    @Nullable
    public String originalPriceFontColor;
    private String priceAreaColor;
    private AISkuSaleText saleText;
    public JSONObject separator;
    private AISkuSlogan slogan;
    private List<AISkuSupplementaryList> supplementaryList;
    private AISkuSlogan warmupSlogan;

    public int getActivityStatus() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1843348159") ? ((Integer) iSurgeon.surgeon$dispatch("1843348159", new Object[]{this})).intValue() : this.activityStatus;
    }

    public AISkuBackground getBackground() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1423678557") ? (AISkuBackground) iSurgeon.surgeon$dispatch("-1423678557", new Object[]{this}) : this.background;
    }

    public AISkuEndTimer getEndTimer() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1979167957") ? (AISkuEndTimer) iSurgeon.surgeon$dispatch("-1979167957", new Object[]{this}) : this.endTimer;
    }

    @Nullable
    public String getOriginalPriceFontColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-415758033") ? (String) iSurgeon.surgeon$dispatch("-415758033", new Object[]{this}) : this.originalPriceFontColor;
    }

    public String getPriceAreaColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2042151680") ? (String) iSurgeon.surgeon$dispatch("-2042151680", new Object[]{this}) : this.priceAreaColor;
    }

    public AISkuSaleText getSaleText() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1579108695") ? (AISkuSaleText) iSurgeon.surgeon$dispatch("1579108695", new Object[]{this}) : this.saleText;
    }

    public AISkuSlogan getSlogan() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1986514243") ? (AISkuSlogan) iSurgeon.surgeon$dispatch("1986514243", new Object[]{this}) : this.slogan;
    }

    public List<AISkuSupplementaryList> getSupplementaryList() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1380124183") ? (List) iSurgeon.surgeon$dispatch("1380124183", new Object[]{this}) : this.supplementaryList;
    }

    public AISkuSlogan getWarmupSlogan() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1682361533") ? (AISkuSlogan) iSurgeon.surgeon$dispatch("-1682361533", new Object[]{this}) : this.warmupSlogan;
    }

    public void setActivityStatus(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-449508413")) {
            iSurgeon.surgeon$dispatch("-449508413", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.activityStatus = i;
        }
    }

    public void setBackground(AISkuBackground aISkuBackground) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1978084383")) {
            iSurgeon.surgeon$dispatch("-1978084383", new Object[]{this, aISkuBackground});
        } else {
            this.background = aISkuBackground;
        }
    }

    public void setEndTimer(AISkuEndTimer aISkuEndTimer) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "592313633")) {
            iSurgeon.surgeon$dispatch("592313633", new Object[]{this, aISkuEndTimer});
        } else {
            this.endTimer = aISkuEndTimer;
        }
    }

    public void setOriginalPriceFontColor(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1445218959")) {
            iSurgeon.surgeon$dispatch("1445218959", new Object[]{this, str});
        } else {
            this.originalPriceFontColor = str;
        }
    }

    public void setPriceAreaColor(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2000700638")) {
            iSurgeon.surgeon$dispatch("2000700638", new Object[]{this, str});
        } else {
            this.priceAreaColor = str;
        }
    }

    public void setSaleText(AISkuSaleText aISkuSaleText) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1087912161")) {
            iSurgeon.surgeon$dispatch("1087912161", new Object[]{this, aISkuSaleText});
        } else {
            this.saleText = aISkuSaleText;
        }
    }

    public void setSlogan(AISkuSlogan aISkuSlogan) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2095401119")) {
            iSurgeon.surgeon$dispatch("-2095401119", new Object[]{this, aISkuSlogan});
        } else {
            this.slogan = aISkuSlogan;
        }
    }

    public void setSupplementaryList(List<AISkuSupplementaryList> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1021536813")) {
            iSurgeon.surgeon$dispatch("1021536813", new Object[]{this, list});
        } else {
            this.supplementaryList = list;
        }
    }

    public void setWarmupSlogan(AISkuSlogan aISkuSlogan) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1649829791")) {
            iSurgeon.surgeon$dispatch("-1649829791", new Object[]{this, aISkuSlogan});
        } else {
            this.warmupSlogan = aISkuSlogan;
        }
    }
}
