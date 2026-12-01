package com.aliexpress.module.placeorder.biz.pojo;

import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class TagInfo implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private String action;

    @JSONField(name = "css")
    @Nullable
    private CssStyle cssStyle;

    @Nullable
    private String desc;

    @Nullable
    private String icon;

    @Nullable
    private Integer maxLines;

    @Nullable
    public String richText;

    @Nullable
    private String text;

    @Nullable
    private String type;

    @Nullable
    public final String getAction() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-774752807") ? (String) iSurgeon.surgeon$dispatch("-774752807", new Object[]{this}) : this.action;
    }

    @Nullable
    public final CssStyle getCssStyle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1474307565") ? (CssStyle) iSurgeon.surgeon$dispatch("1474307565", new Object[]{this}) : this.cssStyle;
    }

    @Nullable
    public final String getDesc() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "347230388") ? (String) iSurgeon.surgeon$dispatch("347230388", new Object[]{this}) : this.desc;
    }

    @Nullable
    public final String getIcon() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-590181732") ? (String) iSurgeon.surgeon$dispatch("-590181732", new Object[]{this}) : this.icon;
    }

    @Nullable
    public final Integer getMaxLines() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1691737705") ? (Integer) iSurgeon.surgeon$dispatch("1691737705", new Object[]{this}) : this.maxLines;
    }

    @Nullable
    public final String getText() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1267741008") ? (String) iSurgeon.surgeon$dispatch("1267741008", new Object[]{this}) : this.text;
    }

    @Nullable
    public final String getType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "642511581") ? (String) iSurgeon.surgeon$dispatch("642511581", new Object[]{this}) : this.type;
    }

    public final void setAction(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "357374757")) {
            iSurgeon.surgeon$dispatch("357374757", new Object[]{this, str});
        } else {
            this.action = str;
        }
    }

    public final void setCssStyle(@Nullable CssStyle cssStyle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1361706999")) {
            iSurgeon.surgeon$dispatch("-1361706999", new Object[]{this, cssStyle});
        } else {
            this.cssStyle = cssStyle;
        }
    }

    public final void setDesc(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1881450666")) {
            iSurgeon.surgeon$dispatch("1881450666", new Object[]{this, str});
        } else {
            this.desc = str;
        }
    }

    public final void setIcon(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1408521278")) {
            iSurgeon.surgeon$dispatch("-1408521278", new Object[]{this, str});
        } else {
            this.icon = str;
        }
    }

    public final void setMaxLines(@Nullable Integer num) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-764669055")) {
            iSurgeon.surgeon$dispatch("-764669055", new Object[]{this, num});
        } else {
            this.maxLines = num;
        }
    }

    public void setRichText(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-566062062")) {
            iSurgeon.surgeon$dispatch("-566062062", new Object[]{this, str});
        } else {
            this.richText = str;
        }
    }

    public final void setText(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "352508814")) {
            iSurgeon.surgeon$dispatch("352508814", new Object[]{this, str});
        } else {
            this.text = str;
        }
    }

    public final void setType(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1849734239")) {
            iSurgeon.surgeon$dispatch("-1849734239", new Object[]{this, str});
        } else {
            this.type = str;
        }
    }
}
