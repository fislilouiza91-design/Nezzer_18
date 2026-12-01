package com.alibaba.aliexpress.android.search.image.rapid;

import com.ahe.android.hybridengine.expression.parser.AHEArraySortDataParser;
import com.ahe.android.hybridengine.widget.viewpager.tab.AHETabItemWidgetNode;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u00106\u001a\u000207R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0006\"\u0004\b\u0014\u0010\bR\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0006\"\u0004\b\u0017\u0010\bR\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0006\"\u0004\b\u001a\u0010\bR\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0006\"\u0004\b\u001d\u0010\bR\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001c\u0010$\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u0006\"\u0004\b&\u0010\bR\u001c\u0010'\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u0006\"\u0004\b)\u0010\bR\u001c\u0010*\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\u0006\"\u0004\b,\u0010\bR\u001c\u0010-\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\u0006\"\u0004\b/\u0010\bR\u001c\u00100\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010\u0006\"\u0004\b2\u0010\bR\u001c\u00103\u001a\u0004\u0018\u00010\u001fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u0010!\"\u0004\b5\u0010#¨\u00068"}, d2 = {"Lcom/alibaba/aliexpress/android/search/image/rapid/ImageSearchRapidFilterItemDTO;", "Ljava/io/Serializable;", "()V", AHEArraySortDataParser.DESC, CodeInputView.EMPTY_TEXT, "getDesc", "()Ljava/lang/String;", "setDesc", "(Ljava/lang/String;)V", "displayTime", "getDisplayTime", "setDisplayTime", "displayType", "getDisplayType", "setDisplayType", "filterKey", "getFilterKey", "setFilterKey", "imageHeight", "getImageHeight", "setImageHeight", "imageUrl", "getImageUrl", "setImageUrl", "imageUrlSelected", "getImageUrlSelected", "setImageUrlSelected", "imageWidth", "getImageWidth", "setImageWidth", "searchUrlParams", "Lcom/alibaba/fastjson/JSONObject;", "getSearchUrlParams", "()Lcom/alibaba/fastjson/JSONObject;", "setSearchUrlParams", "(Lcom/alibaba/fastjson/JSONObject;)V", AHETabItemWidgetNode.TYPE_SELECTED, "getSelected", "setSelected", "selectedValue", "getSelectedValue", "setSelectedValue", "termId", "getTermId", "setTermId", "text", "getText", "setText", "toastDisplayTimes", "getToastDisplayTimes", "setToastDisplayTimes", "trace", "getTrace", "setTrace", "isSelect", CodeInputView.EMPTY_TEXT, "module-search-image_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ImageSearchRapidFilterItemDTO implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private String desc;

    @Nullable
    private String displayTime;

    @Nullable
    private String displayType;

    @Nullable
    private String filterKey;

    @Nullable
    private String imageHeight;

    @Nullable
    private String imageUrl;

    @Nullable
    private String imageUrlSelected;

    @Nullable
    private String imageWidth;

    @Nullable
    private JSONObject searchUrlParams;

    @Nullable
    private String selected;

    @Nullable
    private String selectedValue;

    @Nullable
    private String termId;

    @Nullable
    private String text;

    @Nullable
    private String toastDisplayTimes;

    @Nullable
    private JSONObject trace;

    @Nullable
    public final String getDesc() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1437512341") ? (String) iSurgeon.surgeon$dispatch("1437512341", new Object[]{this}) : this.desc;
    }

    @Nullable
    public final String getDisplayTime() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "882699297") ? (String) iSurgeon.surgeon$dispatch("882699297", new Object[]{this}) : this.displayTime;
    }

    @Nullable
    public final String getDisplayType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1799860238") ? (String) iSurgeon.surgeon$dispatch("1799860238", new Object[]{this}) : this.displayType;
    }

    @Nullable
    public final String getFilterKey() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "215475961") ? (String) iSurgeon.surgeon$dispatch("215475961", new Object[]{this}) : this.filterKey;
    }

    @Nullable
    public final String getImageHeight() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1640291412") ? (String) iSurgeon.surgeon$dispatch("1640291412", new Object[]{this}) : this.imageHeight;
    }

    @Nullable
    public final String getImageUrl() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-583126504") ? (String) iSurgeon.surgeon$dispatch("-583126504", new Object[]{this}) : this.imageUrl;
    }

    @Nullable
    public final String getImageUrlSelected() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-708296621") ? (String) iSurgeon.surgeon$dispatch("-708296621", new Object[]{this}) : this.imageUrlSelected;
    }

    @Nullable
    public final String getImageWidth() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "729377135") ? (String) iSurgeon.surgeon$dispatch("729377135", new Object[]{this}) : this.imageWidth;
    }

    @Nullable
    public final JSONObject getSearchUrlParams() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1712280607") ? (JSONObject) iSurgeon.surgeon$dispatch("-1712280607", new Object[]{this}) : this.searchUrlParams;
    }

    @Nullable
    public final String getSelected() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1363294495") ? (String) iSurgeon.surgeon$dispatch("1363294495", new Object[]{this}) : this.selected;
    }

    @Nullable
    public final String getSelectedValue() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-943182392") ? (String) iSurgeon.surgeon$dispatch("-943182392", new Object[]{this}) : this.selectedValue;
    }

    @Nullable
    public final String getTermId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1414568597") ? (String) iSurgeon.surgeon$dispatch("-1414568597", new Object[]{this}) : this.termId;
    }

    @Nullable
    public final String getText() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1936944335") ? (String) iSurgeon.surgeon$dispatch("-1936944335", new Object[]{this}) : this.text;
    }

    @Nullable
    public final String getToastDisplayTimes() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1816976797") ? (String) iSurgeon.surgeon$dispatch("1816976797", new Object[]{this}) : this.toastDisplayTimes;
    }

    @Nullable
    public final JSONObject getTrace() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-614279703") ? (JSONObject) iSurgeon.surgeon$dispatch("-614279703", new Object[]{this}) : this.trace;
    }

    public final boolean isSelect() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1495424970") ? ((Boolean) iSurgeon.surgeon$dispatch("-1495424970", new Object[]{this})).booleanValue() : i.a(this.selected, "true");
    }

    public final void setDesc(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1320452841")) {
            iSurgeon.surgeon$dispatch("1320452841", new Object[]{this, str});
        } else {
            this.desc = str;
        }
    }

    public final void setDisplayTime(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-706076811")) {
            iSurgeon.surgeon$dispatch("-706076811", new Object[]{this, str});
        } else {
            this.displayTime = str;
        }
    }

    public final void setDisplayType(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1956108584")) {
            iSurgeon.surgeon$dispatch("1956108584", new Object[]{this, str});
        } else {
            this.displayType = str;
        }
    }

    public final void setFilterKey(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "419582621")) {
            iSurgeon.surgeon$dispatch("419582621", new Object[]{this, str});
        } else {
            this.filterKey = str;
        }
    }

    public final void setImageHeight(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1304442274")) {
            iSurgeon.surgeon$dispatch("1304442274", new Object[]{this, str});
        } else {
            this.imageHeight = str;
        }
    }

    public final void setImageUrl(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-779380282")) {
            iSurgeon.surgeon$dispatch("-779380282", new Object[]{this, str});
        } else {
            this.imageUrl = str;
        }
    }

    public final void setImageUrlSelected(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1654153493")) {
            iSurgeon.surgeon$dispatch("-1654153493", new Object[]{this, str});
        } else {
            this.imageUrlSelected = str;
        }
    }

    public final void setImageWidth(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-974028721")) {
            iSurgeon.surgeon$dispatch("-974028721", new Object[]{this, str});
        } else {
            this.imageWidth = str;
        }
    }

    public final void setSearchUrlParams(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1015431619")) {
            iSurgeon.surgeon$dispatch("1015431619", new Object[]{this, jSONObject});
        } else {
            this.searchUrlParams = jSONObject;
        }
    }

    public final void setSelected(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-569871457")) {
            iSurgeon.surgeon$dispatch("-569871457", new Object[]{this, str});
        } else {
            this.selected = str;
        }
    }

    public final void setSelectedValue(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1042546770")) {
            iSurgeon.surgeon$dispatch("-1042546770", new Object[]{this, str});
        } else {
            this.selectedValue = str;
        }
    }

    public final void setTermId(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1997921747")) {
            iSurgeon.surgeon$dispatch("1997921747", new Object[]{this, str});
        } else {
            this.termId = str;
        }
    }

    public final void setText(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-208489011")) {
            iSurgeon.surgeon$dispatch("-208489011", new Object[]{this, str});
        } else {
            this.text = str;
        }
    }

    public final void setToastDisplayTimes(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1502700665")) {
            iSurgeon.surgeon$dispatch("1502700665", new Object[]{this, str});
        } else {
            this.toastDisplayTimes = str;
        }
    }

    public final void setTrace(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "321149371")) {
            iSurgeon.surgeon$dispatch("321149371", new Object[]{this, jSONObject});
        } else {
            this.trace = jSONObject;
        }
    }
}
