package com.aliexpress.android.placeorder.ui.floors.ordertotal.model;

import aa0.z0;
import androidx.credentials.d1;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.types.ordertotal.CssStyle;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.countrypickerv2.CyPrCtPickerV2ResultParams;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b'\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u008b\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0012J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0006HÆ\u0003J\t\u0010*\u001a\u00020\bHÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010-\u001a\u00020\bHÆ\u0003J\u0010\u0010.\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010\u0016J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0094\u0001\u00100\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000b\u001a\u00020\b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u00101J\u0013\u00102\u001a\u00020\u00062\b\u00103\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00104\u001a\u000205HÖ\u0001J\t\u00106\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0015\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014R\u0011\u0010\u000b\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0014R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0014R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0014R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0014R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0014R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001aR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0014¨\u00067"}, d2 = {"Lcom/aliexpress/android/placeorder/ui/floors/ordertotal/model/PriceRowUiModel;", InitSecurityBridge.BLANK_STRING, "titleText", InitSecurityBridge.BLANK_STRING, "titleIcon", "titleIconBefore", InitSecurityBridge.BLANK_STRING, "titleStyle", "Lcom/aliexpress/android/placeorder/types/ordertotal/CssStyle;", "contentText", "contentIcon", "contentStyle", "coinNumber", InitSecurityBridge.BLANK_STRING, "schema", "clickData", "currency", "formatPriceInfo", "(Ljava/lang/String;Ljava/lang/String;ZLcom/aliexpress/android/placeorder/types/ordertotal/CssStyle;Ljava/lang/String;Ljava/lang/String;Lcom/aliexpress/android/placeorder/types/ordertotal/CssStyle;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getClickData", "()Ljava/lang/String;", "getCoinNumber", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getContentIcon", "getContentStyle", "()Lcom/aliexpress/android/placeorder/types/ordertotal/CssStyle;", "getContentText", "getCurrency", "getFormatPriceInfo", "getSchema", "getTitleIcon", "getTitleIconBefore", "()Z", "getTitleStyle", "getTitleText", "component1", "component10", "component11", "component12", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;ZLcom/aliexpress/android/placeorder/types/ordertotal/CssStyle;Ljava/lang/String;Ljava/lang/String;Lcom/aliexpress/android/placeorder/types/ordertotal/CssStyle;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/aliexpress/android/placeorder/ui/floors/ordertotal/model/PriceRowUiModel;", "equals", CyPrCtPickerV2ResultParams.TYPE_OTHER, "hashCode", InitSecurityBridge.BLANK_STRING, "toString", "harness-placeorder_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class PriceRowUiModel {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private final String clickData;

    @Nullable
    private final Long coinNumber;

    @Nullable
    private final String contentIcon;

    @NotNull
    private final CssStyle contentStyle;

    @NotNull
    private final String contentText;

    @Nullable
    private final String currency;

    @Nullable
    private final String formatPriceInfo;

    @Nullable
    private final String schema;

    @Nullable
    private final String titleIcon;
    private final boolean titleIconBefore;

    @NotNull
    private final CssStyle titleStyle;

    @NotNull
    private final String titleText;

    public PriceRowUiModel() {
        this(null, null, false, null, null, null, null, null, null, null, null, null, 4095, null);
    }

    public static /* synthetic */ PriceRowUiModel copy$default(PriceRowUiModel priceRowUiModel, String str, String str2, boolean z, CssStyle cssStyle, String str3, String str4, CssStyle cssStyle2, Long l, String str5, String str6, String str7, String str8, int i, Object obj) {
        if ((i & 1) != 0) {
            str = priceRowUiModel.titleText;
        }
        if ((i & 2) != 0) {
            str2 = priceRowUiModel.titleIcon;
        }
        if ((i & 4) != 0) {
            z = priceRowUiModel.titleIconBefore;
        }
        if ((i & 8) != 0) {
            cssStyle = priceRowUiModel.titleStyle;
        }
        if ((i & 16) != 0) {
            str3 = priceRowUiModel.contentText;
        }
        if ((i & 32) != 0) {
            str4 = priceRowUiModel.contentIcon;
        }
        if ((i & 64) != 0) {
            cssStyle2 = priceRowUiModel.contentStyle;
        }
        if ((i & 128) != 0) {
            l = priceRowUiModel.coinNumber;
        }
        if ((i & 256) != 0) {
            str5 = priceRowUiModel.schema;
        }
        if ((i & 512) != 0) {
            str6 = priceRowUiModel.clickData;
        }
        if ((i & 1024) != 0) {
            str7 = priceRowUiModel.currency;
        }
        if ((i & 2048) != 0) {
            str8 = priceRowUiModel.formatPriceInfo;
        }
        String str9 = str7;
        String str10 = str8;
        String str11 = str5;
        String str12 = str6;
        CssStyle cssStyle3 = cssStyle2;
        Long l2 = l;
        String str13 = str3;
        String str14 = str4;
        return priceRowUiModel.copy(str, str2, z, cssStyle, str13, str14, cssStyle3, l2, str11, str12, str9, str10);
    }

    @NotNull
    public final String component1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "897164925") ? (String) iSurgeon.surgeon$dispatch("897164925", new Object[]{this}) : this.titleText;
    }

    @Nullable
    public final String component10() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1143282569") ? (String) iSurgeon.surgeon$dispatch("1143282569", new Object[]{this}) : this.clickData;
    }

    @Nullable
    public final String component11() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1354633482") ? (String) iSurgeon.surgeon$dispatch("1354633482", new Object[]{this}) : this.currency;
    }

    @Nullable
    public final String component12() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1565984395") ? (String) iSurgeon.surgeon$dispatch("1565984395", new Object[]{this}) : this.formatPriceInfo;
    }

    @Nullable
    public final String component2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1108515838") ? (String) iSurgeon.surgeon$dispatch("1108515838", new Object[]{this}) : this.titleIcon;
    }

    public final boolean component3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1558211909") ? ((Boolean) iSurgeon.surgeon$dispatch("1558211909", new Object[]{this})).booleanValue() : this.titleIconBefore;
    }

    @NotNull
    public final CssStyle component4() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "590126361") ? (CssStyle) iSurgeon.surgeon$dispatch("590126361", new Object[]{this}) : this.titleStyle;
    }

    @NotNull
    public final String component5() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1742568577") ? (String) iSurgeon.surgeon$dispatch("1742568577", new Object[]{this}) : this.contentText;
    }

    @Nullable
    public final String component6() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1953919490") ? (String) iSurgeon.surgeon$dispatch("1953919490", new Object[]{this}) : this.contentIcon;
    }

    @NotNull
    public final CssStyle component7() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1638946634") ? (CssStyle) iSurgeon.surgeon$dispatch("-1638946634", new Object[]{this}) : this.contentStyle;
    }

    @Nullable
    public final Long component8() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1421552249") ? (Long) iSurgeon.surgeon$dispatch("1421552249", new Object[]{this}) : this.coinNumber;
    }

    @Nullable
    public final String component9() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1706995067") ? (String) iSurgeon.surgeon$dispatch("-1706995067", new Object[]{this}) : this.schema;
    }

    @NotNull
    public final PriceRowUiModel copy(@NotNull String titleText, @Nullable String titleIcon, boolean titleIconBefore, @NotNull CssStyle titleStyle, @NotNull String contentText, @Nullable String contentIcon, @NotNull CssStyle contentStyle, @Nullable Long coinNumber, @Nullable String schema, @Nullable String clickData, @Nullable String currency, @Nullable String formatPriceInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-679139703")) {
            return (PriceRowUiModel) iSurgeon.surgeon$dispatch("-679139703", new Object[]{this, titleText, titleIcon, Boolean.valueOf(titleIconBefore), titleStyle, contentText, contentIcon, contentStyle, coinNumber, schema, clickData, currency, formatPriceInfo});
        }
        i.f(titleText, "titleText");
        i.f(titleStyle, "titleStyle");
        i.f(contentText, "contentText");
        i.f(contentStyle, "contentStyle");
        return new PriceRowUiModel(titleText, titleIcon, titleIconBefore, titleStyle, contentText, contentIcon, contentStyle, coinNumber, schema, clickData, currency, formatPriceInfo);
    }

    public boolean equals(@Nullable Object other) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1071018344")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1071018344", new Object[]{this, other})).booleanValue();
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof PriceRowUiModel)) {
            return false;
        }
        PriceRowUiModel priceRowUiModel = (PriceRowUiModel) other;
        return i.a(this.titleText, priceRowUiModel.titleText) && i.a(this.titleIcon, priceRowUiModel.titleIcon) && this.titleIconBefore == priceRowUiModel.titleIconBefore && i.a(this.titleStyle, priceRowUiModel.titleStyle) && i.a(this.contentText, priceRowUiModel.contentText) && i.a(this.contentIcon, priceRowUiModel.contentIcon) && i.a(this.contentStyle, priceRowUiModel.contentStyle) && i.a(this.coinNumber, priceRowUiModel.coinNumber) && i.a(this.schema, priceRowUiModel.schema) && i.a(this.clickData, priceRowUiModel.clickData) && i.a(this.currency, priceRowUiModel.currency) && i.a(this.formatPriceInfo, priceRowUiModel.formatPriceInfo);
    }

    @Nullable
    public final String getClickData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1757513413") ? (String) iSurgeon.surgeon$dispatch("1757513413", new Object[]{this}) : this.clickData;
    }

    @Nullable
    public final Long getCoinNumber() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1456893458") ? (Long) iSurgeon.surgeon$dispatch("1456893458", new Object[]{this}) : this.coinNumber;
    }

    @Nullable
    public final String getContentIcon() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2019837947") ? (String) iSurgeon.surgeon$dispatch("-2019837947", new Object[]{this}) : this.contentIcon;
    }

    @NotNull
    public final CssStyle getContentStyle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-842591138") ? (CssStyle) iSurgeon.surgeon$dispatch("-842591138", new Object[]{this}) : this.contentStyle;
    }

    @NotNull
    public final String getContentText() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-161915207") ? (String) iSurgeon.surgeon$dispatch("-161915207", new Object[]{this}) : this.contentText;
    }

    @Nullable
    public final String getCurrency() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1212224076") ? (String) iSurgeon.surgeon$dispatch("-1212224076", new Object[]{this}) : this.currency;
    }

    @Nullable
    public final String getFormatPriceInfo() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "917019603") ? (String) iSurgeon.surgeon$dispatch("917019603", new Object[]{this}) : this.formatPriceInfo;
    }

    @Nullable
    public final String getSchema() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "193823044") ? (String) iSurgeon.surgeon$dispatch("193823044", new Object[]{this}) : this.schema;
    }

    @Nullable
    public final String getTitleIcon() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1177371364") ? (String) iSurgeon.surgeon$dispatch("1177371364", new Object[]{this}) : this.titleIcon;
    }

    public final boolean getTitleIconBefore() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "931879937") ? ((Boolean) iSurgeon.surgeon$dispatch("931879937", new Object[]{this})).booleanValue() : this.titleIconBefore;
    }

    @NotNull
    public final CssStyle getTitleStyle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "297471165") ? (CssStyle) iSurgeon.surgeon$dispatch("297471165", new Object[]{this}) : this.titleStyle;
    }

    @NotNull
    public final String getTitleText() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1259673192") ? (String) iSurgeon.surgeon$dispatch("-1259673192", new Object[]{this}) : this.titleText;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v26 */
    /* JADX WARN: Type inference failed for: r2v6, types: [int] */
    public int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2028621233")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-2028621233", new Object[]{this})).intValue();
        }
        int iHashCode = this.titleText.hashCode() * 31;
        String str = this.titleIcon;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        boolean z = this.titleIconBefore;
        int iA = d1.a((this.titleStyle.hashCode() + ((iHashCode2 + (z ? 1 : z)) * 31)) * 31, 31, this.contentText);
        String str2 = this.contentIcon;
        int iHashCode3 = (this.contentStyle.hashCode() + ((iA + (str2 == null ? 0 : str2.hashCode())) * 31)) * 31;
        Long l = this.coinNumber;
        int iHashCode4 = (iHashCode3 + (l == null ? 0 : l.hashCode())) * 31;
        String str3 = this.schema;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.clickData;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.currency;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.formatPriceInfo;
        return iHashCode7 + (str6 != null ? str6.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2025121387")) {
            return (String) iSurgeon.surgeon$dispatch("-2025121387", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("PriceRowUiModel(titleText=");
        sb.append(this.titleText);
        sb.append(", titleIcon=");
        sb.append(this.titleIcon);
        sb.append(", titleIconBefore=");
        sb.append(this.titleIconBefore);
        sb.append(", titleStyle=");
        sb.append(this.titleStyle);
        sb.append(", contentText=");
        sb.append(this.contentText);
        sb.append(", contentIcon=");
        sb.append(this.contentIcon);
        sb.append(", contentStyle=");
        sb.append(this.contentStyle);
        sb.append(", coinNumber=");
        sb.append(this.coinNumber);
        sb.append(", schema=");
        sb.append(this.schema);
        sb.append(", clickData=");
        sb.append(this.clickData);
        sb.append(", currency=");
        sb.append(this.currency);
        sb.append(", formatPriceInfo=");
        return z0.b(sb, this.formatPriceInfo, ')');
    }

    public PriceRowUiModel(@NotNull String str, @Nullable String str2, boolean z, @NotNull CssStyle cssStyle, @NotNull String str3, @Nullable String str4, @NotNull CssStyle cssStyle2, @Nullable Long l, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8) {
        i.f(str, "titleText");
        i.f(cssStyle, "titleStyle");
        i.f(str3, "contentText");
        i.f(cssStyle2, "contentStyle");
        this.titleText = str;
        this.titleIcon = str2;
        this.titleIconBefore = z;
        this.titleStyle = cssStyle;
        this.contentText = str3;
        this.contentIcon = str4;
        this.contentStyle = cssStyle2;
        this.coinNumber = l;
        this.schema = str5;
        this.clickData = str6;
        this.currency = str7;
        this.formatPriceInfo = str8;
    }

    public /* synthetic */ PriceRowUiModel(String str, String str2, boolean z, CssStyle cssStyle, String str3, String str4, CssStyle cssStyle2, Long l, String str5, String str6, String str7, String str8, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? InitSecurityBridge.BLANK_STRING : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? true : z, (i & 8) != 0 ? new CssStyle() : cssStyle, (i & 16) == 0 ? str3 : InitSecurityBridge.BLANK_STRING, (i & 32) != 0 ? null : str4, (i & 64) != 0 ? new CssStyle() : cssStyle2, (i & 128) != 0 ? null : l, (i & 256) != 0 ? null : str5, (i & 512) != 0 ? null : str6, (i & 1024) != 0 ? null : str7, (i & 2048) != 0 ? null : str8);
    }
}
