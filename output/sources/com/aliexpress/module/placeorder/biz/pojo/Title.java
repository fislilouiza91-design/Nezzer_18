package com.aliexpress.module.placeorder.biz.pojo;

import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class Title implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @JSONField(name = "style")
    @Nullable
    private CssStyle cssStyle;

    @Nullable
    private String data;

    @Nullable
    private String icon;

    @Nullable
    private String schema;

    @Nullable
    private String title;

    @Nullable
    private Boolean titlePrevious;

    @Nullable
    public CssStyle getCssStyle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1883548739") ? (CssStyle) iSurgeon.surgeon$dispatch("-1883548739", new Object[]{this}) : this.cssStyle;
    }

    @Nullable
    public String getData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1738488547") ? (String) iSurgeon.surgeon$dispatch("-1738488547", new Object[]{this}) : this.data;
    }

    @Nullable
    public String getIcon() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "468948076") ? (String) iSurgeon.surgeon$dispatch("468948076", new Object[]{this}) : this.icon;
    }

    @Nullable
    public String getSchema() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1148641172") ? (String) iSurgeon.surgeon$dispatch("1148641172", new Object[]{this}) : this.schema;
    }

    @Nullable
    public String getTitle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-996347781") ? (String) iSurgeon.surgeon$dispatch("-996347781", new Object[]{this}) : this.title;
    }

    @Nullable
    public Boolean getTitlePrevious() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1803568715") ? (Boolean) iSurgeon.surgeon$dispatch("1803568715", new Object[]{this}) : this.titlePrevious;
    }

    public void setCssStyle(@Nullable CssStyle cssStyle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1918929977")) {
            iSurgeon.surgeon$dispatch("1918929977", new Object[]{this, cssStyle});
        } else {
            this.cssStyle = cssStyle;
        }
    }

    public void setData(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1648673121")) {
            iSurgeon.surgeon$dispatch("1648673121", new Object[]{this, str});
        } else {
            this.data = str;
        }
    }

    public void setIcon(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1359731698")) {
            iSurgeon.surgeon$dispatch("1359731698", new Object[]{this, str});
        } else {
            this.icon = str;
        }
    }

    public void setSchema(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-146954038")) {
            iSurgeon.surgeon$dispatch("-146954038", new Object[]{this, str});
        } else {
            this.schema = str;
        }
    }

    public void setTitle(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1669357403")) {
            iSurgeon.surgeon$dispatch("1669357403", new Object[]{this, str});
        } else {
            this.title = str;
        }
    }

    public void setTitlePrevious(@Nullable Boolean bool) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "989760435")) {
            iSurgeon.surgeon$dispatch("989760435", new Object[]{this, bool});
        } else {
            this.titlePrevious = bool;
        }
    }
}
