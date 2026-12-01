package com.aliexpress.module.placeorder.biz.pojo;

import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class Content implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private String content;

    @JSONField(name = "style")
    @Nullable
    private CssStyle cssStyle;

    @Nullable
    private String currency;

    @Nullable
    private String data;

    @Nullable
    private String formatPriceInfo;

    @Nullable
    private String icon;

    @Nullable
    private String schema;

    @Nullable
    public String getContent() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1282374915") ? (String) iSurgeon.surgeon$dispatch("-1282374915", new Object[]{this}) : this.content;
    }

    @Nullable
    public CssStyle getCssStyle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-902344900") ? (CssStyle) iSurgeon.surgeon$dispatch("-902344900", new Object[]{this}) : this.cssStyle;
    }

    @Nullable
    public String getCurrency() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2003729597") ? (String) iSurgeon.surgeon$dispatch("-2003729597", new Object[]{this}) : this.currency;
    }

    @Nullable
    public String getData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-252327972") ? (String) iSurgeon.surgeon$dispatch("-252327972", new Object[]{this}) : this.data;
    }

    @Nullable
    public String getFormatPriceInfo() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1266448228") ? (String) iSurgeon.surgeon$dispatch("1266448228", new Object[]{this}) : this.formatPriceInfo;
    }

    @Nullable
    public String getIcon() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1955108651") ? (String) iSurgeon.surgeon$dispatch("1955108651", new Object[]{this}) : this.icon;
    }

    @Nullable
    public String getSchema() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-875155821") ? (String) iSurgeon.surgeon$dispatch("-875155821", new Object[]{this}) : this.schema;
    }

    public void setContent(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1579797017")) {
            iSurgeon.surgeon$dispatch("1579797017", new Object[]{this, str});
        } else {
            this.content = str;
        }
    }

    public void setCssStyle(@Nullable CssStyle cssStyle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2023489382")) {
            iSurgeon.surgeon$dispatch("-2023489382", new Object[]{this, cssStyle});
        } else {
            this.cssStyle = cssStyle;
        }
    }

    public void setCurrency(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1868403205")) {
            iSurgeon.surgeon$dispatch("-1868403205", new Object[]{this, str});
        } else {
            this.currency = str;
        }
    }

    public void setData(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "475010690")) {
            iSurgeon.surgeon$dispatch("475010690", new Object[]{this, str});
        } else {
            this.data = str;
        }
    }

    public void setFormatPriceInfo(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "887002770")) {
            iSurgeon.surgeon$dispatch("887002770", new Object[]{this, str});
        } else {
            this.formatPriceInfo = str;
        }
    }

    public void setIcon(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "186069267")) {
            iSurgeon.surgeon$dispatch("186069267", new Object[]{this, str});
        } else {
            this.icon = str;
        }
    }

    public void setSchema(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1539848619")) {
            iSurgeon.surgeon$dispatch("1539848619", new Object[]{this, str});
        } else {
            this.schema = str;
        }
    }
}
