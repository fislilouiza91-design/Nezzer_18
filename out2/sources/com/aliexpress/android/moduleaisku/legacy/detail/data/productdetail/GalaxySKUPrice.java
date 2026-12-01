package com.aliexpress.android.moduleaisku.legacy.detail.data.productdetail;

import com.alibaba.fastjson.JSONObject;
import com.aliexpress.android.moduleaisku.legacy.detail.data.kerneldata.GalaxyAmount;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.pojo.AEDetailRichTextBannerItem;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0000\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0005./012B\u0005¢\u0006\u0002\u0010\u0002R\u0012\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0011\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0012\u001a\u00020\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0014\u001a\u0004\u0018\u00010\u00158\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0016\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0017\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0018\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0019\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001a\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001b\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u001c\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001d\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u001e\u001a\u00020\u001f8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010 \u001a\u00020\u001f8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010!\u001a\u0004\u0018\u00010\"8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010#\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010$\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010%\u001a\u00020\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010&\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010'\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010(\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010)\u001a\u00020\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010*\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010+\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010,\u001a\u0004\u0018\u00010-8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u00063"}, d2 = {"Lcom/aliexpress/android/moduleaisku/legacy/detail/data/productdetail/GalaxySKUPrice;", "Ljava/io/Serializable;", "()V", "activityItem", InitSecurityBridge.BLANK_STRING, "activityWarmupSkuPriceAmount", "Lcom/aliexpress/android/moduleaisku/legacy/detail/data/kerneldata/GalaxyAmount;", "bannerInfo", "Lcom/aliexpress/android/moduleaisku/legacy/detail/data/productdetail/GalaxySKUPrice$BannerInfo;", "bigSaleSkuPriceAmount", "brTaxInfo", "Lcom/aliexpress/android/moduleaisku/legacy/detail/data/productdetail/GalaxySKUPrice$BrTaxInfo;", "extInfo", "Lcom/alibaba/fastjson/JSONObject;", "extraTipRichText", InitSecurityBridge.BLANK_STRING, "freightExt", "hideOriPrice", "itemId", InitSecurityBridge.BLANK_STRING, "limitBuyInfo", "Lcom/aliexpress/android/moduleaisku/legacy/detail/data/productdetail/GalaxySKUPrice$LimitBuyInfo;", "previewSkuAmount", "previewSkuBulkAmount", "salable", "salePriceColor", "skuAmount", "skuAttr", "skuBulk", "skuBulkAmount", "skuBulkDiscount", InitSecurityBridge.BLANK_STRING, "skuBulkOrder", "skuDailyAmount", "Lcom/aliexpress/android/moduleaisku/legacy/detail/data/productdetail/GalaxySKUPrice$SkuDailyAmount;", "skuDailyAmountLocal", "skuExtraTips", "skuId", "skuImageUrl", "skuPerPiecePrice", "skuPropertyIds", "skuStock", "soldPriceColor", "stockExtraInfo", "warmupExtraDiscount", InitSecurityBridge.BLANK_STRING, "BannerInfo", "BrTaxInfo", "ExplanationInfo", "LimitBuyInfo", "SkuDailyAmount", "module-aisku_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class GalaxySKUPrice implements Serializable {

    @JvmField
    public boolean activityItem;

    @JvmField
    @Nullable
    public GalaxyAmount activityWarmupSkuPriceAmount;

    @JvmField
    @Nullable
    public BannerInfo bannerInfo;

    @JvmField
    @Nullable
    public GalaxyAmount bigSaleSkuPriceAmount;

    @JvmField
    @Nullable
    public BrTaxInfo brTaxInfo;

    @JvmField
    @Nullable
    public JSONObject extInfo;

    @JvmField
    @Nullable
    public String extraTipRichText;

    @JvmField
    @Nullable
    public String freightExt;

    @JvmField
    public boolean hideOriPrice;

    @JvmField
    public long itemId;

    @JvmField
    @Nullable
    public LimitBuyInfo limitBuyInfo;

    @JvmField
    @Nullable
    public GalaxyAmount previewSkuAmount;

    @JvmField
    @Nullable
    public GalaxyAmount previewSkuBulkAmount;

    @JvmField
    public boolean salable = true;

    @JvmField
    @Nullable
    public String salePriceColor;

    @JvmField
    @Nullable
    public GalaxyAmount skuAmount;

    @JvmField
    @Nullable
    public String skuAttr;

    @JvmField
    public boolean skuBulk;

    @JvmField
    @Nullable
    public GalaxyAmount skuBulkAmount;

    @JvmField
    public int skuBulkDiscount;

    @JvmField
    public int skuBulkOrder;

    @JvmField
    @Nullable
    public SkuDailyAmount skuDailyAmount;

    @JvmField
    @Nullable
    public String skuDailyAmountLocal;

    @JvmField
    @Nullable
    public String skuExtraTips;

    @JvmField
    public long skuId;

    @JvmField
    @Nullable
    public String skuImageUrl;

    @JvmField
    @Nullable
    public String skuPerPiecePrice;

    @JvmField
    @Nullable
    public String skuPropertyIds;

    @JvmField
    public long skuStock;

    @JvmField
    @Nullable
    public String soldPriceColor;

    @JvmField
    @Nullable
    public String stockExtraInfo;

    @JvmField
    @Nullable
    public Object warmupExtraDiscount;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0005\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/aliexpress/android/moduleaisku/legacy/detail/data/productdetail/GalaxySKUPrice$BannerInfo;", "Ljava/io/Serializable;", "()V", "bannerType", InitSecurityBridge.BLANK_STRING, "priceMerge", InitSecurityBridge.BLANK_STRING, "promotionBanner", InitSecurityBridge.BLANK_STRING, "module-aisku_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class BannerInfo implements Serializable {

        @JvmField
        @Nullable
        public String bannerType;

        @JvmField
        public boolean priceMerge;

        @JvmField
        @Nullable
        public Object promotionBanner;
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/aliexpress/android/moduleaisku/legacy/detail/data/productdetail/GalaxySKUPrice$BrTaxInfo;", "Ljava/io/Serializable;", "()V", "content", InitSecurityBridge.BLANK_STRING, "explanationInfo", "Lcom/aliexpress/android/moduleaisku/legacy/detail/data/productdetail/GalaxySKUPrice$ExplanationInfo;", "module-aisku_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class BrTaxInfo implements Serializable {

        @JvmField
        @Nullable
        public String content;

        @JvmField
        @Nullable
        public ExplanationInfo explanationInfo;
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/aliexpress/android/moduleaisku/legacy/detail/data/productdetail/GalaxySKUPrice$ExplanationInfo;", "Ljava/io/Serializable;", "()V", "actionTarget", InitSecurityBridge.BLANK_STRING, AEDetailRichTextBannerItem.TYPE_ICON, "title", "module-aisku_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class ExplanationInfo implements Serializable {

        @JvmField
        @Nullable
        public String actionTarget;

        @JvmField
        @Nullable
        public String icon;

        @JvmField
        @Nullable
        public String title;
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0004\n\u0002\u0010\u0005R\u0014\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/aliexpress/android/moduleaisku/legacy/detail/data/productdetail/GalaxySKUPrice$LimitBuyInfo;", "Ljava/io/Serializable;", "()V", "limitBuyCount", InitSecurityBridge.BLANK_STRING, "Ljava/lang/Integer;", "limitBuyTips", InitSecurityBridge.BLANK_STRING, "skuId", "module-aisku_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class LimitBuyInfo implements Serializable {

        @JvmField
        @Nullable
        public Integer limitBuyCount;

        @JvmField
        @Nullable
        public String limitBuyTips;

        @JvmField
        @Nullable
        public String skuId;
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0006\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/aliexpress/android/moduleaisku/legacy/detail/data/productdetail/GalaxySKUPrice$SkuDailyAmount;", "Ljava/io/Serializable;", "()V", "currency", InitSecurityBridge.BLANK_STRING, "formatedAmount", "value", InitSecurityBridge.BLANK_STRING, "module-aisku_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class SkuDailyAmount implements Serializable {

        @JvmField
        @Nullable
        public String currency;

        @JvmField
        @Nullable
        public String formatedAmount;

        @JvmField
        public int value;
    }
}
