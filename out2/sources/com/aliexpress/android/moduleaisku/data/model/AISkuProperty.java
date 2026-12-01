package com.aliexpress.android.moduleaisku.data.model;

import android.taobao.windvane.embed.a;
import androidx.recyclerview.widget.c;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.countrypickerv2.CyPrCtPickerV2ResultParams;
import com.aliexpress.module.product.service.pojo.ProductDetail;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u008b\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\u0010\u0010\u000e\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u000b¢\u0006\u0002\u0010\u0014J\t\u0010;\u001a\u00020\u0003HÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010>\u001a\u00020\u000bHÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\tHÆ\u0003J\t\u0010B\u001a\u00020\u000bHÆ\u0003J\t\u0010C\u001a\u00020\u000bHÆ\u0003J\u000b\u0010D\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0013\u0010E\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0018\u00010\u0006HÆ\u0003J\u000b\u0010F\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u009d\u0001\u0010G\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\u0012\b\u0002\u0010\u000e\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0018\u00010\u00062\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0013\u001a\u00020\u000bHÆ\u0001J\u0013\u0010H\u001a\u00020\u000b2\b\u0010I\u001a\u0004\u0018\u00010JHÖ\u0003J\u0006\u0010K\u001a\u00020\u000bJ\t\u0010L\u001a\u00020MHÖ\u0001J\u0006\u0010N\u001a\u00020\u000bJ\t\u0010O\u001a\u00020\u0003HÖ\u0001R$\u0010\u000e\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001c\u0010\r\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001a\u0010\f\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u001e\"\u0004\b!\u0010 R\u001a\u0010\u0013\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u001e\"\u0004\b#\u0010 R\u001a\u0010$\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u001e\"\u0004\b&\u0010 R \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u0016\"\u0004\b(\u0010\u0018R\"\u0010)\u001a\n\u0012\u0004\u0012\u00020*\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\u0016\"\u0004\b,\u0010\u0018R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010\u001a\"\u0004\b2\u0010\u001cR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u0010\u001a\"\u0004\b4\u0010\u001cR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010\u001a\"\u0004\b6\u0010\u001cR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u0010\u001a\"\u0004\b8\u0010\u001cR\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010\u001a\"\u0004\b:\u0010\u001c¨\u0006P"}, d2 = {"Lcom/aliexpress/android/moduleaisku/data/model/AISkuProperty;", "Ljava/io/Serializable;", "skuPropertyId", InitSecurityBridge.BLANK_STRING, "skuPropertyName", "propValues", InitSecurityBridge.BLANK_STRING, "Lcom/aliexpress/android/moduleaisku/data/model/AISkuPropertyValue;", "sizeInfo", "Lcom/aliexpress/module/product/service/pojo/ProductDetail$SizeInfo;", "isShowTypeColor", InitSecurityBridge.BLANK_STRING, "hasSkuImage", "defaultCountry", "countryList", "Lcom/aliexpress/module/product/service/pojo/ProductDetail$CountryItem;", "skuSizePanelButton", "skuSizePanelTitle", "sizeTipTitle", "localFake", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/aliexpress/module/product/service/pojo/ProductDetail$SizeInfo;ZZLjava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "getCountryList", "()Ljava/util/List;", "setCountryList", "(Ljava/util/List;)V", "getDefaultCountry", "()Ljava/lang/String;", "setDefaultCountry", "(Ljava/lang/String;)V", "getHasSkuImage", "()Z", "setHasSkuImage", "(Z)V", "setShowTypeColor", "getLocalFake", "setLocalFake", "needToDisplay", "getNeedToDisplay", "setNeedToDisplay", "getPropValues", "setPropValues", "propertySizeChartInfoForWigs", "Lcom/aliexpress/module/product/service/pojo/ProductDetail$SKUPropertySizeInfo;", "getPropertySizeChartInfoForWigs", "setPropertySizeChartInfoForWigs", "getSizeInfo", "()Lcom/aliexpress/module/product/service/pojo/ProductDetail$SizeInfo;", "setSizeInfo", "(Lcom/aliexpress/module/product/service/pojo/ProductDetail$SizeInfo;)V", "getSizeTipTitle", "setSizeTipTitle", "getSkuPropertyId", "setSkuPropertyId", "getSkuPropertyName", "setSkuPropertyName", "getSkuSizePanelButton", "setSkuSizePanelButton", "getSkuSizePanelTitle", "setSkuSizePanelTitle", "component1", "component10", "component11", "component12", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", CyPrCtPickerV2ResultParams.TYPE_OTHER, InitSecurityBridge.BLANK_STRING, "hasValidSizeInfo", "hashCode", InitSecurityBridge.BLANK_STRING, "isShipFrom", "toString", "module-aisku_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class AISkuProperty implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private List<? extends ProductDetail.CountryItem> countryList;

    @Nullable
    private String defaultCountry;
    private boolean hasSkuImage;
    private boolean isShowTypeColor;
    private boolean localFake;
    private boolean needToDisplay;

    @NotNull
    private List<AISkuPropertyValue> propValues;

    @Nullable
    private List<? extends ProductDetail.SKUPropertySizeInfo> propertySizeChartInfoForWigs;

    @Nullable
    private ProductDetail.SizeInfo sizeInfo;

    @Nullable
    private String sizeTipTitle;

    @NotNull
    private String skuPropertyId;

    @Nullable
    private String skuPropertyName;

    @Nullable
    private String skuSizePanelButton;

    @Nullable
    private String skuSizePanelTitle;

    public AISkuProperty(@NotNull String str, @Nullable String str2, @NotNull List<AISkuPropertyValue> list, @Nullable ProductDetail.SizeInfo sizeInfo, boolean z, boolean z2, @Nullable String str3, @Nullable List<? extends ProductDetail.CountryItem> list2, @Nullable String str4, @Nullable String str5, @Nullable String str6, boolean z3) {
        i.f(str, "skuPropertyId");
        i.f(list, "propValues");
        this.skuPropertyId = str;
        this.skuPropertyName = str2;
        this.propValues = list;
        this.sizeInfo = sizeInfo;
        this.isShowTypeColor = z;
        this.hasSkuImage = z2;
        this.defaultCountry = str3;
        this.countryList = list2;
        this.skuSizePanelButton = str4;
        this.skuSizePanelTitle = str5;
        this.sizeTipTitle = str6;
        this.localFake = z3;
        this.needToDisplay = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AISkuProperty copy$default(AISkuProperty aISkuProperty, String str, String str2, List list, ProductDetail.SizeInfo sizeInfo, boolean z, boolean z2, String str3, List list2, String str4, String str5, String str6, boolean z3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = aISkuProperty.skuPropertyId;
        }
        if ((i & 2) != 0) {
            str2 = aISkuProperty.skuPropertyName;
        }
        if ((i & 4) != 0) {
            list = aISkuProperty.propValues;
        }
        if ((i & 8) != 0) {
            sizeInfo = aISkuProperty.sizeInfo;
        }
        if ((i & 16) != 0) {
            z = aISkuProperty.isShowTypeColor;
        }
        if ((i & 32) != 0) {
            z2 = aISkuProperty.hasSkuImage;
        }
        if ((i & 64) != 0) {
            str3 = aISkuProperty.defaultCountry;
        }
        if ((i & 128) != 0) {
            list2 = aISkuProperty.countryList;
        }
        if ((i & 256) != 0) {
            str4 = aISkuProperty.skuSizePanelButton;
        }
        if ((i & 512) != 0) {
            str5 = aISkuProperty.skuSizePanelTitle;
        }
        if ((i & 1024) != 0) {
            str6 = aISkuProperty.sizeTipTitle;
        }
        if ((i & 2048) != 0) {
            z3 = aISkuProperty.localFake;
        }
        String str7 = str6;
        boolean z4 = z3;
        String str8 = str4;
        String str9 = str5;
        String str10 = str3;
        List list3 = list2;
        boolean z5 = z;
        boolean z6 = z2;
        return aISkuProperty.copy(str, str2, list, sizeInfo, z5, z6, str10, list3, str8, str9, str7, z4);
    }

    @NotNull
    public final String component1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1665823588") ? (String) iSurgeon.surgeon$dispatch("1665823588", new Object[]{this}) : this.skuPropertyId;
    }

    @Nullable
    public final String component10() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-798102654") ? (String) iSurgeon.surgeon$dispatch("-798102654", new Object[]{this}) : this.skuSizePanelTitle;
    }

    @Nullable
    public final String component11() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-586751741") ? (String) iSurgeon.surgeon$dispatch("-586751741", new Object[]{this}) : this.sizeTipTitle;
    }

    public final boolean component12() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-908916320") ? ((Boolean) iSurgeon.surgeon$dispatch("-908916320", new Object[]{this})).booleanValue() : this.localFake;
    }

    @Nullable
    public final String component2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1877174501") ? (String) iSurgeon.surgeon$dispatch("1877174501", new Object[]{this}) : this.skuPropertyName;
    }

    @NotNull
    public final List<AISkuPropertyValue> component3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "180614541") ? (List) iSurgeon.surgeon$dispatch("180614541", new Object[]{this}) : this.propValues;
    }

    @Nullable
    public final ProductDetail.SizeInfo component4() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-511049126") ? (ProductDetail.SizeInfo) iSurgeon.surgeon$dispatch("-511049126", new Object[]{this}) : this.sizeInfo;
    }

    public final boolean component5() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1968872900") ? ((Boolean) iSurgeon.surgeon$dispatch("-1968872900", new Object[]{this})).booleanValue() : this.isShowTypeColor;
    }

    public final boolean component6() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1968843109") ? ((Boolean) iSurgeon.surgeon$dispatch("-1968843109", new Object[]{this})).booleanValue() : this.hasSkuImage;
    }

    @Nullable
    public final String component7() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1361038230") ? (String) iSurgeon.surgeon$dispatch("-1361038230", new Object[]{this}) : this.defaultCountry;
    }

    @Nullable
    public final List<ProductDetail.CountryItem> component8() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "253222482") ? (List) iSurgeon.surgeon$dispatch("253222482", new Object[]{this}) : this.countryList;
    }

    @Nullable
    public final String component9() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-938336404") ? (String) iSurgeon.surgeon$dispatch("-938336404", new Object[]{this}) : this.skuSizePanelButton;
    }

    @NotNull
    public final AISkuProperty copy(@NotNull String skuPropertyId, @Nullable String skuPropertyName, @NotNull List<AISkuPropertyValue> propValues, @Nullable ProductDetail.SizeInfo sizeInfo, boolean isShowTypeColor, boolean hasSkuImage, @Nullable String defaultCountry, @Nullable List<? extends ProductDetail.CountryItem> countryList, @Nullable String skuSizePanelButton, @Nullable String skuSizePanelTitle, @Nullable String sizeTipTitle, boolean localFake) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "426575399")) {
            return (AISkuProperty) iSurgeon.surgeon$dispatch("426575399", new Object[]{this, skuPropertyId, skuPropertyName, propValues, sizeInfo, Boolean.valueOf(isShowTypeColor), Boolean.valueOf(hasSkuImage), defaultCountry, countryList, skuSizePanelButton, skuSizePanelTitle, sizeTipTitle, Boolean.valueOf(localFake)});
        }
        i.f(skuPropertyId, "skuPropertyId");
        i.f(propValues, "propValues");
        return new AISkuProperty(skuPropertyId, skuPropertyName, propValues, sizeInfo, isShowTypeColor, hasSkuImage, defaultCountry, countryList, skuSizePanelButton, skuSizePanelTitle, sizeTipTitle, localFake);
    }

    public boolean equals(@Nullable Object other) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-775732463")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-775732463", new Object[]{this, other})).booleanValue();
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof AISkuProperty)) {
            return false;
        }
        AISkuProperty aISkuProperty = (AISkuProperty) other;
        return i.a(this.skuPropertyId, aISkuProperty.skuPropertyId) && i.a(this.skuPropertyName, aISkuProperty.skuPropertyName) && i.a(this.propValues, aISkuProperty.propValues) && i.a(this.sizeInfo, aISkuProperty.sizeInfo) && this.isShowTypeColor == aISkuProperty.isShowTypeColor && this.hasSkuImage == aISkuProperty.hasSkuImage && i.a(this.defaultCountry, aISkuProperty.defaultCountry) && i.a(this.countryList, aISkuProperty.countryList) && i.a(this.skuSizePanelButton, aISkuProperty.skuSizePanelButton) && i.a(this.skuSizePanelTitle, aISkuProperty.skuSizePanelTitle) && i.a(this.sizeTipTitle, aISkuProperty.sizeTipTitle) && this.localFake == aISkuProperty.localFake;
    }

    @Nullable
    public final List<ProductDetail.CountryItem> getCountryList() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1286918571") ? (List) iSurgeon.surgeon$dispatch("-1286918571", new Object[]{this}) : this.countryList;
    }

    @Nullable
    public final String getDefaultCountry() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-368664335") ? (String) iSurgeon.surgeon$dispatch("-368664335", new Object[]{this}) : this.defaultCountry;
    }

    public final boolean getHasSkuImage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-797239918") ? ((Boolean) iSurgeon.surgeon$dispatch("-797239918", new Object[]{this})).booleanValue() : this.hasSkuImage;
    }

    public final boolean getLocalFake() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1447505302") ? ((Boolean) iSurgeon.surgeon$dispatch("-1447505302", new Object[]{this})).booleanValue() : this.localFake;
    }

    public final boolean getNeedToDisplay() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1077261351") ? ((Boolean) iSurgeon.surgeon$dispatch("-1077261351", new Object[]{this})).booleanValue() : this.needToDisplay;
    }

    @NotNull
    public final List<AISkuPropertyValue> getPropValues() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1064070232") ? (List) iSurgeon.surgeon$dispatch("-1064070232", new Object[]{this}) : this.propValues;
    }

    @Nullable
    public final List<ProductDetail.SKUPropertySizeInfo> getPropertySizeChartInfoForWigs() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2117101556") ? (List) iSurgeon.surgeon$dispatch("2117101556", new Object[]{this}) : this.propertySizeChartInfoForWigs;
    }

    @Nullable
    public final ProductDetail.SizeInfo getSizeInfo() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-735462442") ? (ProductDetail.SizeInfo) iSurgeon.surgeon$dispatch("-735462442", new Object[]{this}) : this.sizeInfo;
    }

    @Nullable
    public final String getSizeTipTitle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-418102726") ? (String) iSurgeon.surgeon$dispatch("-418102726", new Object[]{this}) : this.sizeTipTitle;
    }

    @NotNull
    public final String getSkuPropertyId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1038279783") ? (String) iSurgeon.surgeon$dispatch("1038279783", new Object[]{this}) : this.skuPropertyId;
    }

    @Nullable
    public final String getSkuPropertyName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1425341847") ? (String) iSurgeon.surgeon$dispatch("1425341847", new Object[]{this}) : this.skuPropertyName;
    }

    @Nullable
    public final String getSkuSizePanelButton() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "25982868") ? (String) iSurgeon.surgeon$dispatch("25982868", new Object[]{this}) : this.skuSizePanelButton;
    }

    @Nullable
    public final String getSkuSizePanelTitle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1728414292") ? (String) iSurgeon.surgeon$dispatch("-1728414292", new Object[]{this}) : this.skuSizePanelTitle;
    }

    public final boolean hasValidSizeInfo() {
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1154208323")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1154208323", new Object[]{this})).booleanValue();
        }
        ProductDetail.SizeInfo sizeInfo = this.sizeInfo;
        return (sizeInfo == null || !sizeInfo.hasSizeInfo || sizeInfo == null || (str = sizeInfo.sizeInfoUrl) == null || str.length() <= 0) ? false : true;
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
        if (InstrumentAPI.support(iSurgeon, "-1397655352")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1397655352", new Object[]{this})).intValue();
        }
        int iHashCode = this.skuPropertyId.hashCode() * 31;
        String str = this.skuPropertyName;
        int iB = a.b((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.propValues);
        ProductDetail.SizeInfo sizeInfo = this.sizeInfo;
        int iHashCode2 = (iB + (sizeInfo == null ? 0 : sizeInfo.hashCode())) * 31;
        boolean z = this.isShowTypeColor;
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
        List<? extends ProductDetail.CountryItem> list = this.countryList;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        String str3 = this.skuSizePanelButton;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.skuSizePanelTitle;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.sizeTipTitle;
        int iHashCode7 = (iHashCode6 + (str5 != null ? str5.hashCode() : 0)) * 31;
        boolean z3 = this.localFake;
        return iHashCode7 + (z3 ? 1 : z3);
    }

    public final boolean isShipFrom() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1944412868") ? ((Boolean) iSurgeon.surgeon$dispatch("1944412868", new Object[]{this})).booleanValue() : i.a(this.skuPropertyId, "200007763");
    }

    public final boolean isShowTypeColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-297840708") ? ((Boolean) iSurgeon.surgeon$dispatch("-297840708", new Object[]{this})).booleanValue() : this.isShowTypeColor;
    }

    public final void setCountryList(@Nullable List<? extends ProductDetail.CountryItem> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1995539119")) {
            iSurgeon.surgeon$dispatch("1995539119", new Object[]{this, list});
        } else {
            this.countryList = list;
        }
    }

    public final void setDefaultCountry(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1955766515")) {
            iSurgeon.surgeon$dispatch("-1955766515", new Object[]{this, str});
        } else {
            this.defaultCountry = str;
        }
    }

    public final void setHasSkuImage(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1975445626")) {
            iSurgeon.surgeon$dispatch("1975445626", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.hasSkuImage = z;
        }
    }

    public final void setLocalFake(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "540578722")) {
            iSurgeon.surgeon$dispatch("540578722", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.localFake = z;
        }
    }

    public final void setNeedToDisplay(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "353758739")) {
            iSurgeon.surgeon$dispatch("353758739", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.needToDisplay = z;
        }
    }

    public final void setPropValues(@NotNull List<AISkuPropertyValue> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1898187228")) {
            iSurgeon.surgeon$dispatch("-1898187228", new Object[]{this, list});
        } else {
            i.f(list, "<set-?>");
            this.propValues = list;
        }
    }

    public final void setPropertySizeChartInfoForWigs(@Nullable List<? extends ProductDetail.SKUPropertySizeInfo> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1988785752")) {
            iSurgeon.surgeon$dispatch("1988785752", new Object[]{this, list});
        } else {
            this.propertySizeChartInfoForWigs = list;
        }
    }

    public final void setShowTypeColor(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1995858802")) {
            iSurgeon.surgeon$dispatch("-1995858802", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.isShowTypeColor = z;
        }
    }

    public final void setSizeInfo(@Nullable ProductDetail.SizeInfo sizeInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "848795432")) {
            iSurgeon.surgeon$dispatch("848795432", new Object[]{this, sizeInfo});
        } else {
            this.sizeInfo = sizeInfo;
        }
    }

    public final void setSizeTipTitle(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "321598436")) {
            iSurgeon.surgeon$dispatch("321598436", new Object[]{this, str});
        } else {
            this.sizeTipTitle = str;
        }
    }

    public final void setSkuPropertyId(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "253238511")) {
            iSurgeon.surgeon$dispatch("253238511", new Object[]{this, str});
        } else {
            i.f(str, "<set-?>");
            this.skuPropertyId = str;
        }
    }

    public final void setSkuPropertyName(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1517737663")) {
            iSurgeon.surgeon$dispatch("1517737663", new Object[]{this, str});
        } else {
            this.skuPropertyName = str;
        }
    }

    public final void setSkuSizePanelButton(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "763462346")) {
            iSurgeon.surgeon$dispatch("763462346", new Object[]{this, str});
        } else {
            this.skuSizePanelButton = str;
        }
    }

    public final void setSkuSizePanelTitle(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1030240694")) {
            iSurgeon.surgeon$dispatch("-1030240694", new Object[]{this, str});
        } else {
            this.skuSizePanelTitle = str;
        }
    }

    @NotNull
    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1461193668")) {
            return (String) iSurgeon.surgeon$dispatch("-1461193668", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("AISkuProperty(skuPropertyId=");
        sb.append(this.skuPropertyId);
        sb.append(", skuPropertyName=");
        sb.append(this.skuPropertyName);
        sb.append(", propValues=");
        sb.append(this.propValues);
        sb.append(", sizeInfo=");
        sb.append(this.sizeInfo);
        sb.append(", isShowTypeColor=");
        sb.append(this.isShowTypeColor);
        sb.append(", hasSkuImage=");
        sb.append(this.hasSkuImage);
        sb.append(", defaultCountry=");
        sb.append(this.defaultCountry);
        sb.append(", countryList=");
        sb.append(this.countryList);
        sb.append(", skuSizePanelButton=");
        sb.append(this.skuSizePanelButton);
        sb.append(", skuSizePanelTitle=");
        sb.append(this.skuSizePanelTitle);
        sb.append(", sizeTipTitle=");
        sb.append(this.sizeTipTitle);
        sb.append(", localFake=");
        return c.c(sb, this.localFake, ')');
    }

    public /* synthetic */ AISkuProperty(String str, String str2, List list, ProductDetail.SizeInfo sizeInfo, boolean z, boolean z2, String str3, List list2, String str4, String str5, String str6, boolean z3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : str2, list, sizeInfo, z, z2, str3, list2, (i & 256) != 0 ? null : str4, (i & 512) != 0 ? null : str5, (i & 1024) != 0 ? null : str6, (i & 2048) != 0 ? false : z3);
    }
}
