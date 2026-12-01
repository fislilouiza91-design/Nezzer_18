package com.aliexpress.module.placeorder.biz.pojo;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class Price implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private String code;

    @Nullable
    private Long coinNumber;

    @Nullable
    private CssStyle cssStyle;

    @Nullable
    private String currency;

    @Nullable
    private String formatPriceInfo;

    @Nullable
    private String formattedAmount;
    public String formattedOriginalAmount;

    @Nullable
    private String icon;

    @Nullable
    private TagInfo tagInfo;

    @Nullable
    private String value;

    @Nullable
    public String getCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1458734735") ? (String) iSurgeon.surgeon$dispatch("1458734735", new Object[]{this}) : this.code;
    }

    @Nullable
    public Long getCoinNumber() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1977136239") ? (Long) iSurgeon.surgeon$dispatch("-1977136239", new Object[]{this}) : this.coinNumber;
    }

    @Nullable
    public CssStyle getCssStyle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1785226452") ? (CssStyle) iSurgeon.surgeon$dispatch("-1785226452", new Object[]{this}) : this.cssStyle;
    }

    @Nullable
    public String getCurrency() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-351286477") ? (String) iSurgeon.surgeon$dispatch("-351286477", new Object[]{this}) : this.currency;
    }

    @Nullable
    public String getFormatPriceInfo() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1781898892") ? (String) iSurgeon.surgeon$dispatch("-1781898892", new Object[]{this}) : this.formatPriceInfo;
    }

    @Nullable
    public String getFormattedAmount() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-784714680") ? (String) iSurgeon.surgeon$dispatch("-784714680", new Object[]{this}) : this.formattedAmount;
    }

    @Nullable
    public String getIcon() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-37202149") ? (String) iSurgeon.surgeon$dispatch("-37202149", new Object[]{this}) : this.icon;
    }

    @Nullable
    public TagInfo getTagInfo() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1245231512") ? (TagInfo) iSurgeon.surgeon$dispatch("-1245231512", new Object[]{this}) : this.tagInfo;
    }

    @Nullable
    public String getValue() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1361351611") ? (String) iSurgeon.surgeon$dispatch("-1361351611", new Object[]{this}) : this.value;
    }

    public void setCode(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1978347055")) {
            iSurgeon.surgeon$dispatch("1978347055", new Object[]{this, str});
        } else {
            this.code = str;
        }
    }

    public void setCoinNumber(@Nullable Long l12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "248263607")) {
            iSurgeon.surgeon$dispatch("248263607", new Object[]{this, l12});
        } else {
            this.coinNumber = l12;
        }
    }

    public void setCssStyle(@Nullable CssStyle cssStyle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "671953578")) {
            iSurgeon.surgeon$dispatch("671953578", new Object[]{this, cssStyle});
        } else {
            this.cssStyle = cssStyle;
        }
    }

    public void setCurrency(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2112693259")) {
            iSurgeon.surgeon$dispatch("2112693259", new Object[]{this, str});
        } else {
            this.currency = str;
        }
    }

    public void setFormatPriceInfo(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "877522562")) {
            iSurgeon.surgeon$dispatch("877522562", new Object[]{this, str});
        } else {
            this.formatPriceInfo = str;
        }
    }

    public void setFormattedAmount(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1725462062")) {
            iSurgeon.surgeon$dispatch("1725462062", new Object[]{this, str});
        } else {
            this.formattedAmount = str;
        }
    }

    public void setIcon(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1446023389")) {
            iSurgeon.surgeon$dispatch("-1446023389", new Object[]{this, str});
        } else {
            this.icon = str;
        }
    }

    public void setTagInfo(@Nullable TagInfo tagInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1024191964")) {
            iSurgeon.surgeon$dispatch("-1024191964", new Object[]{this, tagInfo});
        } else {
            this.tagInfo = tagInfo;
        }
    }

    public void setValue(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1055826735")) {
            iSurgeon.surgeon$dispatch("-1055826735", new Object[]{this, str});
        } else {
            this.value = str;
        }
    }
}
