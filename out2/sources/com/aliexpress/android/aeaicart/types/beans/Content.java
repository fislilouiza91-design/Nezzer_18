package com.aliexpress.android.aeaicart.types.beans;

import aa0.z0;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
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
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0086\b\u0018\u0000 32\u00020\u0001:\u00014B[\u0012\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000eJ\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u000eJ\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u000eJ\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u000eJd\u0010\u0016\u001a\u00020\u00002\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u000eJ\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cHÖ\u0003¢\u0006\u0004\b\u001f\u0010 R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010!\u001a\u0004\b\"\u0010\u000e\"\u0004\b#\u0010$R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010!\u001a\u0004\b%\u0010\u000e\"\u0004\b&\u0010$R$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010!\u001a\u0004\b'\u0010\u000e\"\u0004\b(\u0010$R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010)\u001a\u0004\b*\u0010\u0012\"\u0004\b+\u0010,R$\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010!\u001a\u0004\b-\u0010\u000e\"\u0004\b.\u0010$R$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010!\u001a\u0004\b/\u0010\u000e\"\u0004\b0\u0010$R$\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010!\u001a\u0004\b1\u0010\u000e\"\u0004\b2\u0010$¨\u00065"}, d2 = {"Lcom/aliexpress/android/aeaicart/types/beans/Content;", "Ljava/io/Serializable;", InitSecurityBridge.BLANK_STRING, "content", "dialogTitle", AEDetailRichTextBannerItem.TYPE_ICON, "Lcom/aliexpress/android/aeaicart/types/beans/CssStyle;", "cssStyle", AHEWrapperView.DATA, "formatPriceInfo", "currency", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/aliexpress/android/aeaicart/types/beans/CssStyle;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()Lcom/aliexpress/android/aeaicart/types/beans/CssStyle;", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/aliexpress/android/aeaicart/types/beans/CssStyle;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/aliexpress/android/aeaicart/types/beans/Content;", "toString", InitSecurityBridge.BLANK_STRING, "hashCode", "()I", InitSecurityBridge.BLANK_STRING, CyPrCtPickerV2ResultParams.TYPE_OTHER, InitSecurityBridge.BLANK_STRING, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getContent", "setContent", "(Ljava/lang/String;)V", "getDialogTitle", "setDialogTitle", "getIcon", "setIcon", "Lcom/aliexpress/android/aeaicart/types/beans/CssStyle;", "getCssStyle", "setCssStyle", "(Lcom/aliexpress/android/aeaicart/types/beans/CssStyle;)V", "getData", "setData", "getFormatPriceInfo", "setFormatPriceInfo", "getCurrency", "setCurrency", "Companion", "a", "harness-ae-ai-cart_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class Content implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    @Nullable
    private String content;

    @Nullable
    private CssStyle cssStyle;

    @Nullable
    private String currency;

    @Nullable
    private String data;

    @Nullable
    private String dialogTitle;

    @Nullable
    private String formatPriceInfo;

    @Nullable
    private String icon;

    /* JADX INFO: renamed from: com.aliexpress.android.aeaicart.types.beans.Content$a, reason: from kotlin metadata */
    public static final class Companion {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        public final Content a(@Nullable JSONObject jSONObject) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "585520685")) {
                return (Content) iSurgeon.surgeon$dispatch("585520685", new Object[]{this, jSONObject});
            }
            if (jSONObject == null) {
                return null;
            }
            Content content = new Content(null, null, null, null, null, null, null, SecExceptionCode.SEC_ERROR_INIT_PLUGIN_UPDATED_ERROR, null);
            content.setDialogTitle(jSONObject.getString("dialogTitle"));
            content.setContent(jSONObject.getString("content"));
            content.setIcon(jSONObject.getString(AEDetailRichTextBannerItem.TYPE_ICON));
            if (jSONObject.containsKey("style")) {
                content.setCssStyle(CssStyle.parseCssStyle(jSONObject.getJSONObject("style")));
            }
            content.setData(jSONObject.getString(AHEWrapperView.DATA));
            content.setCurrency(jSONObject.getString("currency"));
            content.setFormatPriceInfo(jSONObject.getString("formatPriceInfo"));
            return content;
        }
    }

    public Content() {
        this(null, null, null, null, null, null, null, SecExceptionCode.SEC_ERROR_INIT_PLUGIN_UPDATED_ERROR, null);
    }

    public static /* synthetic */ Content copy$default(Content content, String str, String str2, String str3, CssStyle cssStyle, String str4, String str5, String str6, int i, Object obj) {
        if ((i & 1) != 0) {
            str = content.content;
        }
        if ((i & 2) != 0) {
            str2 = content.dialogTitle;
        }
        if ((i & 4) != 0) {
            str3 = content.icon;
        }
        if ((i & 8) != 0) {
            cssStyle = content.cssStyle;
        }
        if ((i & 16) != 0) {
            str4 = content.data;
        }
        if ((i & 32) != 0) {
            str5 = content.formatPriceInfo;
        }
        if ((i & 64) != 0) {
            str6 = content.currency;
        }
        String str7 = str5;
        String str8 = str6;
        String str9 = str4;
        String str10 = str3;
        return content.copy(str, str2, str10, cssStyle, str9, str7, str8);
    }

    @Nullable
    public final String component1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1321933973") ? (String) iSurgeon.surgeon$dispatch("1321933973", new Object[]{this}) : this.content;
    }

    @Nullable
    public final String component2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1533284886") ? (String) iSurgeon.surgeon$dispatch("1533284886", new Object[]{this}) : this.dialogTitle;
    }

    @Nullable
    public final String component3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1744635799") ? (String) iSurgeon.surgeon$dispatch("1744635799", new Object[]{this}) : this.icon;
    }

    @Nullable
    public final CssStyle component4() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1204105575") ? (CssStyle) iSurgeon.surgeon$dispatch("-1204105575", new Object[]{this}) : this.cssStyle;
    }

    @Nullable
    public final String component5() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2127629671") ? (String) iSurgeon.surgeon$dispatch("-2127629671", new Object[]{this}) : this.data;
    }

    @Nullable
    public final String component6() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1916278758") ? (String) iSurgeon.surgeon$dispatch("-1916278758", new Object[]{this}) : this.formatPriceInfo;
    }

    @Nullable
    public final String component7() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1704927845") ? (String) iSurgeon.surgeon$dispatch("-1704927845", new Object[]{this}) : this.currency;
    }

    @NotNull
    public final Content copy(@JSONField(name = "content") @Nullable String content, @JSONField(name = "dialogTitle") @Nullable String dialogTitle, @JSONField(name = AEDetailRichTextBannerItem.TYPE_ICON) @Nullable String icon, @JSONField(name = "style") @Nullable CssStyle cssStyle, @JSONField(name = AHEWrapperView.DATA) @Nullable String data, @JSONField(name = "formatPriceInfo") @Nullable String formatPriceInfo, @JSONField(name = "currency") @Nullable String currency) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1743107455") ? (Content) iSurgeon.surgeon$dispatch("1743107455", new Object[]{this, content, dialogTitle, icon, cssStyle, data, formatPriceInfo, currency}) : new Content(content, dialogTitle, icon, cssStyle, data, formatPriceInfo, currency);
    }

    public boolean equals(@Nullable Object other) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1874751616")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1874751616", new Object[]{this, other})).booleanValue();
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof Content)) {
            return false;
        }
        Content content = (Content) other;
        return i.a(this.content, content.content) && i.a(this.dialogTitle, content.dialogTitle) && i.a(this.icon, content.icon) && i.a(this.cssStyle, content.cssStyle) && i.a(this.data, content.data) && i.a(this.formatPriceInfo, content.formatPriceInfo) && i.a(this.currency, content.currency);
    }

    @Nullable
    public final String getContent() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2078999420") ? (String) iSurgeon.surgeon$dispatch("-2078999420", new Object[]{this}) : this.content;
    }

    @Nullable
    public final CssStyle getCssStyle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1356751994") ? (CssStyle) iSurgeon.surgeon$dispatch("1356751994", new Object[]{this}) : this.cssStyle;
    }

    @Nullable
    public final String getCurrency() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-929285476") ? (String) iSurgeon.surgeon$dispatch("-929285476", new Object[]{this}) : this.currency;
    }

    @Nullable
    public final String getData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "254546869") ? (String) iSurgeon.surgeon$dispatch("254546869", new Object[]{this}) : this.data;
    }

    @Nullable
    public final String getDialogTitle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1802155909") ? (String) iSurgeon.surgeon$dispatch("-1802155909", new Object[]{this}) : this.dialogTitle;
    }

    @Nullable
    public final String getFormatPriceInfo() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-527533589") ? (String) iSurgeon.surgeon$dispatch("-527533589", new Object[]{this}) : this.formatPriceInfo;
    }

    @Nullable
    public final String getIcon() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1832983804") ? (String) iSurgeon.surgeon$dispatch("-1832983804", new Object[]{this}) : this.icon;
    }

    public int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2065923273")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-2065923273", new Object[]{this})).intValue();
        }
        String str = this.content;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.dialogTitle;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.icon;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        CssStyle cssStyle = this.cssStyle;
        int iHashCode4 = (iHashCode3 + (cssStyle == null ? 0 : cssStyle.hashCode())) * 31;
        String str4 = this.data;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.formatPriceInfo;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.currency;
        return iHashCode6 + (str6 != null ? str6.hashCode() : 0);
    }

    public final void setContent(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1640726158")) {
            iSurgeon.surgeon$dispatch("-1640726158", new Object[]{this, str});
        } else {
            this.content = str;
        }
    }

    public final void setCssStyle(@Nullable CssStyle cssStyle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-450302522")) {
            iSurgeon.surgeon$dispatch("-450302522", new Object[]{this, cssStyle});
        } else {
            this.cssStyle = cssStyle;
        }
    }

    public final void setCurrency(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1374593474")) {
            iSurgeon.surgeon$dispatch("1374593474", new Object[]{this, str});
        } else {
            this.currency = str;
        }
    }

    public final void setData(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-991738423")) {
            iSurgeon.surgeon$dispatch("-991738423", new Object[]{this, str});
        } else {
            this.data = str;
        }
    }

    public final void setDialogTitle(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1962757723")) {
            iSurgeon.surgeon$dispatch("1962757723", new Object[]{this, str});
        } else {
            this.dialogTitle = str;
        }
    }

    public final void setFormatPriceInfo(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1108141291")) {
            iSurgeon.surgeon$dispatch("1108141291", new Object[]{this, str});
        } else {
            this.formatPriceInfo = str;
        }
    }

    public final void setIcon(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1280679846")) {
            iSurgeon.surgeon$dispatch("-1280679846", new Object[]{this, str});
        } else {
            this.icon = str;
        }
    }

    @NotNull
    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1171049043")) {
            return (String) iSurgeon.surgeon$dispatch("-1171049043", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("Content(content=");
        sb.append(this.content);
        sb.append(", dialogTitle=");
        sb.append(this.dialogTitle);
        sb.append(", icon=");
        sb.append(this.icon);
        sb.append(", cssStyle=");
        sb.append(this.cssStyle);
        sb.append(", data=");
        sb.append(this.data);
        sb.append(", formatPriceInfo=");
        sb.append(this.formatPriceInfo);
        sb.append(", currency=");
        return z0.b(sb, this.currency, ')');
    }

    public Content(@JSONField(name = "content") @Nullable String str, @JSONField(name = "dialogTitle") @Nullable String str2, @JSONField(name = AEDetailRichTextBannerItem.TYPE_ICON) @Nullable String str3, @JSONField(name = "style") @Nullable CssStyle cssStyle, @JSONField(name = AHEWrapperView.DATA) @Nullable String str4, @JSONField(name = "formatPriceInfo") @Nullable String str5, @JSONField(name = "currency") @Nullable String str6) {
        this.content = str;
        this.dialogTitle = str2;
        this.icon = str3;
        this.cssStyle = cssStyle;
        this.data = str4;
        this.formatPriceInfo = str5;
        this.currency = str6;
    }

    public /* synthetic */ Content(String str, String str2, String str3, CssStyle cssStyle, String str4, String str5, String str6, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : cssStyle, (i & 16) != 0 ? null : str4, (i & 32) != 0 ? null : str5, (i & 64) != 0 ? null : str6);
    }
}
