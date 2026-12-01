package com.aliexpress.android.moduleaisku.legacy.detail.data.sku;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaisku.legacy.detail.data.kerneldata.GalaxyAmount;
import com.aliexpress.android.moduleaisku.legacy.detail.data.productdetail.GalaxySKUPrice;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.countrypickerv2.CyPrCtPickerV2ResultParams;
import java.io.Serializable;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b7\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001BÑ\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\f\u001a\u00020\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0005\u0012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u0015\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0017\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u001f¢\u0006\u0002\u0010 J\t\u0010@\u001a\u00020\u0003HÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0011\u0010B\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011HÆ\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000f\u0010D\u001a\b\u0012\u0004\u0012\u00020\u00050\u0015HÆ\u0003J\t\u0010E\u001a\u00020\u0017HÆ\u0003J\t\u0010F\u001a\u00020\u0017HÆ\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\u001aHÆ\u0003J\u000b\u0010H\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010I\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010J\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010K\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010L\u001a\u0004\u0018\u00010\u001fHÆ\u0003J\u000b\u0010M\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010N\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010O\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010P\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010Q\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010R\u001a\u00020\rHÆ\u0003J\u000b\u0010S\u001a\u0004\u0018\u00010\u0005HÆ\u0003Jû\u0001\u0010T\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00112\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u00172\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001fHÆ\u0001J\u0013\u0010U\u001a\u00020\u00172\b\u0010V\u001a\u0004\u0018\u00010WHÖ\u0003J\t\u0010X\u001a\u00020\rHÖ\u0001J\t\u0010Y\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\"R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\"R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\"R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u0011\u0010\u0018\u001a\u00020\u0017¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0013\u0010\u001e\u001a\u0004\u0018\u00010\u001f¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\"R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u0015¢\u0006\b\n\u0000\u001a\u0004\b/\u00100R\u0019\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b1\u00102R\u0011\u0010\u0016\u001a\u00020\u0017¢\u0006\b\n\u0000\u001a\u0004\b3\u0010+R\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b4\u0010'R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b5\u0010'R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u001a¢\u0006\b\n\u0000\u001a\u0004\b6\u00107R\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b8\u0010'R\u0013\u0010\u001d\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b9\u0010'R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b:\u0010;R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b<\u0010'R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b=\u0010>R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b?\u0010'¨\u0006Z"}, d2 = {"Lcom/aliexpress/android/moduleaisku/legacy/detail/data/sku/GalaxySKUInfo;", "Ljava/io/Serializable;", "skuId", InitSecurityBridge.BLANK_STRING, "skuAttr", InitSecurityBridge.BLANK_STRING, "displayPrice", "Lcom/aliexpress/android/moduleaisku/legacy/detail/data/kerneldata/GalaxyAmount;", "bulkPrice", "bigSaleSkuPriceAmount", "originPrice", "activityPrice", "stock", InitSecurityBridge.BLANK_STRING, "skuPropertyIds", "stockExtraInfo", "propValueList", InitSecurityBridge.BLANK_STRING, "Lcom/aliexpress/android/moduleaisku/legacy/detail/data/sku/GalaxySKUPropertyValue;", "freightExt", "propValueIdSet", InitSecurityBridge.BLANK_STRING, "salable", InitSecurityBridge.BLANK_STRING, "hideOriPrice", "skuDailyAmount", "Lcom/aliexpress/android/moduleaisku/legacy/detail/data/productdetail/GalaxySKUPrice$SkuDailyAmount;", "skuDailyAmountLocal", "salePriceColor", "skuExtraTips", "limitBuyInfo", "Lcom/aliexpress/android/moduleaisku/legacy/detail/data/productdetail/GalaxySKUPrice$LimitBuyInfo;", "(JLjava/lang/String;Lcom/aliexpress/android/moduleaisku/legacy/detail/data/kerneldata/GalaxyAmount;Lcom/aliexpress/android/moduleaisku/legacy/detail/data/kerneldata/GalaxyAmount;Lcom/aliexpress/android/moduleaisku/legacy/detail/data/kerneldata/GalaxyAmount;Lcom/aliexpress/android/moduleaisku/legacy/detail/data/kerneldata/GalaxyAmount;Lcom/aliexpress/android/moduleaisku/legacy/detail/data/kerneldata/GalaxyAmount;ILjava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/util/Set;ZZLcom/aliexpress/android/moduleaisku/legacy/detail/data/productdetail/GalaxySKUPrice$SkuDailyAmount;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/aliexpress/android/moduleaisku/legacy/detail/data/productdetail/GalaxySKUPrice$LimitBuyInfo;)V", "getActivityPrice", "()Lcom/aliexpress/android/moduleaisku/legacy/detail/data/kerneldata/GalaxyAmount;", "getBigSaleSkuPriceAmount", "getBulkPrice", "getDisplayPrice", "getFreightExt", "()Ljava/lang/String;", "setFreightExt", "(Ljava/lang/String;)V", "getHideOriPrice", "()Z", "getLimitBuyInfo", "()Lcom/aliexpress/android/moduleaisku/legacy/detail/data/productdetail/GalaxySKUPrice$LimitBuyInfo;", "getOriginPrice", "getPropValueIdSet", "()Ljava/util/Set;", "getPropValueList", "()Ljava/util/List;", "getSalable", "getSalePriceColor", "getSkuAttr", "getSkuDailyAmount", "()Lcom/aliexpress/android/moduleaisku/legacy/detail/data/productdetail/GalaxySKUPrice$SkuDailyAmount;", "getSkuDailyAmountLocal", "getSkuExtraTips", "getSkuId", "()J", "getSkuPropertyIds", "getStock", "()I", "getStockExtraInfo", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component20", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", CyPrCtPickerV2ResultParams.TYPE_OTHER, InitSecurityBridge.BLANK_STRING, "hashCode", "toString", "module-aisku_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class GalaxySKUInfo implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private final GalaxyAmount activityPrice;

    @Nullable
    private final GalaxyAmount bigSaleSkuPriceAmount;

    @Nullable
    private final GalaxyAmount bulkPrice;

    @Nullable
    private final GalaxyAmount displayPrice;

    @Nullable
    private String freightExt;
    private final boolean hideOriPrice;

    @Nullable
    private final GalaxySKUPrice.LimitBuyInfo limitBuyInfo;

    @Nullable
    private final GalaxyAmount originPrice;

    @NotNull
    private final Set<String> propValueIdSet;

    @Nullable
    private final List<GalaxySKUPropertyValue> propValueList;
    private final boolean salable;

    @Nullable
    private final String salePriceColor;

    @Nullable
    private final String skuAttr;

    @Nullable
    private final GalaxySKUPrice.SkuDailyAmount skuDailyAmount;

    @Nullable
    private final String skuDailyAmountLocal;

    @Nullable
    private final String skuExtraTips;
    private final long skuId;

    @Nullable
    private final String skuPropertyIds;
    private final int stock;

    @Nullable
    private final String stockExtraInfo;

    public GalaxySKUInfo(long j, @Nullable String str, @Nullable GalaxyAmount galaxyAmount, @Nullable GalaxyAmount galaxyAmount2, @Nullable GalaxyAmount galaxyAmount3, @Nullable GalaxyAmount galaxyAmount4, @Nullable GalaxyAmount galaxyAmount5, int i, @Nullable String str2, @Nullable String str3, @Nullable List<GalaxySKUPropertyValue> list, @Nullable String str4, @NotNull Set<String> set, boolean z, boolean z2, @Nullable GalaxySKUPrice.SkuDailyAmount skuDailyAmount, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable GalaxySKUPrice.LimitBuyInfo limitBuyInfo) {
        i.f(set, "propValueIdSet");
        this.skuId = j;
        this.skuAttr = str;
        this.displayPrice = galaxyAmount;
        this.bulkPrice = galaxyAmount2;
        this.bigSaleSkuPriceAmount = galaxyAmount3;
        this.originPrice = galaxyAmount4;
        this.activityPrice = galaxyAmount5;
        this.stock = i;
        this.skuPropertyIds = str2;
        this.stockExtraInfo = str3;
        this.propValueList = list;
        this.freightExt = str4;
        this.propValueIdSet = set;
        this.salable = z;
        this.hideOriPrice = z2;
        this.skuDailyAmount = skuDailyAmount;
        this.skuDailyAmountLocal = str5;
        this.salePriceColor = str6;
        this.skuExtraTips = str7;
        this.limitBuyInfo = limitBuyInfo;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GalaxySKUInfo copy$default(GalaxySKUInfo galaxySKUInfo, long j, String str, GalaxyAmount galaxyAmount, GalaxyAmount galaxyAmount2, GalaxyAmount galaxyAmount3, GalaxyAmount galaxyAmount4, GalaxyAmount galaxyAmount5, int i, String str2, String str3, List list, String str4, Set set, boolean z, boolean z2, GalaxySKUPrice.SkuDailyAmount skuDailyAmount, String str5, String str6, String str7, GalaxySKUPrice.LimitBuyInfo limitBuyInfo, int i2, Object obj) {
        GalaxySKUPrice.LimitBuyInfo limitBuyInfo2;
        String str8;
        long j2 = (i2 & 1) != 0 ? galaxySKUInfo.skuId : j;
        String str9 = (i2 & 2) != 0 ? galaxySKUInfo.skuAttr : str;
        GalaxyAmount galaxyAmount6 = (i2 & 4) != 0 ? galaxySKUInfo.displayPrice : galaxyAmount;
        GalaxyAmount galaxyAmount7 = (i2 & 8) != 0 ? galaxySKUInfo.bulkPrice : galaxyAmount2;
        GalaxyAmount galaxyAmount8 = (i2 & 16) != 0 ? galaxySKUInfo.bigSaleSkuPriceAmount : galaxyAmount3;
        GalaxyAmount galaxyAmount9 = (i2 & 32) != 0 ? galaxySKUInfo.originPrice : galaxyAmount4;
        GalaxyAmount galaxyAmount10 = (i2 & 64) != 0 ? galaxySKUInfo.activityPrice : galaxyAmount5;
        int i3 = (i2 & 128) != 0 ? galaxySKUInfo.stock : i;
        String str10 = (i2 & 256) != 0 ? galaxySKUInfo.skuPropertyIds : str2;
        String str11 = (i2 & 512) != 0 ? galaxySKUInfo.stockExtraInfo : str3;
        List list2 = (i2 & 1024) != 0 ? galaxySKUInfo.propValueList : list;
        String str12 = (i2 & 2048) != 0 ? galaxySKUInfo.freightExt : str4;
        Set set2 = (i2 & 4096) != 0 ? galaxySKUInfo.propValueIdSet : set;
        long j3 = j2;
        boolean z3 = (i2 & 8192) != 0 ? galaxySKUInfo.salable : z;
        boolean z4 = (i2 & 16384) != 0 ? galaxySKUInfo.hideOriPrice : z2;
        GalaxySKUPrice.SkuDailyAmount skuDailyAmount2 = (i2 & 32768) != 0 ? galaxySKUInfo.skuDailyAmount : skuDailyAmount;
        String str13 = (i2 & 65536) != 0 ? galaxySKUInfo.skuDailyAmountLocal : str5;
        String str14 = (i2 & 131072) != 0 ? galaxySKUInfo.salePriceColor : str6;
        String str15 = (i2 & 262144) != 0 ? galaxySKUInfo.skuExtraTips : str7;
        if ((i2 & 524288) != 0) {
            str8 = str15;
            limitBuyInfo2 = galaxySKUInfo.limitBuyInfo;
        } else {
            limitBuyInfo2 = limitBuyInfo;
            str8 = str15;
        }
        return galaxySKUInfo.copy(j3, str9, galaxyAmount6, galaxyAmount7, galaxyAmount8, galaxyAmount9, galaxyAmount10, i3, str10, str11, list2, str12, set2, z3, z4, skuDailyAmount2, str13, str14, str8, limitBuyInfo2);
    }

    public final long component1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "831859") ? ((Long) iSurgeon.surgeon$dispatch("831859", new Object[]{this})).longValue() : this.skuId;
    }

    @Nullable
    public final String component10() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "311918981") ? (String) iSurgeon.surgeon$dispatch("311918981", new Object[]{this}) : this.stockExtraInfo;
    }

    @Nullable
    public final List<GalaxySKUPropertyValue> component11() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "786806317") ? (List) iSurgeon.surgeon$dispatch("786806317", new Object[]{this}) : this.propValueList;
    }

    @Nullable
    public final String component12() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "734620807") ? (String) iSurgeon.surgeon$dispatch("734620807", new Object[]{this}) : this.freightExt;
    }

    @NotNull
    public final Set<String> component13() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1218029447") ? (Set) iSurgeon.surgeon$dispatch("1218029447", new Object[]{this}) : this.propValueIdSet;
    }

    public final boolean component14() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "26143227") ? ((Boolean) iSurgeon.surgeon$dispatch("26143227", new Object[]{this})).booleanValue() : this.salable;
    }

    public final boolean component15() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "26173018") ? ((Boolean) iSurgeon.surgeon$dispatch("26173018", new Object[]{this})).booleanValue() : this.hideOriPrice;
    }

    @Nullable
    public final GalaxySKUPrice.SkuDailyAmount component16() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1206409873") ? (GalaxySKUPrice.SkuDailyAmount) iSurgeon.surgeon$dispatch("1206409873", new Object[]{this}) : this.skuDailyAmount;
    }

    @Nullable
    public final String component17() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1791375372") ? (String) iSurgeon.surgeon$dispatch("1791375372", new Object[]{this}) : this.skuDailyAmountLocal;
    }

    @Nullable
    public final String component18() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2002726285") ? (String) iSurgeon.surgeon$dispatch("2002726285", new Object[]{this}) : this.salePriceColor;
    }

    @Nullable
    public final String component19() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2080890098") ? (String) iSurgeon.surgeon$dispatch("-2080890098", new Object[]{this}) : this.skuExtraTips;
    }

    @Nullable
    public final String component2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1358792322") ? (String) iSurgeon.surgeon$dispatch("1358792322", new Object[]{this}) : this.skuAttr;
    }

    @Nullable
    public final GalaxySKUPrice.LimitBuyInfo component20() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1345292973") ? (GalaxySKUPrice.LimitBuyInfo) iSurgeon.surgeon$dispatch("-1345292973", new Object[]{this}) : this.limitBuyInfo;
    }

    @Nullable
    public final GalaxyAmount component3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1404530794") ? (GalaxyAmount) iSurgeon.surgeon$dispatch("-1404530794", new Object[]{this}) : this.displayPrice;
    }

    @Nullable
    public final GalaxyAmount component4() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-621151819") ? (GalaxyAmount) iSurgeon.surgeon$dispatch("-621151819", new Object[]{this}) : this.bulkPrice;
    }

    @Nullable
    public final GalaxyAmount component5() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "162227156") ? (GalaxyAmount) iSurgeon.surgeon$dispatch("162227156", new Object[]{this}) : this.bigSaleSkuPriceAmount;
    }

    @Nullable
    public final GalaxyAmount component6() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "945606131") ? (GalaxyAmount) iSurgeon.surgeon$dispatch("945606131", new Object[]{this}) : this.originPrice;
    }

    @Nullable
    public final GalaxyAmount component7() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1728985106") ? (GalaxyAmount) iSurgeon.surgeon$dispatch("1728985106", new Object[]{this}) : this.activityPrice;
    }

    public final int component8() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1040395") ? ((Integer) iSurgeon.surgeon$dispatch("1040395", new Object[]{this})).intValue() : this.stock;
    }

    @Nullable
    public final String component9() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1456718583") ? (String) iSurgeon.surgeon$dispatch("-1456718583", new Object[]{this}) : this.skuPropertyIds;
    }

    @NotNull
    public final GalaxySKUInfo copy(long skuId, @Nullable String skuAttr, @Nullable GalaxyAmount displayPrice, @Nullable GalaxyAmount bulkPrice, @Nullable GalaxyAmount bigSaleSkuPriceAmount, @Nullable GalaxyAmount originPrice, @Nullable GalaxyAmount activityPrice, int stock, @Nullable String skuPropertyIds, @Nullable String stockExtraInfo, @Nullable List<GalaxySKUPropertyValue> propValueList, @Nullable String freightExt, @NotNull Set<String> propValueIdSet, boolean salable, boolean hideOriPrice, @Nullable GalaxySKUPrice.SkuDailyAmount skuDailyAmount, @Nullable String skuDailyAmountLocal, @Nullable String salePriceColor, @Nullable String skuExtraTips, @Nullable GalaxySKUPrice.LimitBuyInfo limitBuyInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1242863229")) {
            return (GalaxySKUInfo) iSurgeon.surgeon$dispatch("-1242863229", new Object[]{this, Long.valueOf(skuId), skuAttr, displayPrice, bulkPrice, bigSaleSkuPriceAmount, originPrice, activityPrice, Integer.valueOf(stock), skuPropertyIds, stockExtraInfo, propValueList, freightExt, propValueIdSet, Boolean.valueOf(salable), Boolean.valueOf(hideOriPrice), skuDailyAmount, skuDailyAmountLocal, salePriceColor, skuExtraTips, limitBuyInfo});
        }
        i.f(propValueIdSet, "propValueIdSet");
        return new GalaxySKUInfo(skuId, skuAttr, displayPrice, bulkPrice, bigSaleSkuPriceAmount, originPrice, activityPrice, stock, skuPropertyIds, stockExtraInfo, propValueList, freightExt, propValueIdSet, salable, hideOriPrice, skuDailyAmount, skuDailyAmountLocal, salePriceColor, skuExtraTips, limitBuyInfo);
    }

    public boolean equals(@Nullable Object other) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-86617452")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-86617452", new Object[]{this, other})).booleanValue();
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof GalaxySKUInfo)) {
            return false;
        }
        GalaxySKUInfo galaxySKUInfo = (GalaxySKUInfo) other;
        return this.skuId == galaxySKUInfo.skuId && i.a(this.skuAttr, galaxySKUInfo.skuAttr) && i.a(this.displayPrice, galaxySKUInfo.displayPrice) && i.a(this.bulkPrice, galaxySKUInfo.bulkPrice) && i.a(this.bigSaleSkuPriceAmount, galaxySKUInfo.bigSaleSkuPriceAmount) && i.a(this.originPrice, galaxySKUInfo.originPrice) && i.a(this.activityPrice, galaxySKUInfo.activityPrice) && this.stock == galaxySKUInfo.stock && i.a(this.skuPropertyIds, galaxySKUInfo.skuPropertyIds) && i.a(this.stockExtraInfo, galaxySKUInfo.stockExtraInfo) && i.a(this.propValueList, galaxySKUInfo.propValueList) && i.a(this.freightExt, galaxySKUInfo.freightExt) && i.a(this.propValueIdSet, galaxySKUInfo.propValueIdSet) && this.salable == galaxySKUInfo.salable && this.hideOriPrice == galaxySKUInfo.hideOriPrice && i.a(this.skuDailyAmount, galaxySKUInfo.skuDailyAmount) && i.a(this.skuDailyAmountLocal, galaxySKUInfo.skuDailyAmountLocal) && i.a(this.salePriceColor, galaxySKUInfo.salePriceColor) && i.a(this.skuExtraTips, galaxySKUInfo.skuExtraTips) && i.a(this.limitBuyInfo, galaxySKUInfo.limitBuyInfo);
    }

    @Nullable
    public final GalaxyAmount getActivityPrice() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-458882584") ? (GalaxyAmount) iSurgeon.surgeon$dispatch("-458882584", new Object[]{this}) : this.activityPrice;
    }

    @Nullable
    public final GalaxyAmount getBigSaleSkuPriceAmount() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "493743767") ? (GalaxyAmount) iSurgeon.surgeon$dispatch("493743767", new Object[]{this}) : this.bigSaleSkuPriceAmount;
    }

    @Nullable
    public final GalaxyAmount getBulkPrice() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1062216277") ? (GalaxyAmount) iSurgeon.surgeon$dispatch("-1062216277", new Object[]{this}) : this.bulkPrice;
    }

    @Nullable
    public final GalaxyAmount getDisplayPrice() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-533725645") ? (GalaxyAmount) iSurgeon.surgeon$dispatch("-533725645", new Object[]{this}) : this.displayPrice;
    }

    @Nullable
    public final String getFreightExt() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "383695357") ? (String) iSurgeon.surgeon$dispatch("383695357", new Object[]{this}) : this.freightExt;
    }

    public final boolean getHideOriPrice() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1871779616") ? ((Boolean) iSurgeon.surgeon$dispatch("1871779616", new Object[]{this})).booleanValue() : this.hideOriPrice;
    }

    @Nullable
    public final GalaxySKUPrice.LimitBuyInfo getLimitBuyInfo() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1329289535") ? (GalaxySKUPrice.LimitBuyInfo) iSurgeon.surgeon$dispatch("1329289535", new Object[]{this}) : this.limitBuyInfo;
    }

    @Nullable
    public final GalaxyAmount getOriginPrice() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-854519873") ? (GalaxyAmount) iSurgeon.surgeon$dispatch("-854519873", new Object[]{this}) : this.originPrice;
    }

    @NotNull
    public final Set<String> getPropValueIdSet() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2013213481") ? (Set) iSurgeon.surgeon$dispatch("-2013213481", new Object[]{this}) : this.propValueIdSet;
    }

    @Nullable
    public final List<GalaxySKUPropertyValue> getPropValueList() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1830858774") ? (List) iSurgeon.surgeon$dispatch("-1830858774", new Object[]{this}) : this.propValueList;
    }

    public final boolean getSalable() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-13971563") ? ((Boolean) iSurgeon.surgeon$dispatch("-13971563", new Object[]{this})).booleanValue() : this.salable;
    }

    @Nullable
    public final String getSalePriceColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1542881248") ? (String) iSurgeon.surgeon$dispatch("1542881248", new Object[]{this}) : this.salePriceColor;
    }

    @Nullable
    public final String getSkuAttr() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-684374875") ? (String) iSurgeon.surgeon$dispatch("-684374875", new Object[]{this}) : this.skuAttr;
    }

    @Nullable
    public final GalaxySKUPrice.SkuDailyAmount getSkuDailyAmount() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1761485175") ? (GalaxySKUPrice.SkuDailyAmount) iSurgeon.surgeon$dispatch("-1761485175", new Object[]{this}) : this.skuDailyAmount;
    }

    @Nullable
    public final String getSkuDailyAmountLocal() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1382535986") ? (String) iSurgeon.surgeon$dispatch("-1382535986", new Object[]{this}) : this.skuDailyAmountLocal;
    }

    @Nullable
    public final String getSkuExtraTips() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "660348778") ? (String) iSurgeon.surgeon$dispatch("660348778", new Object[]{this}) : this.skuExtraTips;
    }

    public final long getSkuId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-467130459") ? ((Long) iSurgeon.surgeon$dispatch("-467130459", new Object[]{this})).longValue() : this.skuId;
    }

    @Nullable
    public final String getSkuPropertyIds() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1505731429") ? (String) iSurgeon.surgeon$dispatch("1505731429", new Object[]{this}) : this.skuPropertyIds;
    }

    public final int getStock() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1217086746") ? ((Integer) iSurgeon.surgeon$dispatch("-1217086746", new Object[]{this})).intValue() : this.stock;
    }

    @Nullable
    public final String getStockExtraInfo() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1126110841") ? (String) iSurgeon.surgeon$dispatch("-1126110841", new Object[]{this}) : this.stockExtraInfo;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r3v26, types: [int] */
    /* JADX WARN: Type inference failed for: r3v28 */
    /* JADX WARN: Type inference failed for: r3v29 */
    public int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1281486411")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1281486411", new Object[]{this})).intValue();
        }
        long j = this.skuId;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        String str = this.skuAttr;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        GalaxyAmount galaxyAmount = this.displayPrice;
        int iHashCode2 = (iHashCode + (galaxyAmount == null ? 0 : galaxyAmount.hashCode())) * 31;
        GalaxyAmount galaxyAmount2 = this.bulkPrice;
        int iHashCode3 = (iHashCode2 + (galaxyAmount2 == null ? 0 : galaxyAmount2.hashCode())) * 31;
        GalaxyAmount galaxyAmount3 = this.bigSaleSkuPriceAmount;
        int iHashCode4 = (iHashCode3 + (galaxyAmount3 == null ? 0 : galaxyAmount3.hashCode())) * 31;
        GalaxyAmount galaxyAmount4 = this.originPrice;
        int iHashCode5 = (iHashCode4 + (galaxyAmount4 == null ? 0 : galaxyAmount4.hashCode())) * 31;
        GalaxyAmount galaxyAmount5 = this.activityPrice;
        int iHashCode6 = (((iHashCode5 + (galaxyAmount5 == null ? 0 : galaxyAmount5.hashCode())) * 31) + this.stock) * 31;
        String str2 = this.skuPropertyIds;
        int iHashCode7 = (iHashCode6 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.stockExtraInfo;
        int iHashCode8 = (iHashCode7 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<GalaxySKUPropertyValue> list = this.propValueList;
        int iHashCode9 = (iHashCode8 + (list == null ? 0 : list.hashCode())) * 31;
        String str4 = this.freightExt;
        int iHashCode10 = (this.propValueIdSet.hashCode() + ((iHashCode9 + (str4 == null ? 0 : str4.hashCode())) * 31)) * 31;
        boolean z = this.salable;
        ?? r3 = z;
        if (z) {
            r3 = 1;
        }
        int i2 = (iHashCode10 + r3) * 31;
        boolean z2 = this.hideOriPrice;
        int i3 = (i2 + (z2 ? 1 : z2)) * 31;
        GalaxySKUPrice.SkuDailyAmount skuDailyAmount = this.skuDailyAmount;
        int iHashCode11 = (i3 + (skuDailyAmount == null ? 0 : skuDailyAmount.hashCode())) * 31;
        String str5 = this.skuDailyAmountLocal;
        int iHashCode12 = (iHashCode11 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.salePriceColor;
        int iHashCode13 = (iHashCode12 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.skuExtraTips;
        int iHashCode14 = (iHashCode13 + (str7 == null ? 0 : str7.hashCode())) * 31;
        GalaxySKUPrice.LimitBuyInfo limitBuyInfo = this.limitBuyInfo;
        return iHashCode14 + (limitBuyInfo != null ? limitBuyInfo.hashCode() : 0);
    }

    public final void setFreightExt(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1194738049")) {
            iSurgeon.surgeon$dispatch("1194738049", new Object[]{this, str});
        } else {
            this.freightExt = str;
        }
    }

    @NotNull
    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1573464807")) {
            return (String) iSurgeon.surgeon$dispatch("-1573464807", new Object[]{this});
        }
        return "GalaxySKUInfo(skuId=" + this.skuId + ", skuAttr=" + this.skuAttr + ", displayPrice=" + this.displayPrice + ", bulkPrice=" + this.bulkPrice + ", bigSaleSkuPriceAmount=" + this.bigSaleSkuPriceAmount + ", originPrice=" + this.originPrice + ", activityPrice=" + this.activityPrice + ", stock=" + this.stock + ", skuPropertyIds=" + this.skuPropertyIds + ", stockExtraInfo=" + this.stockExtraInfo + ", propValueList=" + this.propValueList + ", freightExt=" + this.freightExt + ", propValueIdSet=" + this.propValueIdSet + ", salable=" + this.salable + ", hideOriPrice=" + this.hideOriPrice + ", skuDailyAmount=" + this.skuDailyAmount + ", skuDailyAmountLocal=" + this.skuDailyAmountLocal + ", salePriceColor=" + this.salePriceColor + ", skuExtraTips=" + this.skuExtraTips + ", limitBuyInfo=" + this.limitBuyInfo + ')';
    }

    public /* synthetic */ GalaxySKUInfo(long j, String str, GalaxyAmount galaxyAmount, GalaxyAmount galaxyAmount2, GalaxyAmount galaxyAmount3, GalaxyAmount galaxyAmount4, GalaxyAmount galaxyAmount5, int i, String str2, String str3, List list, String str4, Set set, boolean z, boolean z2, GalaxySKUPrice.SkuDailyAmount skuDailyAmount, String str5, String str6, String str7, GalaxySKUPrice.LimitBuyInfo limitBuyInfo, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, str, galaxyAmount, galaxyAmount2, galaxyAmount3, galaxyAmount4, galaxyAmount5, i, str2, str3, list, str4, set, (i2 & 8192) != 0 ? true : z, z2, skuDailyAmount, str5, str6, str7, limitBuyInfo);
    }
}
