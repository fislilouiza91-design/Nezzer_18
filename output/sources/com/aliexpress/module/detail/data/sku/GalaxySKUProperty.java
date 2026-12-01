package com.aliexpress.module.detail.data.sku;

import aa0.z0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.countrypickerv2.CyPrCtPickerV2ResultParams;
import com.aliexpress.module.detail.data.productdetail.GalaxyProductDetail;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u008b\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\u0010\u0010\u000e\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u000b¢\u0006\u0002\u0010\u0014J\t\u0010<\u001a\u00020\u0003HÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010?\u001a\u00020\u000bHÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010A\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\tHÆ\u0003J\t\u0010C\u001a\u00020\u000bHÆ\u0003J\t\u0010D\u001a\u00020\u000bHÆ\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0013\u0010F\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0018\u00010\u0006HÆ\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u009d\u0001\u0010H\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\u0012\b\u0002\u0010\u000e\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0018\u00010\u00062\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0013\u001a\u00020\u000bHÆ\u0001J\u0013\u0010I\u001a\u00020\u000b2\b\u0010J\u001a\u0004\u0018\u00010KHÖ\u0003J\u0006\u0010L\u001a\u00020\u000bJ\t\u0010M\u001a\u00020NHÖ\u0001J\t\u0010O\u001a\u00020\u0003HÖ\u0001R$\u0010\u000e\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001c\u0010\r\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001a\u0010\f\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001a\u0010\u0013\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u001e\"\u0004\b\"\u0010 R\u001a\u0010#\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u001e\"\u0004\b%\u0010 R \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0016\"\u0004\b'\u0010\u0018R\"\u0010(\u001a\n\u0012\u0004\u0012\u00020)\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u0016\"\u0004\b+\u0010\u0018R\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u001e\"\u0004\b-\u0010 R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010\u001a\"\u0004\b3\u0010\u001cR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u0010\u001a\"\u0004\b5\u0010\u001cR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u0010\u001a\"\u0004\b7\u0010\u001cR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u0010\u001a\"\u0004\b9\u0010\u001cR\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010\u001a\"\u0004\b;\u0010\u001c¨\u0006P"}, d2 = {"Lcom/aliexpress/module/detail/data/sku/GalaxySKUProperty;", "Ljava/io/Serializable;", "skuPropertyId", "", "skuPropertyName", "propValues", "", "Lcom/aliexpress/module/detail/data/sku/GalaxySKUPropertyValue;", "sizeInfo", "Lcom/aliexpress/module/detail/data/productdetail/GalaxyProductDetail$GalaxySizeInfo;", "showTypeColor", "", "hasSkuImage", "defaultCountry", "countryList", "Lcom/aliexpress/module/detail/data/productdetail/GalaxyProductDetail$GalaxyCountryItem;", "skuSizePanelButtonText", "skuSizePanelTitle", "sizeTipTitle", "localFake", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/aliexpress/module/detail/data/productdetail/GalaxyProductDetail$GalaxySizeInfo;ZZLjava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "getCountryList", "()Ljava/util/List;", "setCountryList", "(Ljava/util/List;)V", "getDefaultCountry", "()Ljava/lang/String;", "setDefaultCountry", "(Ljava/lang/String;)V", "getHasSkuImage", "()Z", "setHasSkuImage", "(Z)V", "getLocalFake", "setLocalFake", "needToDisplay", "getNeedToDisplay", "setNeedToDisplay", "getPropValues", "setPropValues", "propertySizeChartInfoForWigs", "Lcom/aliexpress/module/detail/data/productdetail/GalaxyProductDetail$GalaxySKUPropertySizeInfo;", "getPropertySizeChartInfoForWigs", "setPropertySizeChartInfoForWigs", "getShowTypeColor", "setShowTypeColor", "getSizeInfo", "()Lcom/aliexpress/module/detail/data/productdetail/GalaxyProductDetail$GalaxySizeInfo;", "setSizeInfo", "(Lcom/aliexpress/module/detail/data/productdetail/GalaxyProductDetail$GalaxySizeInfo;)V", "getSizeTipTitle", "setSizeTipTitle", "getSkuPropertyId", "setSkuPropertyId", "getSkuPropertyName", "setSkuPropertyName", "getSkuSizePanelButtonText", "setSkuSizePanelButtonText", "getSkuSizePanelTitle", "setSkuSizePanelTitle", "component1", "component10", "component11", "component12", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", CyPrCtPickerV2ResultParams.TYPE_OTHER, "", "hasValidSizeInfo", "hashCode", "", "toString", "module-detail-data_release"}, k = 1, mv = {1, 4, 1})
public final /* data */ class GalaxySKUProperty implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private List<? extends GalaxyProductDetail.GalaxyCountryItem> countryList;

    @Nullable
    private String defaultCountry;
    private boolean hasSkuImage;
    private boolean localFake;
    private boolean needToDisplay;

    @NotNull
    private List<GalaxySKUPropertyValue> propValues;

    @Nullable
    private List<? extends GalaxyProductDetail.GalaxySKUPropertySizeInfo> propertySizeChartInfoForWigs;
    private boolean showTypeColor;

    @Nullable
    private GalaxyProductDetail.GalaxySizeInfo sizeInfo;

    @Nullable
    private String sizeTipTitle;

    @NotNull
    private String skuPropertyId;

    @Nullable
    private String skuPropertyName;

    @Nullable
    private String skuSizePanelButtonText;

    @Nullable
    private String skuSizePanelTitle;

    public GalaxySKUProperty(@NotNull String skuPropertyId, @Nullable String str, @NotNull List<GalaxySKUPropertyValue> propValues, @Nullable GalaxyProductDetail.GalaxySizeInfo galaxySizeInfo, boolean z12, boolean z13, @Nullable String str2, @Nullable List<? extends GalaxyProductDetail.GalaxyCountryItem> list, @Nullable String str3, @Nullable String str4, @Nullable String str5, boolean z14) {
        i.f(skuPropertyId, "skuPropertyId");
        i.f(propValues, "propValues");
        this.skuPropertyId = skuPropertyId;
        this.skuPropertyName = str;
        this.propValues = propValues;
        this.sizeInfo = galaxySizeInfo;
        this.showTypeColor = z12;
        this.hasSkuImage = z13;
        this.defaultCountry = str2;
        this.countryList = list;
        this.skuSizePanelButtonText = str3;
        this.skuSizePanelTitle = str4;
        this.sizeTipTitle = str5;
        this.localFake = z14;
        this.needToDisplay = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GalaxySKUProperty copy$default(GalaxySKUProperty galaxySKUProperty, String str, String str2, List list, GalaxyProductDetail.GalaxySizeInfo galaxySizeInfo, boolean z12, boolean z13, String str3, List list2, String str4, String str5, String str6, boolean z14, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            str = galaxySKUProperty.skuPropertyId;
        }
        if ((i12 & 2) != 0) {
            str2 = galaxySKUProperty.skuPropertyName;
        }
        if ((i12 & 4) != 0) {
            list = galaxySKUProperty.propValues;
        }
        if ((i12 & 8) != 0) {
            galaxySizeInfo = galaxySKUProperty.sizeInfo;
        }
        if ((i12 & 16) != 0) {
            z12 = galaxySKUProperty.showTypeColor;
        }
        if ((i12 & 32) != 0) {
            z13 = galaxySKUProperty.hasSkuImage;
        }
        if ((i12 & 64) != 0) {
            str3 = galaxySKUProperty.defaultCountry;
        }
        if ((i12 & 128) != 0) {
            list2 = galaxySKUProperty.countryList;
        }
        if ((i12 & 256) != 0) {
            str4 = galaxySKUProperty.skuSizePanelButtonText;
        }
        if ((i12 & 512) != 0) {
            str5 = galaxySKUProperty.skuSizePanelTitle;
        }
        if ((i12 & 1024) != 0) {
            str6 = galaxySKUProperty.sizeTipTitle;
        }
        if ((i12 & 2048) != 0) {
            z14 = galaxySKUProperty.localFake;
        }
        String str7 = str6;
        boolean z15 = z14;
        String str8 = str4;
        String str9 = str5;
        String str10 = str3;
        List list3 = list2;
        boolean z16 = z12;
        boolean z17 = z13;
        return galaxySKUProperty.copy(str, str2, list, galaxySizeInfo, z16, z17, str10, list3, str8, str9, str7, z15);
    }

    @NotNull
    public final String component1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-71205209") ? (String) iSurgeon.surgeon$dispatch("-71205209", new Object[]{this}) : this.skuPropertyId;
    }

    @Nullable
    public final String component10() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1188579487") ? (String) iSurgeon.surgeon$dispatch("1188579487", new Object[]{this}) : this.skuSizePanelTitle;
    }

    @Nullable
    public final String component11() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1399930400") ? (String) iSurgeon.surgeon$dispatch("1399930400", new Object[]{this}) : this.sizeTipTitle;
    }

    public final boolean component12() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1042875677") ? ((Boolean) iSurgeon.surgeon$dispatch("-1042875677", new Object[]{this})).booleanValue() : this.localFake;
    }

    @Nullable
    public final String component2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "140145704") ? (String) iSurgeon.surgeon$dispatch("140145704", new Object[]{this}) : this.skuPropertyName;
    }

    @NotNull
    public final List<GalaxySKUPropertyValue> component3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1425733008") ? (List) iSurgeon.surgeon$dispatch("1425733008", new Object[]{this}) : this.propValues;
    }

    @Nullable
    public final GalaxyProductDetail.GalaxySizeInfo component4() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1656450126") ? (GalaxyProductDetail.GalaxySizeInfo) iSurgeon.surgeon$dispatch("-1656450126", new Object[]{this}) : this.sizeInfo;
    }

    public final boolean component5() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "797752473") ? ((Boolean) iSurgeon.surgeon$dispatch("797752473", new Object[]{this})).booleanValue() : this.showTypeColor;
    }

    public final boolean component6() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "797782264") ? ((Boolean) iSurgeon.surgeon$dispatch("797782264", new Object[]{this})).booleanValue() : this.hasSkuImage;
    }

    @Nullable
    public final String component7() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1196900269") ? (String) iSurgeon.surgeon$dispatch("1196900269", new Object[]{this}) : this.defaultCountry;
    }

    @Nullable
    public final List<GalaxyProductDetail.GalaxyCountryItem> component8() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1498340949") ? (List) iSurgeon.surgeon$dispatch("1498340949", new Object[]{this}) : this.countryList;
    }

    @Nullable
    public final String component9() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1619602095") ? (String) iSurgeon.surgeon$dispatch("1619602095", new Object[]{this}) : this.skuSizePanelButtonText;
    }

    @NotNull
    public final GalaxySKUProperty copy(@NotNull String skuPropertyId, @Nullable String skuPropertyName, @NotNull List<GalaxySKUPropertyValue> propValues, @Nullable GalaxyProductDetail.GalaxySizeInfo sizeInfo, boolean showTypeColor, boolean hasSkuImage, @Nullable String defaultCountry, @Nullable List<? extends GalaxyProductDetail.GalaxyCountryItem> countryList, @Nullable String skuSizePanelButtonText, @Nullable String skuSizePanelTitle, @Nullable String sizeTipTitle, boolean localFake) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1319798392")) {
            return (GalaxySKUProperty) iSurgeon.surgeon$dispatch("-1319798392", new Object[]{this, skuPropertyId, skuPropertyName, propValues, sizeInfo, Boolean.valueOf(showTypeColor), Boolean.valueOf(hasSkuImage), defaultCountry, countryList, skuSizePanelButtonText, skuSizePanelTitle, sizeTipTitle, Boolean.valueOf(localFake)});
        }
        i.f(skuPropertyId, "skuPropertyId");
        i.f(propValues, "propValues");
        return new GalaxySKUProperty(skuPropertyId, skuPropertyName, propValues, sizeInfo, showTypeColor, hasSkuImage, defaultCountry, countryList, skuSizePanelButtonText, skuSizePanelTitle, sizeTipTitle, localFake);
    }

    public boolean equals(@Nullable Object other) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "511358638")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("511358638", new Object[]{this, other})).booleanValue();
        }
        if (this != other) {
            if (other instanceof GalaxySKUProperty) {
                GalaxySKUProperty galaxySKUProperty = (GalaxySKUProperty) other;
                if (!i.a(this.skuPropertyId, galaxySKUProperty.skuPropertyId) || !i.a(this.skuPropertyName, galaxySKUProperty.skuPropertyName) || !i.a(this.propValues, galaxySKUProperty.propValues) || !i.a(this.sizeInfo, galaxySKUProperty.sizeInfo) || this.showTypeColor != galaxySKUProperty.showTypeColor || this.hasSkuImage != galaxySKUProperty.hasSkuImage || !i.a(this.defaultCountry, galaxySKUProperty.defaultCountry) || !i.a(this.countryList, galaxySKUProperty.countryList) || !i.a(this.skuSizePanelButtonText, galaxySKUProperty.skuSizePanelButtonText) || !i.a(this.skuSizePanelTitle, galaxySKUProperty.skuSizePanelTitle) || !i.a(this.sizeTipTitle, galaxySKUProperty.sizeTipTitle) || this.localFake != galaxySKUProperty.localFake) {
                }
            }
            return false;
        }
        return true;
    }

    @Nullable
    public final List<GalaxyProductDetail.GalaxyCountryItem> getCountryList() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "170685656") ? (List) iSurgeon.surgeon$dispatch("170685656", new Object[]{this}) : this.countryList;
    }

    @Nullable
    public final String getDefaultCountry() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "176944206") ? (String) iSurgeon.surgeon$dispatch("176944206", new Object[]{this}) : this.defaultCountry;
    }

    public final boolean getHasSkuImage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1555826321") ? ((Boolean) iSurgeon.surgeon$dispatch("-1555826321", new Object[]{this})).booleanValue() : this.hasSkuImage;
    }

    public final boolean getLocalFake() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1305278073") ? ((Boolean) iSurgeon.surgeon$dispatch("-1305278073", new Object[]{this})).booleanValue() : this.localFake;
    }

    public final boolean getNeedToDisplay() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "65645686") ? ((Boolean) iSurgeon.surgeon$dispatch("65645686", new Object[]{this})).booleanValue() : this.needToDisplay;
    }

    @NotNull
    public final List<GalaxySKUPropertyValue> getPropValues() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "922611909") ? (List) iSurgeon.surgeon$dispatch("922611909", new Object[]{this}) : this.propValues;
    }

    @Nullable
    public final List<GalaxyProductDetail.GalaxySKUPropertySizeInfo> getPropertySizeChartInfoForWigs() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "535467985") ? (List) iSurgeon.surgeon$dispatch("535467985", new Object[]{this}) : this.propertySizeChartInfoForWigs;
    }

    public final boolean getShowTypeColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-841432421") ? ((Boolean) iSurgeon.surgeon$dispatch("-841432421", new Object[]{this})).booleanValue() : this.showTypeColor;
    }

    @Nullable
    public final GalaxyProductDetail.GalaxySizeInfo getSizeInfo() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1874195728") ? (GalaxyProductDetail.GalaxySizeInfo) iSurgeon.surgeon$dispatch("1874195728", new Object[]{this}) : this.sizeInfo;
    }

    @Nullable
    public final String getSizeTipTitle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "950061271") ? (String) iSurgeon.surgeon$dispatch("950061271", new Object[]{this}) : this.sizeTipTitle;
    }

    @NotNull
    public final String getSkuPropertyId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "501690730") ? (String) iSurgeon.surgeon$dispatch("501690730", new Object[]{this}) : this.skuPropertyId;
    }

    @Nullable
    public final String getSkuPropertyName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1159337434") ? (String) iSurgeon.surgeon$dispatch("1159337434", new Object[]{this}) : this.skuPropertyName;
    }

    @Nullable
    public final String getSkuSizePanelButtonText() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "131342910") ? (String) iSurgeon.surgeon$dispatch("131342910", new Object[]{this}) : this.skuSizePanelButtonText;
    }

    @Nullable
    public final String getSkuSizePanelTitle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "339382575") ? (String) iSurgeon.surgeon$dispatch("339382575", new Object[]{this}) : this.skuSizePanelTitle;
    }

    public final boolean hasValidSizeInfo() {
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1997851936")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1997851936", new Object[]{this})).booleanValue();
        }
        GalaxyProductDetail.GalaxySizeInfo galaxySizeInfo = this.sizeInfo;
        return (galaxySizeInfo == null || !galaxySizeInfo.hasSizeInfo || galaxySizeInfo == null || (str = galaxySizeInfo.url) == null || str.length() <= 0) ? false : true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r2v25, types: [int] */
    /* JADX WARN: Type inference failed for: r3v11, types: [int] */
    /* JADX WARN: Type inference failed for: r3v13, types: [int] */
    /* JADX WARN: Type inference failed for: r3v31 */
    /* JADX WARN: Type inference failed for: r3v32 */
    /* JADX WARN: Type inference failed for: r3v36 */
    /* JADX WARN: Type inference failed for: r3v37 */
    public int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1903543909")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1903543909", new Object[]{this})).intValue();
        }
        String str = this.skuPropertyId;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.skuPropertyName;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        List<GalaxySKUPropertyValue> list = this.propValues;
        int iHashCode3 = (iHashCode2 + (list != null ? list.hashCode() : 0)) * 31;
        GalaxyProductDetail.GalaxySizeInfo galaxySizeInfo = this.sizeInfo;
        int iHashCode4 = (iHashCode3 + (galaxySizeInfo != null ? galaxySizeInfo.hashCode() : 0)) * 31;
        boolean z12 = this.showTypeColor;
        ?? r6 = z12;
        if (z12) {
            r6 = 1;
        }
        int i12 = (iHashCode4 + r6) * 31;
        boolean z13 = this.hasSkuImage;
        ?? r12 = z13;
        if (z13) {
            r12 = 1;
        }
        int i13 = (i12 + r12) * 31;
        String str3 = this.defaultCountry;
        int iHashCode5 = (i13 + (str3 != null ? str3.hashCode() : 0)) * 31;
        List<? extends GalaxyProductDetail.GalaxyCountryItem> list2 = this.countryList;
        int iHashCode6 = (iHashCode5 + (list2 != null ? list2.hashCode() : 0)) * 31;
        String str4 = this.skuSizePanelButtonText;
        int iHashCode7 = (iHashCode6 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.skuSizePanelTitle;
        int iHashCode8 = (iHashCode7 + (str5 != null ? str5.hashCode() : 0)) * 31;
        String str6 = this.sizeTipTitle;
        int iHashCode9 = (iHashCode8 + (str6 != null ? str6.hashCode() : 0)) * 31;
        boolean z14 = this.localFake;
        return iHashCode9 + (z14 ? 1 : z14);
    }

    public final void setCountryList(@Nullable List<? extends GalaxyProductDetail.GalaxyCountryItem> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-63370100")) {
            iSurgeon.surgeon$dispatch("-63370100", new Object[]{this, list});
        } else {
            this.countryList = list;
        }
    }

    public final void setDefaultCountry(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2073196368")) {
            iSurgeon.surgeon$dispatch("2073196368", new Object[]{this, str});
        } else {
            this.defaultCountry = str;
        }
    }

    public final void setHasSkuImage(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-65896387")) {
            iSurgeon.surgeon$dispatch("-65896387", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.hasSkuImage = z12;
        }
    }

    public final void setLocalFake(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "654655525")) {
            iSurgeon.surgeon$dispatch("654655525", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.localFake = z12;
        }
    }

    public final void setNeedToDisplay(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1424138518")) {
            iSurgeon.surgeon$dispatch("1424138518", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.needToDisplay = z12;
        }
    }

    public final void setPropValues(@NotNull List<GalaxySKUPropertyValue> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-440583001")) {
            iSurgeon.surgeon$dispatch("-440583001", new Object[]{this, list});
        } else {
            i.f(list, "<set-?>");
            this.propValues = list;
        }
    }

    public final void setPropertySizeChartInfoForWigs(@Nullable List<? extends GalaxyProductDetail.GalaxySKUPropertySizeInfo> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "202785307")) {
            iSurgeon.surgeon$dispatch("202785307", new Object[]{this, list});
        } else {
            this.propertySizeChartInfoForWigs = list;
        }
    }

    public final void setShowTypeColor(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-925479023")) {
            iSurgeon.surgeon$dispatch("-925479023", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.showTypeColor = z12;
        }
    }

    public final void setSizeInfo(@Nullable GalaxyProductDetail.GalaxySizeInfo galaxySizeInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-707831650")) {
            iSurgeon.surgeon$dispatch("-707831650", new Object[]{this, galaxySizeInfo});
        } else {
            this.sizeInfo = galaxySizeInfo;
        }
    }

    public final void setSizeTipTitle(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-214990617")) {
            iSurgeon.surgeon$dispatch("-214990617", new Object[]{this, str});
        } else {
            this.sizeTipTitle = str;
        }
    }

    public final void setSkuPropertyId(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "798847052")) {
            iSurgeon.surgeon$dispatch("798847052", new Object[]{this, str});
        } else {
            i.f(str, "<set-?>");
            this.skuPropertyId = str;
        }
    }

    public final void setSkuPropertyName(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1861535452")) {
            iSurgeon.surgeon$dispatch("1861535452", new Object[]{this, str});
        } else {
            this.skuPropertyName = str;
        }
    }

    public final void setSkuSizePanelButtonText(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1225479008")) {
            iSurgeon.surgeon$dispatch("1225479008", new Object[]{this, str});
        } else {
            this.skuSizePanelButtonText = str;
        }
    }

    public final void setSkuSizePanelTitle(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1353047257")) {
            iSurgeon.surgeon$dispatch("-1353047257", new Object[]{this, str});
        } else {
            this.skuSizePanelTitle = str;
        }
    }

    @NotNull
    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-216075201")) {
            return (String) iSurgeon.surgeon$dispatch("-216075201", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("GalaxySKUProperty(skuPropertyId=");
        sb2.append(this.skuPropertyId);
        sb2.append(", skuPropertyName=");
        sb2.append(this.skuPropertyName);
        sb2.append(", propValues=");
        sb2.append(this.propValues);
        sb2.append(", sizeInfo=");
        sb2.append(this.sizeInfo);
        sb2.append(", showTypeColor=");
        sb2.append(this.showTypeColor);
        sb2.append(", hasSkuImage=");
        sb2.append(this.hasSkuImage);
        sb2.append(", defaultCountry=");
        sb2.append(this.defaultCountry);
        sb2.append(", countryList=");
        sb2.append(this.countryList);
        sb2.append(", skuSizePanelButtonText=");
        sb2.append(this.skuSizePanelButtonText);
        sb2.append(", skuSizePanelTitle=");
        sb2.append(this.skuSizePanelTitle);
        sb2.append(", sizeTipTitle=");
        sb2.append(this.sizeTipTitle);
        sb2.append(", localFake=");
        return z0.c(sb2, ")", this.localFake);
    }

    public /* synthetic */ GalaxySKUProperty(String str, String str2, List list, GalaxyProductDetail.GalaxySizeInfo galaxySizeInfo, boolean z12, boolean z13, String str3, List list2, String str4, String str5, String str6, boolean z14, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i12 & 2) != 0 ? null : str2, list, galaxySizeInfo, z12, z13, str3, list2, (i12 & 256) != 0 ? null : str4, (i12 & 512) != 0 ? null : str5, (i12 & 1024) != 0 ? null : str6, (i12 & 2048) != 0 ? false : z14);
    }
}
