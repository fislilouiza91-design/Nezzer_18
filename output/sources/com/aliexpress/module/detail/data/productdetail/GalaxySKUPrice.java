package com.aliexpress.module.detail.data.productdetail;

import com.alibaba.fastjson.JSONObject;
import com.aliexpress.module.detail.data.kerneldata.GalaxyAmount;
import com.aliexpress.module.detail.data.promotion.GalaxyPromotionBannerInfo;
import java.io.Serializable;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class GalaxySKUPrice implements Serializable {
    public boolean activityItem;

    @Nullable
    public GalaxyAmount activityWarmupSkuPriceAmount;

    @Nullable
    public BannerInfo bannerInfo;
    public GalaxyAmount bigSaleSkuPriceAmount;
    public BrTaxInfo brTaxInfo;

    @Nullable
    public JSONObject extInfo;

    @Nullable
    public String extraTipRichText;
    public String freightExt;
    public boolean hideOriPrice;
    public long itemId;
    public LimitBuyInfo limitBuyInfo;
    public GalaxyAmount previewSkuAmount;
    public GalaxyAmount previewSkuBulkAmount;
    public boolean salable = true;

    @Nullable
    public String salePriceColor;
    public GalaxyAmount skuAmount;
    public String skuAttr;
    public boolean skuBulk;
    public GalaxyAmount skuBulkAmount;
    public int skuBulkDiscount;
    public int skuBulkOrder;

    @Nullable
    public SkuDailyAmount skuDailyAmount;

    @Nullable
    public String skuDailyAmountLocal;
    public String skuExtraTips;
    public long skuId;
    public String skuImageUrl;
    public String skuPerPiecePrice;
    public String skuPropertyIds;
    public long skuStock;
    public String soldPriceColor;
    public String stockExtraInfo;

    @Nullable
    public GalaxyProductUltronDetail.WarmupBannerInfo.SeparatorDTO warmupExtraDiscount;

    public static class BannerInfo implements Serializable {

        @Nullable
        public String bannerType;
        public boolean priceMerge;

        @Nullable
        public GalaxyPromotionBannerInfo promotionBanner;
    }

    public static class BrTaxInfo implements Serializable {

        @Nullable
        public String content;

        @Nullable
        public ExplanationInfo explanationInfo;
    }

    public static class ExplanationInfo implements Serializable {

        @Nullable
        public String actionTarget;

        @Nullable
        public String icon;

        @Nullable
        public String title;
    }

    public static class LimitBuyInfo implements Serializable {

        @Nullable
        public Integer limitBuyCount;

        @Nullable
        public String limitBuyTips;

        @Nullable
        public String skuId;
    }

    public static class SkuDailyAmount implements Serializable {

        @Nullable
        public String currency;

        @Nullable
        public String formatedAmount;
        public int value;
    }
}
