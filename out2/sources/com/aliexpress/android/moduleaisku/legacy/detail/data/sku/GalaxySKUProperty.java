package com.aliexpress.android.moduleaisku.legacy.detail.data.sku;

import android.taobao.windvane.embed.a;
import androidx.recyclerview.widget.c;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaisku.legacy.detail.data.productdetail.GalaxyProductDetail;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.countrypickerv2.CyPrCtPickerV2ResultParams;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u008b\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\u0010\u0010\u000e\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u000b¢\u0006\u0002\u0010\u0014J\t\u0010<\u001a\u00020\u0003HÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010?\u001a\u00020\u000bHÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010A\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\tHÆ\u0003J\t\u0010C\u001a\u00020\u000bHÆ\u0003J\t\u0010D\u001a\u00020\u000bHÆ\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0013\u0010F\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0018\u00010\u0006HÆ\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u009d\u0001\u0010H\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\u0012\b\u0002\u0010\u000e\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0018\u00010\u00062\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0013\u001a\u00020\u000bHÆ\u0001J\u0013\u0010I\u001a\u00020\u000b2\b\u0010J\u001a\u0004\u0018\u00010KHÖ\u0003J\u0006\u0010L\u001a\u00020\u000bJ\t\u0010M\u001a\u00020NHÖ\u0001J\t\u0010O\u001a\u00020\u0003HÖ\u0001R$\u0010\u000e\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001c\u0010\r\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001a\u0010\f\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001a\u0010\u0013\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u001e\"\u0004\b\"\u0010 R\u001a\u0010#\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u001e\"\u0004\b%\u0010 R \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0016\"\u0004\b'\u0010\u0018R\"\u0010(\u001a\n\u0012\u0004\u0012\u00020)\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u0016\"\u0004\b+\u0010\u0018R\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u001e\"\u0004\b-\u0010 R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010\u001a\"\u0004\b3\u0010\u001cR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u0010\u001a\"\u0004\b5\u0010\u001cR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u0010\u001a\"\u0004\b7\u0010\u001cR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u0010\u001a\"\u0004\b9\u0010\u001cR\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010\u001a\"\u0004\b;\u0010\u001c¨\u0006P"}, d2 = {"Lcom/aliexpress/android/moduleaisku/legacy/detail/data/sku/GalaxySKUProperty;", "Ljava/io/Serializable;", "skuPropertyId", InitSecurityBridge.BLANK_STRING, "skuPropertyName", "propValues", InitSecurityBridge.BLANK_STRING, "Lcom/aliexpress/android/moduleaisku/legacy/detail/data/sku/GalaxySKUPropertyValue;", "sizeInfo", "Lcom/aliexpress/android/moduleaisku/legacy/detail/data/productdetail/GalaxyProductDetail$GalaxySizeInfo;", "showTypeColor", InitSecurityBridge.BLANK_STRING, "hasSkuImage", "defaultCountry", "countryList", "Lcom/aliexpress/android/moduleaisku/legacy/detail/data/productdetail/GalaxyProductDetail$GalaxyCountryItem;", "skuSizePanelButtonText", "skuSizePanelTitle", "sizeTipTitle", "localFake", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/aliexpress/android/moduleaisku/legacy/detail/data/productdetail/GalaxyProductDetail$GalaxySizeInfo;ZZLjava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "getCountryList", "()Ljava/util/List;", "setCountryList", "(Ljava/util/List;)V", "getDefaultCountry", "()Ljava/lang/String;", "setDefaultCountry", "(Ljava/lang/String;)V", "getHasSkuImage", "()Z", "setHasSkuImage", "(Z)V", "getLocalFake", "setLocalFake", "needToDisplay", "getNeedToDisplay", "setNeedToDisplay", "getPropValues", "setPropValues", "propertySizeChartInfoForWigs", "Lcom/aliexpress/android/moduleaisku/legacy/detail/data/productdetail/GalaxyProductDetail$GalaxySKUPropertySizeInfo;", "getPropertySizeChartInfoForWigs", "setPropertySizeChartInfoForWigs", "getShowTypeColor", "setShowTypeColor", "getSizeInfo", "()Lcom/aliexpress/android/moduleaisku/legacy/detail/data/productdetail/GalaxyProductDetail$GalaxySizeInfo;", "setSizeInfo", "(Lcom/aliexpress/android/moduleaisku/legacy/detail/data/productdetail/GalaxyProductDetail$GalaxySizeInfo;)V", "getSizeTipTitle", "setSizeTipTitle", "getSkuPropertyId", "setSkuPropertyId", "getSkuPropertyName", "setSkuPropertyName", "getSkuSizePanelButtonText", "setSkuSizePanelButtonText", "getSkuSizePanelTitle", "setSkuSizePanelTitle", "component1", "component10", "component11", "component12", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", CyPrCtPickerV2ResultParams.TYPE_OTHER, InitSecurityBridge.BLANK_STRING, "hasValidSizeInfo", "hashCode", InitSecurityBridge.BLANK_STRING, "toString", "module-aisku_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class GalaxySKUProperty implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private List<GalaxyProductDetail.GalaxyCountryItem> countryList;

    @Nullable
    private String defaultCountry;
    private boolean hasSkuImage;
    private boolean localFake;
    private boolean needToDisplay;

    @NotNull
    private List<GalaxySKUPropertyValue> propValues;

    @Nullable
    private List<GalaxyProductDetail.GalaxySKUPropertySizeInfo> propertySizeChartInfoForWigs;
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

    public GalaxySKUProperty(@NotNull String str, @Nullable String str2, @NotNull List<GalaxySKUPropertyValue> list, @Nullable GalaxyProductDetail.GalaxySizeInfo galaxySizeInfo, boolean z, boolean z2, @Nullable String str3, @Nullable List<GalaxyProductDetail.GalaxyCountryItem> list2, @Nullable String str4, @Nullable String str5, @Nullable String str6, boolean z3) {
        i.f(str, "skuPropertyId");
        i.f(list, "propValues");
        this.skuPropertyId = str;
        this.skuPropertyName = str2;
        this.propValues = list;
        this.sizeInfo = galaxySizeInfo;
        this.showTypeColor = z;
        this.hasSkuImage = z2;
        this.defaultCountry = str3;
        this.countryList = list2;
        this.skuSizePanelButtonText = str4;
        this.skuSizePanelTitle = str5;
        this.sizeTipTitle = str6;
        this.localFake = z3;
        this.needToDisplay = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GalaxySKUProperty copy$default(GalaxySKUProperty galaxySKUProperty, String str, String str2, List list, GalaxyProductDetail.GalaxySizeInfo galaxySizeInfo, boolean z, boolean z2, String str3, List list2, String str4, String str5, String str6, boolean z3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = galaxySKUProperty.skuPropertyId;
        }
        if ((i & 2) != 0) {
            str2 = galaxySKUProperty.skuPropertyName;
        }
        if ((i & 4) != 0) {
            list = galaxySKUProperty.propValues;
        }
        if ((i & 8) != 0) {
            galaxySizeInfo = galaxySKUProperty.sizeInfo;
        }
        if ((i & 16) != 0) {
            z = galaxySKUProperty.showTypeColor;
        }
        if ((i & 32) != 0) {
            z2 = galaxySKUProperty.hasSkuImage;
        }
        if ((i & 64) != 0) {
            str3 = galaxySKUProperty.defaultCountry;
        }
        if ((i & 128) != 0) {
            list2 = galaxySKUProperty.countryList;
        }
        if ((i & 256) != 0) {
            str4 = galaxySKUProperty.skuSizePanelButtonText;
        }
        if ((i & 512) != 0) {
            str5 = galaxySKUProperty.skuSizePanelTitle;
        }
        if ((i & 1024) != 0) {
            str6 = galaxySKUProperty.sizeTipTitle;
        }
        if ((i & 2048) != 0) {
            z3 = galaxySKUProperty.localFake;
        }
        String str7 = str6;
        boolean z4 = z3;
        String str8 = str4;
        String str9 = str5;
        String str10 = str3;
        List list3 = list2;
        boolean z5 = z;
        boolean z6 = z2;
        return galaxySKUProperty.copy(str, str2, list, galaxySizeInfo, z5, z6, str10, list3, str8, str9, str7, z4);
    }

    @NotNull
    public final String component1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1580930216") ? (String) iSurgeon.surgeon$dispatch("1580930216", new Object[]{this}) : this.skuPropertyId;
    }

    @Nullable
    public final String component10() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "865170110") ? (String) iSurgeon.surgeon$dispatch("865170110", new Object[]{this}) : this.skuSizePanelTitle;
    }

    @Nullable
    public final String component11() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1076521023") ? (String) iSurgeon.surgeon$dispatch("1076521023", new Object[]{this}) : this.sizeTipTitle;
    }

    public final boolean component12() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "437695204") ? ((Boolean) iSurgeon.surgeon$dispatch("437695204", new Object[]{this})).booleanValue() : this.localFake;
    }

    @Nullable
    public final String component2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1792281129") ? (String) iSurgeon.surgeon$dispatch("1792281129", new Object[]{this}) : this.skuPropertyName;
    }

    @NotNull
    public final List<GalaxySKUPropertyValue> component3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-516679727") ? (List) iSurgeon.surgeon$dispatch("-516679727", new Object[]{this}) : this.propValues;
    }

    @Nullable
    public final GalaxyProductDetail.GalaxySizeInfo component4() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-301826826") ? (GalaxyProductDetail.GalaxySizeInfo) iSurgeon.surgeon$dispatch("-301826826", new Object[]{this}) : this.sizeInfo;
    }

    public final boolean component5() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "845512824") ? ((Boolean) iSurgeon.surgeon$dispatch("845512824", new Object[]{this})).booleanValue() : this.showTypeColor;
    }

    public final boolean component6() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "845542615") ? ((Boolean) iSurgeon.surgeon$dispatch("845542615", new Object[]{this})).booleanValue() : this.hasSkuImage;
    }

    @Nullable
    public final String component7() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1445931602") ? (String) iSurgeon.surgeon$dispatch("-1445931602", new Object[]{this}) : this.defaultCountry;
    }

    @Nullable
    public final List<GalaxyProductDetail.GalaxyCountryItem> component8() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-444071786") ? (List) iSurgeon.surgeon$dispatch("-444071786", new Object[]{this}) : this.countryList;
    }

    @Nullable
    public final String component9() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1023229776") ? (String) iSurgeon.surgeon$dispatch("-1023229776", new Object[]{this}) : this.skuSizePanelButtonText;
    }

    @NotNull
    public final GalaxySKUProperty copy(@NotNull String skuPropertyId, @Nullable String skuPropertyName, @NotNull List<GalaxySKUPropertyValue> propValues, @Nullable GalaxyProductDetail.GalaxySizeInfo sizeInfo, boolean showTypeColor, boolean hasSkuImage, @Nullable String defaultCountry, @Nullable List<GalaxyProductDetail.GalaxyCountryItem> countryList, @Nullable String skuSizePanelButtonText, @Nullable String skuSizePanelTitle, @Nullable String sizeTipTitle, boolean localFake) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1830890563")) {
            return (GalaxySKUProperty) iSurgeon.surgeon$dispatch("1830890563", new Object[]{this, skuPropertyId, skuPropertyName, propValues, sizeInfo, Boolean.valueOf(showTypeColor), Boolean.valueOf(hasSkuImage), defaultCountry, countryList, skuSizePanelButtonText, skuSizePanelTitle, sizeTipTitle, Boolean.valueOf(localFake)});
        }
        i.f(skuPropertyId, "skuPropertyId");
        i.f(propValues, "propValues");
        return new GalaxySKUProperty(skuPropertyId, skuPropertyName, propValues, sizeInfo, showTypeColor, hasSkuImage, defaultCountry, countryList, skuSizePanelButtonText, skuSizePanelTitle, sizeTipTitle, localFake);
    }

    public boolean equals(@Nullable Object other) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1352415155")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1352415155", new Object[]{this, other})).booleanValue();
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof GalaxySKUProperty)) {
            return false;
        }
        GalaxySKUProperty galaxySKUProperty = (GalaxySKUProperty) other;
        return i.a(this.skuPropertyId, galaxySKUProperty.skuPropertyId) && i.a(this.skuPropertyName, galaxySKUProperty.skuPropertyName) && i.a(this.propValues, galaxySKUProperty.propValues) && i.a(this.sizeInfo, galaxySKUProperty.sizeInfo) && this.showTypeColor == galaxySKUProperty.showTypeColor && this.hasSkuImage == galaxySKUProperty.hasSkuImage && i.a(this.defaultCountry, galaxySKUProperty.defaultCountry) && i.a(this.countryList, galaxySKUProperty.countryList) && i.a(this.skuSizePanelButtonText, galaxySKUProperty.skuSizePanelButtonText) && i.a(this.skuSizePanelTitle, galaxySKUProperty.skuSizePanelTitle) && i.a(this.sizeTipTitle, galaxySKUProperty.sizeTipTitle) && this.localFake == galaxySKUProperty.localFake;
    }

    @Nullable
    public final List<GalaxyProductDetail.GalaxyCountryItem> getCountryList() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1265070439") ? (List) iSurgeon.surgeon$dispatch("-1265070439", new Object[]{this}) : this.countryList;
    }

    @Nullable
    public final String getDefaultCountry() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-165754067") ? (String) iSurgeon.surgeon$dispatch("-165754067", new Object[]{this}) : this.defaultCountry;
    }

    public final boolean getHasSkuImage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1112126926") ? ((Boolean) iSurgeon.surgeon$dispatch("1112126926", new Object[]{this})).booleanValue() : this.hasSkuImage;
    }

    public final boolean getLocalFake() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1642746278") ? ((Boolean) iSurgeon.surgeon$dispatch("1642746278", new Object[]{this})).booleanValue() : this.localFake;
    }

    public final boolean getNeedToDisplay() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-126759659") ? ((Boolean) iSurgeon.surgeon$dispatch("-126759659", new Object[]{this})).booleanValue() : this.needToDisplay;
    }

    @NotNull
    public final List<GalaxySKUPropertyValue> getPropValues() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "599202532") ? (List) iSurgeon.surgeon$dispatch("599202532", new Object[]{this}) : this.propValues;
    }

    @Nullable
    public final List<GalaxyProductDetail.GalaxySKUPropertySizeInfo> getPropertySizeChartInfoForWigs() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1945167824") ? (List) iSurgeon.surgeon$dispatch("-1945167824", new Object[]{this}) : this.propertySizeChartInfoForWigs;
    }

    public final boolean getShowTypeColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1033837766") ? ((Boolean) iSurgeon.surgeon$dispatch("-1033837766", new Object[]{this})).booleanValue() : this.showTypeColor;
    }

    @Nullable
    public final GalaxyProductDetail.GalaxySizeInfo getSizeInfo() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "99622130") ? (GalaxyProductDetail.GalaxySizeInfo) iSurgeon.surgeon$dispatch("99622130", new Object[]{this}) : this.sizeInfo;
    }

    @Nullable
    public final String getSizeTipTitle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1919535990") ? (String) iSurgeon.surgeon$dispatch("1919535990", new Object[]{this}) : this.sizeTipTitle;
    }

    @NotNull
    public final String getSkuPropertyId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "490635947") ? (String) iSurgeon.surgeon$dispatch("490635947", new Object[]{this}) : this.skuPropertyId;
    }

    @Nullable
    public final String getSkuPropertyName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-874374437") ? (String) iSurgeon.surgeon$dispatch("-874374437", new Object[]{this}) : this.skuPropertyName;
    }

    @Nullable
    public final String getSkuSizePanelButtonText() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1647465955") ? (String) iSurgeon.surgeon$dispatch("-1647465955", new Object[]{this}) : this.skuSizePanelButtonText;
    }

    @Nullable
    public final String getSkuSizePanelTitle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "152394224") ? (String) iSurgeon.surgeon$dispatch("152394224", new Object[]{this}) : this.skuSizePanelTitle;
    }

    public final boolean hasValidSizeInfo() {
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2104710015")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("2104710015", new Object[]{this})).booleanValue();
        }
        GalaxyProductDetail.GalaxySizeInfo galaxySizeInfo = this.sizeInfo;
        return (galaxySizeInfo == null || !galaxySizeInfo.hasSizeInfo || galaxySizeInfo == null || (str = galaxySizeInfo.url) == null || str.length() <= 0) ? false : true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r2v23, types: [int] */
    /* JADX WARN: Type inference failed for: r4v11, types: [int] */
    /* JADX WARN: Type inference failed for: r4v29 */
    /* JADX WARN: Type inference failed for: r4v30 */
    /* JADX WARN: Type inference failed for: r4v33 */
    /* JADX WARN: Type inference failed for: r4v34 */
    /* JADX WARN: Type inference failed for: r4v9, types: [int] */
    public int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-988023292")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-988023292", new Object[]{this})).intValue();
        }
        int iHashCode = this.skuPropertyId.hashCode() * 31;
        String str = this.skuPropertyName;
        int iB = a.b((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.propValues);
        GalaxyProductDetail.GalaxySizeInfo galaxySizeInfo = this.sizeInfo;
        int iHashCode2 = (iB + (galaxySizeInfo == null ? 0 : galaxySizeInfo.hashCode())) * 31;
        boolean z = this.showTypeColor;
        ?? r4 = z;
        if (z) {
            r4 = 1;
        }
        int i = (iHashCode2 + r4) * 31;
        boolean z2 = this.hasSkuImage;
        ?? r5 = z2;
        if (z2) {
            r5 = 1;
        }
        int i2 = (i + r5) * 31;
        String str2 = this.defaultCountry;
        int iHashCode3 = (i2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<GalaxyProductDetail.GalaxyCountryItem> list = this.countryList;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        String str3 = this.skuSizePanelButtonText;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.skuSizePanelTitle;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.sizeTipTitle;
        int iHashCode7 = (iHashCode6 + (str5 != null ? str5.hashCode() : 0)) * 31;
        boolean z3 = this.localFake;
        return iHashCode7 + (z3 ? 1 : z3);
    }

    public final void setCountryList(@Nullable List<GalaxyProductDetail.GalaxyCountryItem> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1622136085")) {
            iSurgeon.surgeon$dispatch("-1622136085", new Object[]{this, list});
        } else {
            this.countryList = list;
        }
    }

    public final void setDefaultCountry(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "39484497")) {
            iSurgeon.surgeon$dispatch("39484497", new Object[]{this, str});
        } else {
            this.defaultCountry = str;
        }
    }

    public final void setHasSkuImage(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1036275646")) {
            iSurgeon.surgeon$dispatch("1036275646", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.hasSkuImage = z;
        }
    }

    public final void setLocalFake(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1849097190")) {
            iSurgeon.surgeon$dispatch("1849097190", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.localFake = z;
        }
    }

    public final void setNeedToDisplay(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-245459881")) {
            iSurgeon.surgeon$dispatch("-245459881", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.needToDisplay = z;
        }
    }

    public final void setPropValues(@NotNull List<GalaxySKUPropertyValue> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1876339096")) {
            iSurgeon.surgeon$dispatch("-1876339096", new Object[]{this, list});
        } else {
            i.f(list, "<set-?>");
            this.propValues = list;
        }
    }

    public final void setPropertySizeChartInfoForWigs(@Nullable List<GalaxyProductDetail.GalaxySKUPropertySizeInfo> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "612486556")) {
            iSurgeon.surgeon$dispatch("612486556", new Object[]{this, list});
        } else {
            this.propertySizeChartInfoForWigs = list;
        }
    }

    public final void setShowTypeColor(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1699889874")) {
            iSurgeon.surgeon$dispatch("1699889874", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.showTypeColor = z;
        }
    }

    public final void setSizeInfo(@Nullable GalaxyProductDetail.GalaxySizeInfo galaxySizeInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1071889250")) {
            iSurgeon.surgeon$dispatch("1071889250", new Object[]{this, galaxySizeInfo});
        } else {
            this.sizeInfo = galaxySizeInfo;
        }
    }

    public final void setSizeTipTitle(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-226045400")) {
            iSurgeon.surgeon$dispatch("-226045400", new Object[]{this, str});
        } else {
            this.sizeTipTitle = str;
        }
    }

    public final void setSkuPropertyId(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "456148779")) {
            iSurgeon.surgeon$dispatch("456148779", new Object[]{this, str});
        } else {
            i.f(str, "<set-?>");
            this.skuPropertyId = str;
        }
    }

    public final void setSkuPropertyName(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1053990405")) {
            iSurgeon.surgeon$dispatch("-1053990405", new Object[]{this, str});
        } else {
            this.skuPropertyName = str;
        }
    }

    public final void setSkuSizePanelButtonText(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1916979041")) {
            iSurgeon.surgeon$dispatch("1916979041", new Object[]{this, str});
        } else {
            this.skuSizePanelButtonText = str;
        }
    }

    public final void setSkuSizePanelTitle(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1440248454")) {
            iSurgeon.surgeon$dispatch("1440248454", new Object[]{this, str});
        } else {
            this.skuSizePanelTitle = str;
        }
    }

    @NotNull
    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2136479360")) {
            return (String) iSurgeon.surgeon$dispatch("2136479360", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("GalaxySKUProperty(skuPropertyId=");
        sb.append(this.skuPropertyId);
        sb.append(", skuPropertyName=");
        sb.append(this.skuPropertyName);
        sb.append(", propValues=");
        sb.append(this.propValues);
        sb.append(", sizeInfo=");
        sb.append(this.sizeInfo);
        sb.append(", showTypeColor=");
        sb.append(this.showTypeColor);
        sb.append(", hasSkuImage=");
        sb.append(this.hasSkuImage);
        sb.append(", defaultCountry=");
        sb.append(this.defaultCountry);
        sb.append(", countryList=");
        sb.append(this.countryList);
        sb.append(", skuSizePanelButtonText=");
        sb.append(this.skuSizePanelButtonText);
        sb.append(", skuSizePanelTitle=");
        sb.append(this.skuSizePanelTitle);
        sb.append(", sizeTipTitle=");
        sb.append(this.sizeTipTitle);
        sb.append(", localFake=");
        return c.c(sb, this.localFake, ')');
    }

    public /* synthetic */ GalaxySKUProperty(String str, String str2, List list, GalaxyProductDetail.GalaxySizeInfo galaxySizeInfo, boolean z, boolean z2, String str3, List list2, String str4, String str5, String str6, boolean z3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : str2, list, galaxySizeInfo, z, z2, str3, list2, (i & 256) != 0 ? null : str4, (i & 512) != 0 ? null : str5, (i & 1024) != 0 ? null : str6, (i & 2048) != 0 ? false : z3);
    }
}
