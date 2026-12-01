package com.aliexpress.android.moduleaisku.data.model;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.common.apibase.pojo.Amount;
import com.aliexpress.component.countrypickerv2.CyPrCtPickerV2ResultParams;
import com.aliexpress.module.product.service.pojo.CouponPriceInfo;
import com.aliexpress.module.product.service.pojo.ProductUltronDetail;
import com.aliexpress.module.product.service.pojo.SKUPrice;
import java.io.Serializable;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\bP\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001Bµ\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0005\u0012\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u0019\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u001c\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010 \u0012\u0006\u0010!\u001a\u00020\u001c\u0012\b\u0010\"\u001a\u0004\u0018\u00010#\u0012\b\u0010$\u001a\u0004\u0018\u00010%\u0012\b\u0010&\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010'\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010(\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010)\u001a\u0004\u0018\u00010*\u0012\b\u0010+\u001a\u0004\u0018\u00010,\u0012\b\u0010-\u001a\u0004\u0018\u00010.¢\u0006\u0002\u0010/J\t\u0010^\u001a\u00020\u0003HÆ\u0003J\u000b\u0010_\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010`\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010a\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010b\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\u0011\u0010c\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015HÆ\u0003J\u000b\u0010d\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000f\u0010e\u001a\b\u0012\u0004\u0012\u00020\u00050\u0019HÆ\u0003J\u000b\u0010f\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010g\u001a\u00020\u001cHÆ\u0003J\u000b\u0010h\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010i\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010j\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010k\u001a\u0004\u0018\u00010 HÆ\u0003J\t\u0010l\u001a\u00020\u001cHÆ\u0003J\u000b\u0010m\u001a\u0004\u0018\u00010#HÆ\u0003J\u000b\u0010n\u001a\u0004\u0018\u00010%HÆ\u0003J\u000b\u0010o\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010p\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010q\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010r\u001a\u0004\u0018\u00010*HÆ\u0003J\u000b\u0010s\u001a\u0004\u0018\u00010,HÆ\u0003J\u000b\u0010t\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010u\u001a\u0004\u0018\u00010.HÆ\u0003J\u000b\u0010v\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010w\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010x\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010y\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010z\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010{\u001a\u00020\u000eHÆ\u0003Jó\u0002\u0010|\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\r\u001a\u00020\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00152\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00192\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\u001b\u001a\u00020\u001c2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010 2\b\b\u0002\u0010!\u001a\u00020\u001c2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010#2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010%2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010)\u001a\u0004\u0018\u00010*2\n\b\u0002\u0010+\u001a\u0004\u0018\u00010,2\n\b\u0002\u0010-\u001a\u0004\u0018\u00010.HÆ\u0001J\u0013\u0010}\u001a\u00020\u001c2\b\u0010~\u001a\u0004\u0018\u00010\u007fHÖ\u0003J\n\u0010\u0080\u0001\u001a\u00020\u000eHÖ\u0001J\n\u0010\u0081\u0001\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b2\u00101R\u0013\u0010-\u001a\u0004\u0018\u00010.¢\u0006\b\n\u0000\u001a\u0004\b3\u00104R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b5\u00101R\u0013\u0010)\u001a\u0004\u0018\u00010*¢\u0006\b\n\u0000\u001a\u0004\b6\u00107R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b8\u00101R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\b9\u0010:R\u0013\u0010\u001d\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b;\u0010<R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b=\u00101R\u0013\u0010\u001e\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b>\u0010<R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b?\u0010<\"\u0004\b@\u0010AR\u0011\u0010!\u001a\u00020\u001c¢\u0006\b\n\u0000\u001a\u0004\bB\u0010CR\u0013\u0010+\u001a\u0004\u0018\u00010,¢\u0006\b\n\u0000\u001a\u0004\bD\u0010ER\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\bF\u00101R\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u0019¢\u0006\b\n\u0000\u001a\u0004\bG\u0010HR\u0019\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015¢\u0006\b\n\u0000\u001a\u0004\bI\u0010JR\u0011\u0010\u001b\u001a\u00020\u001c¢\u0006\b\n\u0000\u001a\u0004\bK\u0010CR\u0013\u0010'\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\bL\u0010<R\u0013\u0010\"\u001a\u0004\u0018\u00010#¢\u0006\b\n\u0000\u001a\u0004\bM\u0010NR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\bO\u0010<R\u0013\u0010$\u001a\u0004\u0018\u00010%¢\u0006\b\n\u0000\u001a\u0004\bP\u0010QR\u0013\u0010&\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\bR\u0010<R\u0013\u0010(\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\bS\u0010<R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bT\u0010UR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\bV\u0010<R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\bW\u0010<R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\bX\u0010YR\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\bZ\u0010<R\u0013\u0010\u001f\u001a\u0004\u0018\u00010 ¢\u0006\b\n\u0000\u001a\u0004\b[\u0010\\R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b]\u00101¨\u0006\u0082\u0001"}, d2 = {"Lcom/aliexpress/android/moduleaisku/data/model/AISkuInfo;", "Ljava/io/Serializable;", "skuId", InitSecurityBridge.BLANK_STRING, "skuAttr", InitSecurityBridge.BLANK_STRING, "displayPrice", "Lcom/aliexpress/common/apibase/pojo/Amount;", "bulkPrice", "approximatePrice", "bigSaleSkuPriceAmount", "originPrice", "activityPrice", "stock", InitSecurityBridge.BLANK_STRING, "skuImage", "skuPropertyIds", "stockExtraInfo", "couponPrice", "Lcom/aliexpress/module/product/service/pojo/CouponPriceInfo;", "propValueList", InitSecurityBridge.BLANK_STRING, "Lcom/aliexpress/android/moduleaisku/data/model/AISkuPropertyValue;", "freightExt", "propValueIdSet", InitSecurityBridge.BLANK_STRING, "warmupSkuPriceAmount", "salable", InitSecurityBridge.BLANK_STRING, "discountTips", "displayPriceLocal", "warmupExtraDiscount", "Lcom/aliexpress/module/product/service/pojo/ProductUltronDetail$WarmupBannerInfo$SeparatorDTO;", "hideOriPrice", "skuActivityPriceVO", "Lcom/aliexpress/module/product/service/pojo/SKUPrice$SkuActivityPriceVO;", "skuDailyAmount", "Lcom/aliexpress/module/product/service/pojo/SKUPrice$SkuDailyAmount;", "skuDailyAmountLocal", "salePriceColor", "skuExtraTips", "brTaxInfo", "Lcom/aliexpress/module/product/service/pojo/SKUPrice$BrTaxInfo;", "limitBuyInfo", "Lcom/aliexpress/module/product/service/pojo/SKUPrice$LimitBuyInfo;", "bannerInfo", "Lcom/aliexpress/module/product/service/pojo/SKUPrice$BannerInfo;", "(JLjava/lang/String;Lcom/aliexpress/common/apibase/pojo/Amount;Lcom/aliexpress/common/apibase/pojo/Amount;Lcom/aliexpress/common/apibase/pojo/Amount;Lcom/aliexpress/common/apibase/pojo/Amount;Lcom/aliexpress/common/apibase/pojo/Amount;Lcom/aliexpress/common/apibase/pojo/Amount;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/aliexpress/module/product/service/pojo/CouponPriceInfo;Ljava/util/List;Ljava/lang/String;Ljava/util/Set;Lcom/aliexpress/common/apibase/pojo/Amount;ZLjava/lang/String;Ljava/lang/String;Lcom/aliexpress/module/product/service/pojo/ProductUltronDetail$WarmupBannerInfo$SeparatorDTO;ZLcom/aliexpress/module/product/service/pojo/SKUPrice$SkuActivityPriceVO;Lcom/aliexpress/module/product/service/pojo/SKUPrice$SkuDailyAmount;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/aliexpress/module/product/service/pojo/SKUPrice$BrTaxInfo;Lcom/aliexpress/module/product/service/pojo/SKUPrice$LimitBuyInfo;Lcom/aliexpress/module/product/service/pojo/SKUPrice$BannerInfo;)V", "getActivityPrice", "()Lcom/aliexpress/common/apibase/pojo/Amount;", "getApproximatePrice", "getBannerInfo", "()Lcom/aliexpress/module/product/service/pojo/SKUPrice$BannerInfo;", "getBigSaleSkuPriceAmount", "getBrTaxInfo", "()Lcom/aliexpress/module/product/service/pojo/SKUPrice$BrTaxInfo;", "getBulkPrice", "getCouponPrice", "()Lcom/aliexpress/module/product/service/pojo/CouponPriceInfo;", "getDiscountTips", "()Ljava/lang/String;", "getDisplayPrice", "getDisplayPriceLocal", "getFreightExt", "setFreightExt", "(Ljava/lang/String;)V", "getHideOriPrice", "()Z", "getLimitBuyInfo", "()Lcom/aliexpress/module/product/service/pojo/SKUPrice$LimitBuyInfo;", "getOriginPrice", "getPropValueIdSet", "()Ljava/util/Set;", "getPropValueList", "()Ljava/util/List;", "getSalable", "getSalePriceColor", "getSkuActivityPriceVO", "()Lcom/aliexpress/module/product/service/pojo/SKUPrice$SkuActivityPriceVO;", "getSkuAttr", "getSkuDailyAmount", "()Lcom/aliexpress/module/product/service/pojo/SKUPrice$SkuDailyAmount;", "getSkuDailyAmountLocal", "getSkuExtraTips", "getSkuId", "()J", "getSkuImage", "getSkuPropertyIds", "getStock", "()I", "getStockExtraInfo", "getWarmupExtraDiscount", "()Lcom/aliexpress/module/product/service/pojo/ProductUltronDetail$WarmupBannerInfo$SeparatorDTO;", "getWarmupSkuPriceAmount", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component3", "component30", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", CyPrCtPickerV2ResultParams.TYPE_OTHER, InitSecurityBridge.BLANK_STRING, "hashCode", "toString", "module-aisku_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class AISkuInfo implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private final Amount activityPrice;

    @Nullable
    private final Amount approximatePrice;

    @Nullable
    private final SKUPrice.BannerInfo bannerInfo;

    @Nullable
    private final Amount bigSaleSkuPriceAmount;

    @Nullable
    private final SKUPrice.BrTaxInfo brTaxInfo;

    @Nullable
    private final Amount bulkPrice;

    @Nullable
    private final CouponPriceInfo couponPrice;

    @Nullable
    private final String discountTips;

    @Nullable
    private final Amount displayPrice;

    @Nullable
    private final String displayPriceLocal;

    @Nullable
    private String freightExt;
    private final boolean hideOriPrice;

    @Nullable
    private final SKUPrice.LimitBuyInfo limitBuyInfo;

    @Nullable
    private final Amount originPrice;

    @NotNull
    private final Set<String> propValueIdSet;

    @Nullable
    private final List<AISkuPropertyValue> propValueList;
    private final boolean salable;

    @Nullable
    private final String salePriceColor;

    @Nullable
    private final SKUPrice.SkuActivityPriceVO skuActivityPriceVO;

    @Nullable
    private final String skuAttr;

    @Nullable
    private final SKUPrice.SkuDailyAmount skuDailyAmount;

    @Nullable
    private final String skuDailyAmountLocal;

    @Nullable
    private final String skuExtraTips;
    private final long skuId;

    @Nullable
    private final String skuImage;

    @Nullable
    private final String skuPropertyIds;
    private final int stock;

    @Nullable
    private final String stockExtraInfo;

    @Nullable
    private final ProductUltronDetail.WarmupBannerInfo.SeparatorDTO warmupExtraDiscount;

    @Nullable
    private final Amount warmupSkuPriceAmount;

    public AISkuInfo(long j, @Nullable String str, @Nullable Amount amount, @Nullable Amount amount2, @Nullable Amount amount3, @Nullable Amount amount4, @Nullable Amount amount5, @Nullable Amount amount6, int i, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable CouponPriceInfo couponPriceInfo, @Nullable List<AISkuPropertyValue> list, @Nullable String str5, @NotNull Set<String> set, @Nullable Amount amount7, boolean z, @Nullable String str6, @Nullable String str7, @Nullable ProductUltronDetail.WarmupBannerInfo.SeparatorDTO separatorDTO, boolean z2, @Nullable SKUPrice.SkuActivityPriceVO skuActivityPriceVO, @Nullable SKUPrice.SkuDailyAmount skuDailyAmount, @Nullable String str8, @Nullable String str9, @Nullable String str10, @Nullable SKUPrice.BrTaxInfo brTaxInfo, @Nullable SKUPrice.LimitBuyInfo limitBuyInfo, @Nullable SKUPrice.BannerInfo bannerInfo) {
        i.f(set, "propValueIdSet");
        this.skuId = j;
        this.skuAttr = str;
        this.displayPrice = amount;
        this.bulkPrice = amount2;
        this.approximatePrice = amount3;
        this.bigSaleSkuPriceAmount = amount4;
        this.originPrice = amount5;
        this.activityPrice = amount6;
        this.stock = i;
        this.skuImage = str2;
        this.skuPropertyIds = str3;
        this.stockExtraInfo = str4;
        this.couponPrice = couponPriceInfo;
        this.propValueList = list;
        this.freightExt = str5;
        this.propValueIdSet = set;
        this.warmupSkuPriceAmount = amount7;
        this.salable = z;
        this.discountTips = str6;
        this.displayPriceLocal = str7;
        this.warmupExtraDiscount = separatorDTO;
        this.hideOriPrice = z2;
        this.skuActivityPriceVO = skuActivityPriceVO;
        this.skuDailyAmount = skuDailyAmount;
        this.skuDailyAmountLocal = str8;
        this.salePriceColor = str9;
        this.skuExtraTips = str10;
        this.brTaxInfo = brTaxInfo;
        this.limitBuyInfo = limitBuyInfo;
        this.bannerInfo = bannerInfo;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AISkuInfo copy$default(AISkuInfo aISkuInfo, long j, String str, Amount amount, Amount amount2, Amount amount3, Amount amount4, Amount amount5, Amount amount6, int i, String str2, String str3, String str4, CouponPriceInfo couponPriceInfo, List list, String str5, Set set, Amount amount7, boolean z, String str6, String str7, ProductUltronDetail.WarmupBannerInfo.SeparatorDTO separatorDTO, boolean z2, SKUPrice.SkuActivityPriceVO skuActivityPriceVO, SKUPrice.SkuDailyAmount skuDailyAmount, String str8, String str9, String str10, SKUPrice.BrTaxInfo brTaxInfo, SKUPrice.LimitBuyInfo limitBuyInfo, SKUPrice.BannerInfo bannerInfo, int i2, Object obj) {
        SKUPrice.BannerInfo bannerInfo2;
        SKUPrice.LimitBuyInfo limitBuyInfo2;
        long j2 = (i2 & 1) != 0 ? aISkuInfo.skuId : j;
        String str11 = (i2 & 2) != 0 ? aISkuInfo.skuAttr : str;
        Amount amount8 = (i2 & 4) != 0 ? aISkuInfo.displayPrice : amount;
        Amount amount9 = (i2 & 8) != 0 ? aISkuInfo.bulkPrice : amount2;
        Amount amount10 = (i2 & 16) != 0 ? aISkuInfo.approximatePrice : amount3;
        Amount amount11 = (i2 & 32) != 0 ? aISkuInfo.bigSaleSkuPriceAmount : amount4;
        Amount amount12 = (i2 & 64) != 0 ? aISkuInfo.originPrice : amount5;
        Amount amount13 = (i2 & 128) != 0 ? aISkuInfo.activityPrice : amount6;
        int i3 = (i2 & 256) != 0 ? aISkuInfo.stock : i;
        String str12 = (i2 & 512) != 0 ? aISkuInfo.skuImage : str2;
        String str13 = (i2 & 1024) != 0 ? aISkuInfo.skuPropertyIds : str3;
        String str14 = (i2 & 2048) != 0 ? aISkuInfo.stockExtraInfo : str4;
        CouponPriceInfo couponPriceInfo2 = (i2 & 4096) != 0 ? aISkuInfo.couponPrice : couponPriceInfo;
        long j3 = j2;
        List list2 = (i2 & 8192) != 0 ? aISkuInfo.propValueList : list;
        String str15 = (i2 & 16384) != 0 ? aISkuInfo.freightExt : str5;
        Set set2 = (i2 & 32768) != 0 ? aISkuInfo.propValueIdSet : set;
        Amount amount14 = (i2 & 65536) != 0 ? aISkuInfo.warmupSkuPriceAmount : amount7;
        boolean z3 = (i2 & 131072) != 0 ? aISkuInfo.salable : z;
        String str16 = (i2 & 262144) != 0 ? aISkuInfo.discountTips : str6;
        String str17 = (i2 & 524288) != 0 ? aISkuInfo.displayPriceLocal : str7;
        ProductUltronDetail.WarmupBannerInfo.SeparatorDTO separatorDTO2 = (i2 & 1048576) != 0 ? aISkuInfo.warmupExtraDiscount : separatorDTO;
        boolean z4 = (i2 & 2097152) != 0 ? aISkuInfo.hideOriPrice : z2;
        SKUPrice.SkuActivityPriceVO skuActivityPriceVO2 = (i2 & 4194304) != 0 ? aISkuInfo.skuActivityPriceVO : skuActivityPriceVO;
        SKUPrice.SkuDailyAmount skuDailyAmount2 = (i2 & 8388608) != 0 ? aISkuInfo.skuDailyAmount : skuDailyAmount;
        String str18 = (i2 & 16777216) != 0 ? aISkuInfo.skuDailyAmountLocal : str8;
        String str19 = (i2 & 33554432) != 0 ? aISkuInfo.salePriceColor : str9;
        String str20 = (i2 & 67108864) != 0 ? aISkuInfo.skuExtraTips : str10;
        SKUPrice.BrTaxInfo brTaxInfo2 = (i2 & 134217728) != 0 ? aISkuInfo.brTaxInfo : brTaxInfo;
        SKUPrice.LimitBuyInfo limitBuyInfo3 = (i2 & 268435456) != 0 ? aISkuInfo.limitBuyInfo : limitBuyInfo;
        if ((i2 & 536870912) != 0) {
            limitBuyInfo2 = limitBuyInfo3;
            bannerInfo2 = aISkuInfo.bannerInfo;
        } else {
            bannerInfo2 = bannerInfo;
            limitBuyInfo2 = limitBuyInfo3;
        }
        return aISkuInfo.copy(j3, str11, amount8, amount9, amount10, amount11, amount12, amount13, i3, str12, str13, str14, couponPriceInfo2, list2, str15, set2, amount14, z3, str16, str17, separatorDTO2, z4, skuActivityPriceVO2, skuDailyAmount2, str18, str19, str20, brTaxInfo2, limitBuyInfo2, bannerInfo2);
    }

    public final long component1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-504621769") ? ((Long) iSurgeon.surgeon$dispatch("-504621769", new Object[]{this})).longValue() : this.skuId;
    }

    @Nullable
    public final String component10() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "888601673") ? (String) iSurgeon.surgeon$dispatch("888601673", new Object[]{this}) : this.skuImage;
    }

    @Nullable
    public final String component11() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1099952586") ? (String) iSurgeon.surgeon$dispatch("1099952586", new Object[]{this}) : this.skuPropertyIds;
    }

    @Nullable
    public final String component12() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1311303499") ? (String) iSurgeon.surgeon$dispatch("1311303499", new Object[]{this}) : this.stockExtraInfo;
    }

    @Nullable
    public final CouponPriceInfo component13() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1970649853") ? (CouponPriceInfo) iSurgeon.surgeon$dispatch("1970649853", new Object[]{this}) : this.couponPrice;
    }

    @Nullable
    public final List<AISkuPropertyValue> component14() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1319909172") ? (List) iSurgeon.surgeon$dispatch("1319909172", new Object[]{this}) : this.propValueList;
    }

    @Nullable
    public final String component15() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1945356238") ? (String) iSurgeon.surgeon$dispatch("1945356238", new Object[]{this}) : this.freightExt;
    }

    @NotNull
    public final Set<String> component16() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-150247008") ? (Set) iSurgeon.surgeon$dispatch("-150247008", new Object[]{this}) : this.propValueIdSet;
    }

    @Nullable
    public final Amount component17() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2028338327") ? (Amount) iSurgeon.surgeon$dispatch("2028338327", new Object[]{this}) : this.warmupSkuPriceAmount;
    }

    public final boolean component18() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1537069107") ? ((Boolean) iSurgeon.surgeon$dispatch("1537069107", new Object[]{this})).booleanValue() : this.salable;
    }

    @Nullable
    public final String component19() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1504207406") ? (String) iSurgeon.surgeon$dispatch("-1504207406", new Object[]{this}) : this.discountTips;
    }

    @Nullable
    public final String component2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1931584318") ? (String) iSurgeon.surgeon$dispatch("1931584318", new Object[]{this}) : this.skuAttr;
    }

    @Nullable
    public final String component20() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1149454616") ? (String) iSurgeon.surgeon$dispatch("-1149454616", new Object[]{this}) : this.displayPriceLocal;
    }

    @Nullable
    public final ProductUltronDetail.WarmupBannerInfo.SeparatorDTO component21() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2145811369") ? (ProductUltronDetail.WarmupBannerInfo.SeparatorDTO) iSurgeon.surgeon$dispatch("-2145811369", new Object[]{this}) : this.warmupExtraDiscount;
    }

    public final boolean component22() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1537813882") ? ((Boolean) iSurgeon.surgeon$dispatch("1537813882", new Object[]{this})).booleanValue() : this.hideOriPrice;
    }

    @Nullable
    public final SKUPrice.SkuActivityPriceVO component23() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "284409119") ? (SKUPrice.SkuActivityPriceVO) iSurgeon.surgeon$dispatch("284409119", new Object[]{this}) : this.skuActivityPriceVO;
    }

    @Nullable
    public final SKUPrice.SkuDailyAmount component24() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1746061438") ? (SKUPrice.SkuDailyAmount) iSurgeon.surgeon$dispatch("-1746061438", new Object[]{this}) : this.skuDailyAmount;
    }

    @Nullable
    public final String component25() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-92700051") ? (String) iSurgeon.surgeon$dispatch("-92700051", new Object[]{this}) : this.skuDailyAmountLocal;
    }

    @Nullable
    public final String component26() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "118650862") ? (String) iSurgeon.surgeon$dispatch("118650862", new Object[]{this}) : this.salePriceColor;
    }

    @Nullable
    public final String component27() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "330001775") ? (String) iSurgeon.surgeon$dispatch("330001775", new Object[]{this}) : this.skuExtraTips;
    }

    @Nullable
    public final SKUPrice.BrTaxInfo component28() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1933006541") ? (SKUPrice.BrTaxInfo) iSurgeon.surgeon$dispatch("-1933006541", new Object[]{this}) : this.brTaxInfo;
    }

    @Nullable
    public final SKUPrice.LimitBuyInfo component29() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1116545342") ? (SKUPrice.LimitBuyInfo) iSurgeon.surgeon$dispatch("-1116545342", new Object[]{this}) : this.limitBuyInfo;
    }

    @Nullable
    public final Amount component3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-166637176") ? (Amount) iSurgeon.surgeon$dispatch("-166637176", new Object[]{this}) : this.displayPrice;
    }

    @Nullable
    public final SKUPrice.BannerInfo component30() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1040913303") ? (SKUPrice.BannerInfo) iSurgeon.surgeon$dispatch("1040913303", new Object[]{this}) : this.bannerInfo;
    }

    @Nullable
    public final Amount component4() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1349984473") ? (Amount) iSurgeon.surgeon$dispatch("-1349984473", new Object[]{this}) : this.bulkPrice;
    }

    @Nullable
    public final Amount component5() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1761635526") ? (Amount) iSurgeon.surgeon$dispatch("1761635526", new Object[]{this}) : this.approximatePrice;
    }

    @Nullable
    public final Amount component6() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "578288229") ? (Amount) iSurgeon.surgeon$dispatch("578288229", new Object[]{this}) : this.bigSaleSkuPriceAmount;
    }

    @Nullable
    public final Amount component7() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-605059068") ? (Amount) iSurgeon.surgeon$dispatch("-605059068", new Object[]{this}) : this.originPrice;
    }

    @Nullable
    public final Amount component8() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1788406365") ? (Amount) iSurgeon.surgeon$dispatch("-1788406365", new Object[]{this}) : this.activityPrice;
    }

    public final int component9() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-504383442") ? ((Integer) iSurgeon.surgeon$dispatch("-504383442", new Object[]{this})).intValue() : this.stock;
    }

    @NotNull
    public final AISkuInfo copy(long skuId, @Nullable String skuAttr, @Nullable Amount displayPrice, @Nullable Amount bulkPrice, @Nullable Amount approximatePrice, @Nullable Amount bigSaleSkuPriceAmount, @Nullable Amount originPrice, @Nullable Amount activityPrice, int stock, @Nullable String skuImage, @Nullable String skuPropertyIds, @Nullable String stockExtraInfo, @Nullable CouponPriceInfo couponPrice, @Nullable List<AISkuPropertyValue> propValueList, @Nullable String freightExt, @NotNull Set<String> propValueIdSet, @Nullable Amount warmupSkuPriceAmount, boolean salable, @Nullable String discountTips, @Nullable String displayPriceLocal, @Nullable ProductUltronDetail.WarmupBannerInfo.SeparatorDTO warmupExtraDiscount, boolean hideOriPrice, @Nullable SKUPrice.SkuActivityPriceVO skuActivityPriceVO, @Nullable SKUPrice.SkuDailyAmount skuDailyAmount, @Nullable String skuDailyAmountLocal, @Nullable String salePriceColor, @Nullable String skuExtraTips, @Nullable SKUPrice.BrTaxInfo brTaxInfo, @Nullable SKUPrice.LimitBuyInfo limitBuyInfo, @Nullable SKUPrice.BannerInfo bannerInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1578902105")) {
            return (AISkuInfo) iSurgeon.surgeon$dispatch("1578902105", new Object[]{this, Long.valueOf(skuId), skuAttr, displayPrice, bulkPrice, approximatePrice, bigSaleSkuPriceAmount, originPrice, activityPrice, Integer.valueOf(stock), skuImage, skuPropertyIds, stockExtraInfo, couponPrice, propValueList, freightExt, propValueIdSet, warmupSkuPriceAmount, Boolean.valueOf(salable), discountTips, displayPriceLocal, warmupExtraDiscount, Boolean.valueOf(hideOriPrice), skuActivityPriceVO, skuDailyAmount, skuDailyAmountLocal, salePriceColor, skuExtraTips, brTaxInfo, limitBuyInfo, bannerInfo});
        }
        i.f(propValueIdSet, "propValueIdSet");
        return new AISkuInfo(skuId, skuAttr, displayPrice, bulkPrice, approximatePrice, bigSaleSkuPriceAmount, originPrice, activityPrice, stock, skuImage, skuPropertyIds, stockExtraInfo, couponPrice, propValueList, freightExt, propValueIdSet, warmupSkuPriceAmount, salable, discountTips, displayPriceLocal, warmupExtraDiscount, hideOriPrice, skuActivityPriceVO, skuDailyAmount, skuDailyAmountLocal, salePriceColor, skuExtraTips, brTaxInfo, limitBuyInfo, bannerInfo);
    }

    public boolean equals(@Nullable Object other) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1351208792")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1351208792", new Object[]{this, other})).booleanValue();
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof AISkuInfo)) {
            return false;
        }
        AISkuInfo aISkuInfo = (AISkuInfo) other;
        return this.skuId == aISkuInfo.skuId && i.a(this.skuAttr, aISkuInfo.skuAttr) && i.a(this.displayPrice, aISkuInfo.displayPrice) && i.a(this.bulkPrice, aISkuInfo.bulkPrice) && i.a(this.approximatePrice, aISkuInfo.approximatePrice) && i.a(this.bigSaleSkuPriceAmount, aISkuInfo.bigSaleSkuPriceAmount) && i.a(this.originPrice, aISkuInfo.originPrice) && i.a(this.activityPrice, aISkuInfo.activityPrice) && this.stock == aISkuInfo.stock && i.a(this.skuImage, aISkuInfo.skuImage) && i.a(this.skuPropertyIds, aISkuInfo.skuPropertyIds) && i.a(this.stockExtraInfo, aISkuInfo.stockExtraInfo) && i.a(this.couponPrice, aISkuInfo.couponPrice) && i.a(this.propValueList, aISkuInfo.propValueList) && i.a(this.freightExt, aISkuInfo.freightExt) && i.a(this.propValueIdSet, aISkuInfo.propValueIdSet) && i.a(this.warmupSkuPriceAmount, aISkuInfo.warmupSkuPriceAmount) && this.salable == aISkuInfo.salable && i.a(this.discountTips, aISkuInfo.discountTips) && i.a(this.displayPriceLocal, aISkuInfo.displayPriceLocal) && i.a(this.warmupExtraDiscount, aISkuInfo.warmupExtraDiscount) && this.hideOriPrice == aISkuInfo.hideOriPrice && i.a(this.skuActivityPriceVO, aISkuInfo.skuActivityPriceVO) && i.a(this.skuDailyAmount, aISkuInfo.skuDailyAmount) && i.a(this.skuDailyAmountLocal, aISkuInfo.skuDailyAmountLocal) && i.a(this.salePriceColor, aISkuInfo.salePriceColor) && i.a(this.skuExtraTips, aISkuInfo.skuExtraTips) && i.a(this.brTaxInfo, aISkuInfo.brTaxInfo) && i.a(this.limitBuyInfo, aISkuInfo.limitBuyInfo) && i.a(this.bannerInfo, aISkuInfo.bannerInfo);
    }

    @Nullable
    public final Amount getActivityPrice() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "818242010") ? (Amount) iSurgeon.surgeon$dispatch("818242010", new Object[]{this}) : this.activityPrice;
    }

    @Nullable
    public final Amount getApproximatePrice() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1063817873") ? (Amount) iSurgeon.surgeon$dispatch("-1063817873", new Object[]{this}) : this.approximatePrice;
    }

    @Nullable
    public final SKUPrice.BannerInfo getBannerInfo() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-145275027") ? (SKUPrice.BannerInfo) iSurgeon.surgeon$dispatch("-145275027", new Object[]{this}) : this.bannerInfo;
    }

    @Nullable
    public final Amount getBigSaleSkuPriceAmount() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1378650615") ? (Amount) iSurgeon.surgeon$dispatch("-1378650615", new Object[]{this}) : this.bigSaleSkuPriceAmount;
    }

    @Nullable
    public final SKUPrice.BrTaxInfo getBrTaxInfo() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1419955225") ? (SKUPrice.BrTaxInfo) iSurgeon.surgeon$dispatch("-1419955225", new Object[]{this}) : this.brTaxInfo;
    }

    @Nullable
    public final Amount getBulkPrice() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1762400995") ? (Amount) iSurgeon.surgeon$dispatch("-1762400995", new Object[]{this}) : this.bulkPrice;
    }

    @Nullable
    public final CouponPriceInfo getCouponPrice() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "485504679") ? (CouponPriceInfo) iSurgeon.surgeon$dispatch("485504679", new Object[]{this}) : this.couponPrice;
    }

    @Nullable
    public final String getDiscountTips() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-4263300") ? (String) iSurgeon.surgeon$dispatch("-4263300", new Object[]{this}) : this.discountTips;
    }

    @Nullable
    public final Amount getDisplayPrice() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2043672675") ? (Amount) iSurgeon.surgeon$dispatch("-2043672675", new Object[]{this}) : this.displayPrice;
    }

    @Nullable
    public final String getDisplayPriceLocal() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1918897737") ? (String) iSurgeon.surgeon$dispatch("-1918897737", new Object[]{this}) : this.displayPriceLocal;
    }

    @Nullable
    public final String getFreightExt() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "524981185") ? (String) iSurgeon.surgeon$dispatch("524981185", new Object[]{this}) : this.freightExt;
    }

    public final boolean getHideOriPrice() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "525168092") ? ((Boolean) iSurgeon.surgeon$dispatch("525168092", new Object[]{this})).booleanValue() : this.hideOriPrice;
    }

    @Nullable
    public final SKUPrice.LimitBuyInfo getLimitBuyInfo() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2113583821") ? (SKUPrice.LimitBuyInfo) iSurgeon.surgeon$dispatch("2113583821", new Object[]{this}) : this.limitBuyInfo;
    }

    @Nullable
    public final Amount getOriginPrice() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-379441103") ? (Amount) iSurgeon.surgeon$dispatch("-379441103", new Object[]{this}) : this.originPrice;
    }

    @NotNull
    public final Set<String> getPropValueIdSet() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1928320109") ? (Set) iSurgeon.surgeon$dispatch("-1928320109", new Object[]{this}) : this.propValueIdSet;
    }

    @Nullable
    public final List<AISkuPropertyValue> getPropValueList() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1745965402") ? (List) iSurgeon.surgeon$dispatch("-1745965402", new Object[]{this}) : this.propValueList;
    }

    public final boolean getSalable() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-519425191") ? ((Boolean) iSurgeon.surgeon$dispatch("-519425191", new Object[]{this})).booleanValue() : this.salable;
    }

    @Nullable
    public final String getSalePriceColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "865589156") ? (String) iSurgeon.surgeon$dispatch("865589156", new Object[]{this}) : this.salePriceColor;
    }

    @Nullable
    public final SKUPrice.SkuActivityPriceVO getSkuActivityPriceVO() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2137187347") ? (SKUPrice.SkuActivityPriceVO) iSurgeon.surgeon$dispatch("-2137187347", new Object[]{this}) : this.skuActivityPriceVO;
    }

    @Nullable
    public final String getSkuAttr() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-111582879") ? (String) iSurgeon.surgeon$dispatch("-111582879", new Object[]{this}) : this.skuAttr;
    }

    @Nullable
    public final SKUPrice.SkuDailyAmount getSkuDailyAmount() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "808427821") ? (SKUPrice.SkuDailyAmount) iSurgeon.surgeon$dispatch("808427821", new Object[]{this}) : this.skuDailyAmount;
    }

    @Nullable
    public final String getSkuDailyAmountLocal() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "917180298") ? (String) iSurgeon.surgeon$dispatch("917180298", new Object[]{this}) : this.skuDailyAmountLocal;
    }

    @Nullable
    public final String getSkuExtraTips() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1002923986") ? (String) iSurgeon.surgeon$dispatch("-1002923986", new Object[]{this}) : this.skuExtraTips;
    }

    public final long getSkuId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-615142295") ? ((Long) iSurgeon.surgeon$dispatch("-615142295", new Object[]{this})).longValue() : this.skuId;
    }

    @Nullable
    public final String getSkuImage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1947096031") ? (String) iSurgeon.surgeon$dispatch("-1947096031", new Object[]{this}) : this.skuImage;
    }

    @Nullable
    public final String getSkuPropertyIds() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "828439337") ? (String) iSurgeon.surgeon$dispatch("828439337", new Object[]{this}) : this.skuPropertyIds;
    }

    public final int getStock() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1365098582") ? ((Integer) iSurgeon.surgeon$dispatch("-1365098582", new Object[]{this})).intValue() : this.stock;
    }

    @Nullable
    public final String getStockExtraInfo() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1803402933") ? (String) iSurgeon.surgeon$dispatch("-1803402933", new Object[]{this}) : this.stockExtraInfo;
    }

    @Nullable
    public final ProductUltronDetail.WarmupBannerInfo.SeparatorDTO getWarmupExtraDiscount() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1823582702") ? (ProductUltronDetail.WarmupBannerInfo.SeparatorDTO) iSurgeon.surgeon$dispatch("-1823582702", new Object[]{this}) : this.warmupExtraDiscount;
    }

    @Nullable
    public final Amount getWarmupSkuPriceAmount() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2142607040") ? (Amount) iSurgeon.surgeon$dispatch("2142607040", new Object[]{this}) : this.warmupSkuPriceAmount;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v31 */
    /* JADX WARN: Type inference failed for: r3v35, types: [int] */
    /* JADX WARN: Type inference failed for: r3v49 */
    /* JADX WARN: Type inference failed for: r3v51 */
    public int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1133474575")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1133474575", new Object[]{this})).intValue();
        }
        long j = this.skuId;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        String str = this.skuAttr;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        Amount amount = this.displayPrice;
        int iHashCode2 = (iHashCode + (amount == null ? 0 : amount.hashCode())) * 31;
        Amount amount2 = this.bulkPrice;
        int iHashCode3 = (iHashCode2 + (amount2 == null ? 0 : amount2.hashCode())) * 31;
        Amount amount3 = this.approximatePrice;
        int iHashCode4 = (iHashCode3 + (amount3 == null ? 0 : amount3.hashCode())) * 31;
        Amount amount4 = this.bigSaleSkuPriceAmount;
        int iHashCode5 = (iHashCode4 + (amount4 == null ? 0 : amount4.hashCode())) * 31;
        Amount amount5 = this.originPrice;
        int iHashCode6 = (iHashCode5 + (amount5 == null ? 0 : amount5.hashCode())) * 31;
        Amount amount6 = this.activityPrice;
        int iHashCode7 = (((iHashCode6 + (amount6 == null ? 0 : amount6.hashCode())) * 31) + this.stock) * 31;
        String str2 = this.skuImage;
        int iHashCode8 = (iHashCode7 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.skuPropertyIds;
        int iHashCode9 = (iHashCode8 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.stockExtraInfo;
        int iHashCode10 = (iHashCode9 + (str4 == null ? 0 : str4.hashCode())) * 31;
        CouponPriceInfo couponPriceInfo = this.couponPrice;
        int iHashCode11 = (iHashCode10 + (couponPriceInfo == null ? 0 : couponPriceInfo.hashCode())) * 31;
        List<AISkuPropertyValue> list = this.propValueList;
        int iHashCode12 = (iHashCode11 + (list == null ? 0 : list.hashCode())) * 31;
        String str5 = this.freightExt;
        int iHashCode13 = (this.propValueIdSet.hashCode() + ((iHashCode12 + (str5 == null ? 0 : str5.hashCode())) * 31)) * 31;
        Amount amount7 = this.warmupSkuPriceAmount;
        int iHashCode14 = (iHashCode13 + (amount7 == null ? 0 : amount7.hashCode())) * 31;
        boolean z = this.salable;
        ?? r3 = z;
        if (z) {
            r3 = 1;
        }
        int i2 = (iHashCode14 + r3) * 31;
        String str6 = this.discountTips;
        int iHashCode15 = (i2 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.displayPriceLocal;
        int iHashCode16 = (iHashCode15 + (str7 == null ? 0 : str7.hashCode())) * 31;
        ProductUltronDetail.WarmupBannerInfo.SeparatorDTO separatorDTO = this.warmupExtraDiscount;
        int iHashCode17 = (iHashCode16 + (separatorDTO == null ? 0 : separatorDTO.hashCode())) * 31;
        boolean z2 = this.hideOriPrice;
        int i3 = (iHashCode17 + (z2 ? 1 : z2)) * 31;
        SKUPrice.SkuActivityPriceVO skuActivityPriceVO = this.skuActivityPriceVO;
        int iHashCode18 = (i3 + (skuActivityPriceVO == null ? 0 : skuActivityPriceVO.hashCode())) * 31;
        SKUPrice.SkuDailyAmount skuDailyAmount = this.skuDailyAmount;
        int iHashCode19 = (iHashCode18 + (skuDailyAmount == null ? 0 : skuDailyAmount.hashCode())) * 31;
        String str8 = this.skuDailyAmountLocal;
        int iHashCode20 = (iHashCode19 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.salePriceColor;
        int iHashCode21 = (iHashCode20 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.skuExtraTips;
        int iHashCode22 = (iHashCode21 + (str10 == null ? 0 : str10.hashCode())) * 31;
        SKUPrice.BrTaxInfo brTaxInfo = this.brTaxInfo;
        int iHashCode23 = (iHashCode22 + (brTaxInfo == null ? 0 : brTaxInfo.hashCode())) * 31;
        SKUPrice.LimitBuyInfo limitBuyInfo = this.limitBuyInfo;
        int iHashCode24 = (iHashCode23 + (limitBuyInfo == null ? 0 : limitBuyInfo.hashCode())) * 31;
        SKUPrice.BannerInfo bannerInfo = this.bannerInfo;
        return iHashCode24 + (bannerInfo != null ? bannerInfo.hashCode() : 0);
    }

    public final void setFreightExt(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1279631421")) {
            iSurgeon.surgeon$dispatch("1279631421", new Object[]{this, str});
        } else {
            this.freightExt = str;
        }
    }

    @NotNull
    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "49475797")) {
            return (String) iSurgeon.surgeon$dispatch("49475797", new Object[]{this});
        }
        return "AISkuInfo(skuId=" + this.skuId + ", skuAttr=" + this.skuAttr + ", displayPrice=" + this.displayPrice + ", bulkPrice=" + this.bulkPrice + ", approximatePrice=" + this.approximatePrice + ", bigSaleSkuPriceAmount=" + this.bigSaleSkuPriceAmount + ", originPrice=" + this.originPrice + ", activityPrice=" + this.activityPrice + ", stock=" + this.stock + ", skuImage=" + this.skuImage + ", skuPropertyIds=" + this.skuPropertyIds + ", stockExtraInfo=" + this.stockExtraInfo + ", couponPrice=" + this.couponPrice + ", propValueList=" + this.propValueList + ", freightExt=" + this.freightExt + ", propValueIdSet=" + this.propValueIdSet + ", warmupSkuPriceAmount=" + this.warmupSkuPriceAmount + ", salable=" + this.salable + ", discountTips=" + this.discountTips + ", displayPriceLocal=" + this.displayPriceLocal + ", warmupExtraDiscount=" + this.warmupExtraDiscount + ", hideOriPrice=" + this.hideOriPrice + ", skuActivityPriceVO=" + this.skuActivityPriceVO + ", skuDailyAmount=" + this.skuDailyAmount + ", skuDailyAmountLocal=" + this.skuDailyAmountLocal + ", salePriceColor=" + this.salePriceColor + ", skuExtraTips=" + this.skuExtraTips + ", brTaxInfo=" + this.brTaxInfo + ", limitBuyInfo=" + this.limitBuyInfo + ", bannerInfo=" + this.bannerInfo + ')';
    }

    public /* synthetic */ AISkuInfo(long j, String str, Amount amount, Amount amount2, Amount amount3, Amount amount4, Amount amount5, Amount amount6, int i, String str2, String str3, String str4, CouponPriceInfo couponPriceInfo, List list, String str5, Set set, Amount amount7, boolean z, String str6, String str7, ProductUltronDetail.WarmupBannerInfo.SeparatorDTO separatorDTO, boolean z2, SKUPrice.SkuActivityPriceVO skuActivityPriceVO, SKUPrice.SkuDailyAmount skuDailyAmount, String str8, String str9, String str10, SKUPrice.BrTaxInfo brTaxInfo, SKUPrice.LimitBuyInfo limitBuyInfo, SKUPrice.BannerInfo bannerInfo, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, str, amount, amount2, amount3, amount4, amount5, amount6, i, str2, str3, str4, couponPriceInfo, list, str5, set, amount7, (i2 & 131072) != 0 ? true : z, str6, str7, separatorDTO, z2, skuActivityPriceVO, skuDailyAmount, str8, str9, str10, brTaxInfo, limitBuyInfo, bannerInfo);
    }
}
