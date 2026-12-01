package com.aliexpress.android.aeaicart.types.beans;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import com.aliexpress.component.ahe.pojo.AEDetailRichTextBannerItem;
import com.aliexpress.component.countrypickerv2.CyPrCtPickerV2ResultParams;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0016\b\u0086\b\u0018\u0000 .2\u00020\u0001:\u0001/BC\u0012\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\rJ\u0012\u0010\u0012\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013JL\u0010\u0014\u001a\u00020\u00002\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\rJ\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u00020\u00052\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aHÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010\r\"\u0004\b \u0010!R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u001e\u001a\u0004\b\"\u0010\r\"\u0004\b#\u0010!R$\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010$\u001a\u0004\b%\u0010\u0010\"\u0004\b&\u0010'R$\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u001e\u001a\u0004\b(\u0010\r\"\u0004\b)\u0010!R$\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010*\u001a\u0004\b+\u0010\u0013\"\u0004\b,\u0010-¨\u00060"}, d2 = {"Lcom/aliexpress/android/aeaicart/types/beans/Title;", "Ljava/io/Serializable;", InitSecurityBridge.BLANK_STRING, "title", AEDetailRichTextBannerItem.TYPE_ICON, InitSecurityBridge.BLANK_STRING, "titlePrevious", AHEWrapperView.DATA, "Lcom/aliexpress/android/aeaicart/types/beans/CssStyle;", "cssStyle", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Lcom/aliexpress/android/aeaicart/types/beans/CssStyle;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Ljava/lang/Boolean;", "component4", "component5", "()Lcom/aliexpress/android/aeaicart/types/beans/CssStyle;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Lcom/aliexpress/android/aeaicart/types/beans/CssStyle;)Lcom/aliexpress/android/aeaicart/types/beans/Title;", "toString", InitSecurityBridge.BLANK_STRING, "hashCode", "()I", InitSecurityBridge.BLANK_STRING, CyPrCtPickerV2ResultParams.TYPE_OTHER, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTitle", "setTitle", "(Ljava/lang/String;)V", "getIcon", "setIcon", "Ljava/lang/Boolean;", "getTitlePrevious", "setTitlePrevious", "(Ljava/lang/Boolean;)V", "getData", "setData", "Lcom/aliexpress/android/aeaicart/types/beans/CssStyle;", "getCssStyle", "setCssStyle", "(Lcom/aliexpress/android/aeaicart/types/beans/CssStyle;)V", "Companion", "a", "harness-ae-ai-cart_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class Title implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    @Nullable
    private CssStyle cssStyle;

    @Nullable
    private String data;

    @Nullable
    private String icon;

    @Nullable
    private String title;

    @Nullable
    private Boolean titlePrevious;

    /* JADX INFO: renamed from: com.aliexpress.android.aeaicart.types.beans.Title$a, reason: from kotlin metadata */
    public static final class Companion {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        public final Title a(@Nullable JSONObject jSONObject) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1574826836")) {
                return (Title) iSurgeon.surgeon$dispatch("-1574826836", new Object[]{this, jSONObject});
            }
            if (jSONObject == null) {
                return null;
            }
            Title title = new Title(null, null, null, null, null, 31, null);
            title.setTitle(jSONObject.getString("title"));
            title.setIcon(jSONObject.getString(AEDetailRichTextBannerItem.TYPE_ICON));
            title.setData(jSONObject.getString(AHEWrapperView.DATA));
            title.setTitlePrevious(Boolean.valueOf(jSONObject.getBooleanValue("titlePrevious")));
            if (jSONObject.containsKey("style")) {
                title.setCssStyle(CssStyle.parseCssStyle(jSONObject.getJSONObject("style")));
            }
            return title;
        }
    }

    public Title() {
        this(null, null, null, null, null, 31, null);
    }

    public static /* synthetic */ Title copy$default(Title title, String str, String str2, Boolean bool, String str3, CssStyle cssStyle, int i, Object obj) {
        if ((i & 1) != 0) {
            str = title.title;
        }
        if ((i & 2) != 0) {
            str2 = title.icon;
        }
        if ((i & 4) != 0) {
            bool = title.titlePrevious;
        }
        if ((i & 8) != 0) {
            str3 = title.data;
        }
        if ((i & 16) != 0) {
            cssStyle = title.cssStyle;
        }
        CssStyle cssStyle2 = cssStyle;
        Boolean bool2 = bool;
        return title.copy(str, str2, bool2, str3, cssStyle2);
    }

    @Nullable
    public final String component1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1034993292") ? (String) iSurgeon.surgeon$dispatch("-1034993292", new Object[]{this}) : this.title;
    }

    @Nullable
    public final String component2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-823642379") ? (String) iSurgeon.surgeon$dispatch("-823642379", new Object[]{this}) : this.icon;
    }

    @Nullable
    public final Boolean component3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1590111129") ? (Boolean) iSurgeon.surgeon$dispatch("-1590111129", new Object[]{this}) : this.titlePrevious;
    }

    @Nullable
    public final String component4() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-400940553") ? (String) iSurgeon.surgeon$dispatch("-400940553", new Object[]{this}) : this.data;
    }

    @Nullable
    public final CssStyle component5() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1740490503") ? (CssStyle) iSurgeon.surgeon$dispatch("-1740490503", new Object[]{this}) : this.cssStyle;
    }

    @NotNull
    public final Title copy(@JSONField(name = "title") @Nullable String title, @JSONField(name = AEDetailRichTextBannerItem.TYPE_ICON) @Nullable String icon, @JSONField(name = "titlePrevious") @Nullable Boolean titlePrevious, @JSONField(name = AHEWrapperView.DATA) @Nullable String data, @JSONField(name = "style") @Nullable CssStyle cssStyle) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1945506158") ? (Title) iSurgeon.surgeon$dispatch("-1945506158", new Object[]{this, title, icon, titlePrevious, data, cssStyle}) : new Title(title, icon, titlePrevious, data, cssStyle);
    }

    public boolean equals(@Nullable Object other) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2008043775")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2008043775", new Object[]{this, other})).booleanValue();
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof Title)) {
            return false;
        }
        Title title = (Title) other;
        return i.a(this.title, title.title) && i.a(this.icon, title.icon) && i.a(this.titlePrevious, title.titlePrevious) && i.a(this.data, title.data) && i.a(this.cssStyle, title.cssStyle);
    }

    @Nullable
    public final CssStyle getCssStyle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-455659781") ? (CssStyle) iSurgeon.surgeon$dispatch("-455659781", new Object[]{this}) : this.cssStyle;
    }

    @Nullable
    public final String getData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "121254710") ? (String) iSurgeon.surgeon$dispatch("121254710", new Object[]{this}) : this.data;
    }

    @Nullable
    public final String getIcon() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1966275963") ? (String) iSurgeon.surgeon$dispatch("-1966275963", new Object[]{this}) : this.icon;
    }

    @Nullable
    public final String getTitle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "821118338") ? (String) iSurgeon.surgeon$dispatch("821118338", new Object[]{this}) : this.title;
    }

    @Nullable
    public final Boolean getTitlePrevious() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1371690716") ? (Boolean) iSurgeon.surgeon$dispatch("-1371690716", new Object[]{this}) : this.titlePrevious;
    }

    public int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1007434568")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1007434568", new Object[]{this})).intValue();
        }
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.icon;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.titlePrevious;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str3 = this.data;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        CssStyle cssStyle = this.cssStyle;
        return iHashCode4 + (cssStyle != null ? cssStyle.hashCode() : 0);
    }

    public final void setCssStyle(@Nullable CssStyle cssStyle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-800492699")) {
            iSurgeon.surgeon$dispatch("-800492699", new Object[]{this, cssStyle});
        } else {
            this.cssStyle = cssStyle;
        }
    }

    public final void setData(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-828828056")) {
            iSurgeon.surgeon$dispatch("-828828056", new Object[]{this, str});
        } else {
            this.data = str;
        }
    }

    public final void setIcon(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1117769479")) {
            iSurgeon.surgeon$dispatch("-1117769479", new Object[]{this, str});
        } else {
            this.icon = str;
        }
    }

    public final void setTitle(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2118735052")) {
            iSurgeon.surgeon$dispatch("-2118735052", new Object[]{this, str});
        } else {
            this.title = str;
        }
    }

    public final void setTitlePrevious(@Nullable Boolean bool) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1340965882")) {
            iSurgeon.surgeon$dispatch("1340965882", new Object[]{this, bool});
        } else {
            this.titlePrevious = bool;
        }
    }

    @NotNull
    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1008138676")) {
            return (String) iSurgeon.surgeon$dispatch("-1008138676", new Object[]{this});
        }
        return "Title(title=" + this.title + ", icon=" + this.icon + ", titlePrevious=" + this.titlePrevious + ", data=" + this.data + ", cssStyle=" + this.cssStyle + ')';
    }

    public Title(@JSONField(name = "title") @Nullable String str, @JSONField(name = AEDetailRichTextBannerItem.TYPE_ICON) @Nullable String str2, @JSONField(name = "titlePrevious") @Nullable Boolean bool, @JSONField(name = AHEWrapperView.DATA) @Nullable String str3, @JSONField(name = "style") @Nullable CssStyle cssStyle) {
        this.title = str;
        this.icon = str2;
        this.titlePrevious = bool;
        this.data = str3;
        this.cssStyle = cssStyle;
    }

    public /* synthetic */ Title(String str, String str2, Boolean bool, String str3, CssStyle cssStyle, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? Boolean.FALSE : bool, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? null : cssStyle);
    }
}
