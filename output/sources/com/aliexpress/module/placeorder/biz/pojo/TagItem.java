package com.aliexpress.module.placeorder.biz.pojo;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.product.service.pojo.FreightLayout;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0012\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\b\"\u0004\b\u0013\u0010\nR\u001a\u0010\u0014\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u000e\"\u0004\b\u0016\u0010\u0010R\u001a\u0010\u0017\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u000e\"\u0004\b\u0019\u0010\u0010R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\b\"\u0004\b\u001c\u0010\nR\u001e\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0086\u000e¢\u0006\u0010\n\u0002\u0010#\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001c\u0010$\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\b\"\u0004\b&\u0010\nR\u001c\u0010'\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\b\"\u0004\b)\u0010\nR\u001e\u0010*\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u0010\n\u0002\u0010/\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.¨\u00060"}, d2 = {"Lcom/aliexpress/module/placeorder/biz/pojo/TagItem;", "", "tagInfo", "Lcom/aliexpress/module/placeorder/biz/pojo/TagInfo;", "(Lcom/aliexpress/module/placeorder/biz/pojo/TagInfo;)V", "bgColor", "", "getBgColor", "()Ljava/lang/String;", "setBgColor", "(Ljava/lang/String;)V", "iconHeight", "", "getIconHeight", "()I", "setIconHeight", "(I)V", "iconUrl", "getIconUrl", "setIconUrl", "iconWidth", "getIconWidth", "setIconWidth", "maxLines", "getMaxLines", "setMaxLines", FreightLayout.LayoutType.RICH_TEXT, "getRichText", "setRichText", "textBold", "", "getTextBold", "()Ljava/lang/Boolean;", "setTextBold", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "textColor", "getTextColor", "setTextColor", "textContent", "getTextContent", "setTextContent", "textSize", "getTextSize", "()Ljava/lang/Integer;", "setTextSize", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "biz-impl_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class TagItem {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private String bgColor;
    private int iconHeight;

    @Nullable
    private String iconUrl;
    private int iconWidth;
    private int maxLines;

    @Nullable
    private String richText;

    @Nullable
    private Boolean textBold;

    @Nullable
    private String textColor;

    @Nullable
    private String textContent;

    @Nullable
    private Integer textSize;

    public TagItem(@Nullable TagInfo tagInfo) {
        CssStyle cssStyle;
        CssStyle cssStyle2;
        Boolean bold;
        CssStyle cssStyle3;
        int fontSize;
        CssStyle cssStyle4;
        String color;
        CssStyle cssStyle5;
        CssStyle cssStyle6;
        Integer height = (tagInfo == null || (cssStyle6 = tagInfo.getCssStyle()) == null) ? null : cssStyle6.getHeight();
        this.iconHeight = height == null ? 16 : height.intValue();
        Integer width = (tagInfo == null || (cssStyle5 = tagInfo.getCssStyle()) == null) ? null : cssStyle5.getWidth();
        this.iconWidth = width != null ? width.intValue() : 16;
        this.textColor = (tagInfo == null || (cssStyle4 = tagInfo.getCssStyle()) == null || (color = cssStyle4.getColor()) == null) ? "#FF472E" : color;
        this.textSize = (tagInfo == null || (cssStyle3 = tagInfo.getCssStyle()) == null || (fontSize = cssStyle3.getFontSize()) == null) ? 12 : fontSize;
        this.textBold = (tagInfo == null || (cssStyle2 = tagInfo.getCssStyle()) == null || (bold = cssStyle2.getBold()) == null) ? Boolean.FALSE : bold;
        Integer maxLines = tagInfo != null ? tagInfo.getMaxLines() : null;
        this.maxLines = maxLines == null ? 0 : maxLines.intValue();
        this.bgColor = (tagInfo == null || (cssStyle = tagInfo.getCssStyle()) == null) ? null : cssStyle.getBgColor();
        this.textContent = tagInfo != null ? tagInfo.getText() : null;
        this.iconUrl = tagInfo != null ? tagInfo.getIcon() : null;
        this.richText = tagInfo != null ? tagInfo.richText : null;
    }

    @Nullable
    public final String getBgColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "637857142") ? (String) iSurgeon.surgeon$dispatch("637857142", new Object[]{this}) : this.bgColor;
    }

    public final int getIconHeight() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "388320181") ? ((Integer) iSurgeon.surgeon$dispatch("388320181", new Object[]{this})).intValue() : this.iconHeight;
    }

    @Nullable
    public final String getIconUrl() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "162098574") ? (String) iSurgeon.surgeon$dispatch("162098574", new Object[]{this}) : this.iconUrl;
    }

    public final int getIconWidth() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "478543502") ? ((Integer) iSurgeon.surgeon$dispatch("478543502", new Object[]{this})).intValue() : this.iconWidth;
    }

    public final int getMaxLines() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "596875290") ? ((Integer) iSurgeon.surgeon$dispatch("596875290", new Object[]{this})).intValue() : this.maxLines;
    }

    @Nullable
    public final String getRichText() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2084292743") ? (String) iSurgeon.surgeon$dispatch("2084292743", new Object[]{this}) : this.richText;
    }

    @Nullable
    public final Boolean getTextBold() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "452918509") ? (Boolean) iSurgeon.surgeon$dispatch("452918509", new Object[]{this}) : this.textBold;
    }

    @Nullable
    public final String getTextColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1681070670") ? (String) iSurgeon.surgeon$dispatch("1681070670", new Object[]{this}) : this.textColor;
    }

    @Nullable
    public final String getTextContent() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1912860572") ? (String) iSurgeon.surgeon$dispatch("-1912860572", new Object[]{this}) : this.textContent;
    }

    @Nullable
    public final Integer getTextSize() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "969894555") ? (Integer) iSurgeon.surgeon$dispatch("969894555", new Object[]{this}) : this.textSize;
    }

    public final void setBgColor(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "977448640")) {
            iSurgeon.surgeon$dispatch("977448640", new Object[]{this, str});
        } else {
            this.bgColor = str;
        }
    }

    public final void setIconHeight(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1787099251")) {
            iSurgeon.surgeon$dispatch("-1787099251", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.iconHeight = i12;
        }
    }

    public final void setIconUrl(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-886165080")) {
            iSurgeon.surgeon$dispatch("-886165080", new Object[]{this, str});
        } else {
            this.iconUrl = str;
        }
    }

    public final void setIconWidth(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "118533692")) {
            iSurgeon.surgeon$dispatch("118533692", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.iconWidth = i12;
        }
    }

    public final void setMaxLines(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2060920120")) {
            iSurgeon.surgeon$dispatch("-2060920120", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.maxLines = i12;
        }
    }

    public final void setRichText(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "306237751")) {
            iSurgeon.surgeon$dispatch("306237751", new Object[]{this, str});
        } else {
            this.richText = str;
        }
    }

    public final void setTextBold(@Nullable Boolean bool) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-778821143")) {
            iSurgeon.surgeon$dispatch("-778821143", new Object[]{this, bool});
        } else {
            this.textBold = bool;
        }
    }

    public final void setTextColor(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1391621656")) {
            iSurgeon.surgeon$dispatch("-1391621656", new Object[]{this, str});
        } else {
            this.textColor = str;
        }
    }

    public final void setTextContent(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1469086830")) {
            iSurgeon.surgeon$dispatch("-1469086830", new Object[]{this, str});
        } else {
            this.textContent = str;
        }
    }

    public final void setTextSize(@Nullable Integer num) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1666970225")) {
            iSurgeon.surgeon$dispatch("-1666970225", new Object[]{this, num});
        } else {
            this.textSize = num;
        }
    }
}
