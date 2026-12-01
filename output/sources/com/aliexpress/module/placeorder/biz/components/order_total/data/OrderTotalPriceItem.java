package com.aliexpress.module.placeorder.biz.components.order_total.data;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.placeorder.biz.pojo.Content;
import com.aliexpress.module.placeorder.biz.pojo.CssStyle;
import com.aliexpress.module.placeorder.biz.pojo.Title;
import java.io.Serializable;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class OrderTotalPriceItem implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private Long coinNumber;

    @Nullable
    private Content content;

    @Nullable
    private CssStyle cssStyle;

    @Nullable
    private String data;

    @Nullable
    private String icon;

    @Nullable
    private String schema;

    @Nullable
    private String text;

    @Nullable
    private Title title;
    private boolean titlePrevious;

    @Nullable
    public Long getCoinNumber() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1292884455") ? (Long) iSurgeon.surgeon$dispatch("-1292884455", new Object[]{this}) : this.coinNumber;
    }

    @Nullable
    public Content getContent() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-864011890") ? (Content) iSurgeon.surgeon$dispatch("-864011890", new Object[]{this}) : this.content;
    }

    @Nullable
    public CssStyle getCssStyle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1026567244") ? (CssStyle) iSurgeon.surgeon$dispatch("-1026567244", new Object[]{this}) : this.cssStyle;
    }

    @Nullable
    public String getData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2086725204") ? (String) iSurgeon.surgeon$dispatch("2086725204", new Object[]{this}) : this.data;
    }

    @Nullable
    public String getIcon() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-805469") ? (String) iSurgeon.surgeon$dispatch("-805469", new Object[]{this}) : this.icon;
    }

    @Nullable
    public String getSchema() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "687050507") ? (String) iSurgeon.surgeon$dispatch("687050507", new Object[]{this}) : this.schema;
    }

    @Nullable
    public String getText() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1857117271") ? (String) iSurgeon.surgeon$dispatch("1857117271", new Object[]{this}) : this.text;
    }

    @Nullable
    public Title getTitle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "205400592") ? (Title) iSurgeon.surgeon$dispatch("205400592", new Object[]{this}) : this.title;
    }

    public boolean isTitlePrevious() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1848005013") ? ((Boolean) iSurgeon.surgeon$dispatch("-1848005013", new Object[]{this})).booleanValue() : this.titlePrevious;
    }

    public void setCoinNumber(@Nullable Long l12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-14767569")) {
            iSurgeon.surgeon$dispatch("-14767569", new Object[]{this, l12});
        } else {
            this.coinNumber = l12;
        }
    }

    public void setContent(@Nullable Content content) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2144555972")) {
            iSurgeon.surgeon$dispatch("-2144555972", new Object[]{this, content});
        } else {
            this.content = content;
        }
    }

    public void setCssStyle(@Nullable CssStyle cssStyle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1579414750")) {
            iSurgeon.surgeon$dispatch("-1579414750", new Object[]{this, cssStyle});
        } else {
            this.cssStyle = cssStyle;
        }
    }

    public void setData(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-28784886")) {
            iSurgeon.surgeon$dispatch("-28784886", new Object[]{this, str});
        } else {
            this.data = str;
        }
    }

    public void setIcon(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-317726309")) {
            iSurgeon.surgeon$dispatch("-317726309", new Object[]{this, str});
        } else {
            this.icon = str;
        }
    }

    public void setSchema(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1571362765")) {
            iSurgeon.surgeon$dispatch("-1571362765", new Object[]{this, str});
        } else {
            this.schema = str;
        }
    }

    public void setText(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1443303783")) {
            iSurgeon.surgeon$dispatch("1443303783", new Object[]{this, str});
        } else {
            this.text = str;
        }
    }

    public void setTitle(@Nullable Title title) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "247567068")) {
            iSurgeon.surgeon$dispatch("247567068", new Object[]{this, title});
        } else {
            this.title = title;
        }
    }

    public void setTitlePrevious(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1381538659")) {
            iSurgeon.surgeon$dispatch("1381538659", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.titlePrevious = z12;
        }
    }
}
