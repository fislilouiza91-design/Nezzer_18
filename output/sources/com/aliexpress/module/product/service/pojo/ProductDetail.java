package com.aliexpress.module.product.service.pojo;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.apibase.pojo.AEBigSaleExtDTO;
import com.aliexpress.common.apibase.pojo.AEBigSaleMarkDTO;
import com.aliexpress.common.apibase.pojo.Amount;
import com.aliexpress.common.apibase.pojo.MiddleBanner;
import com.aliexpress.framework.pojo.WarrantyInfo;
import com.aliexpress.module.productdesc.service.pojo.ProductProperty;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class ProductDetail implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final long serialVersionUID = 6510960251438251696L;
    public ActivityOption activityOption;
    public String banReason;
    public AEBigSaleExtDTO bigSaleExtDTO;
    public AEBigSaleMarkDTO bigSaleMarkDTO;
    public BigSaleStdTaggingInfo bigSaleStdTaggingInfo;
    public boolean canAddSkuSeries;
    public long categoryId;
    public boolean clientShowLongImage;
    public long companyId;
    public String countPerLot;
    public boolean descAppUrl;
    public String detailUrl;
    public EarningMoneyDTO earningMoneyDTO;
    public EvaStatistic evaStatistic;
    public ArrayList<String> freeShippingCountries;
    public GroupShareInfo groupShareInfo;
    public boolean hbaFreightItem;
    public String installmentIcon;

    @JSONField(deserialize = false, serialize = false)
    public boolean isApiCache;
    public boolean isDiscountActivity;
    public boolean isItemWished;
    public boolean isLocalProd;
    public boolean isWarrantyFor3C;
    public boolean isWarrantyNation;
    public String memberPriceLoginOut;
    public String messageUrl;
    public MiddleBanner middleBanner;
    public WarrantyInfo mobileWarrantyResult;
    public String multiUnit;
    public PackageInfo packageInfo;

    @Nullable
    public PlazaSellerServiceDTO plazaSellerServiceDTO;
    public ArrayList<PriceUnit> priceOption;

    @Nullable
    public String productId;
    public ArrayList<String> productImageUrl;
    public ProductMultiLangProps productMultiLangProps;
    public int productType;

    @Nullable
    public ProductUltronDetail productUltronDetail;
    public ProductVideo productVideo;
    public PromotionTag promotionTag;
    public List<ProductProperty> props;
    public float ratings;
    public String recommendInfo;
    public String sellByLot;
    public long sellerAdminSeq;
    public SellerBasicInfoDTO sellerBasicInfo;
    public long sellerId;
    public boolean showCoinAnim;
    public ArrayList<SkuProperty> skuPropertyList;
    public int status;
    public boolean stdDescAppUrl;
    public int stock;
    public String subject;
    public TimeRemaining timeRemaining;
    public Track track;
    public Transaction transaction;
    public String unit;
    public String useStock;
    public String virtualProductType;
    public int wishListCount;
    public boolean isVoucherProduct = false;
    public boolean virtualProduct = false;
    public boolean treasureIslandItem = false;
    public String treasureIslandHelpUrl = "https://sale.aliexpress.com/Hellotaobao_m.htm";

    public static class ActivityOption implements Serializable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
        public static final int ACTIVITY_STATUS_END = 3;
        public static final int ACTIVITY_STATUS_NOSTART = 0;
        public static final int ACTIVITY_STATUS_SELLING = 2;
        public static final int ACTIVITY_STATUS_SOLDOUT = 1;
        public static final int ACTIVITY_STATUS_UNKOWN = -1;
        private static final long serialVersionUID = 6641824014839110915L;
        public Amount actMaxAmount;
        public Amount actMinAmount;
        public String activityStatus;
        public long activityWholeTime;
        public boolean coinsEnough;
        public Amount depositMaxPrice;
        public Amount depositMinPrice;
        public int discount;
        public String discountRatioTips;
        public long expirationTime;
        public String groupShareType;
        public boolean isDisplayBulkPrice;
        public boolean isDisplayIcon;
        public boolean isStock;
        public int maxPurchaseNum;
        public String mbExclusiveDisplay;
        public String mbExclusiveFlag;
        public boolean memberPriceActivity;
        public String memberPriceDesc;
        public int minCoinsCost;
        public String name;
        public PreSaleInfo preSaleInfo;
        public Amount previewActMaxAmount;
        public Amount previewActMinAmount;
        public long promotionId;
        public int promotionLeftDays;
        public int promotionLeftHours;
        public int promotionLeftMinutes;
        public int promotionLeftSecs;

        @org.jetbrains.annotations.Nullable
        public String purchaseLimitMaxTips;
        public String ruleDescContent;
        public String ruleDescTitle;
        public String ruleDescUrl;
        public int totalAvailQuantity;
        public int totalQuantity = -1;
        public String type;

        public int getActivityStatus() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-194553047")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-194553047", new Object[]{this})).intValue();
            }
            if (TextUtils.isEmpty(this.activityStatus)) {
                return -1;
            }
            if (this.activityStatus.equals("no_beginning")) {
                return 0;
            }
            if (this.activityStatus.equals("normal")) {
                return this.totalAvailQuantity == 0 ? 1 : 2;
            }
            return this.activityStatus.equals("end") ? 3 : -1;
        }

        public void setNextActivityStatus() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1500788215")) {
                iSurgeon.surgeon$dispatch("1500788215", new Object[]{this});
            } else if (getActivityStatus() == 0) {
                this.activityStatus = "normal";
            } else if (getActivityStatus() == 2) {
                this.activityStatus = "end";
            }
        }
    }

    public static class CountryItem implements Serializable {
        private static final long serialVersionUID = 4176208211506972481L;

        @Nullable
        public String id;

        @Nullable
        public String name;
    }

    public static class EarningMoneyDTO implements Serializable {
        private static final long serialVersionUID = -2037555135916201143L;
        public String earningRate;
        public String estimatedEarning;
        public String maxPrice;
        public String minPrice;
        public String newUserEarning;
    }

    public static class EvaStatistic implements Serializable {
        private static final long serialVersionUID = 1733412867399457029L;
        public int fiveStarNum;
        public int fourStarNum;
        public int negativeNum;
        public int neutralNum;
        public int oneStarNum;
        public int positiveNum;
        public int threeStarNum;
        public int totalValidNum;
        public int twoStarNum;
    }

    public static class FixedDiscount implements Serializable {
        private static final long serialVersionUID = -1586487935722195216L;
        public Amount discountAmount;
        public Amount fixedAmount;
        public String name;
        public long promotionId;
        public int promotionLeftDays;
        public int promotionLeftHours;
        public int promotionLeftMinutes;
        public int promotionLeftSecs;
        public String type;
    }

    public static class GroupShareInfo implements Serializable {
        private static final long serialVersionUID = 8916199384607380917L;
        public String groupShareType;
        public String toTargetContent;
        public String toTargetUrl;
    }

    public static class MobileDetailPriceCountdownTextInfo implements Serializable {
        private static final long serialVersionUID = -8079164883264497000L;
        public String left1Day;
        public String leftDays;
        public String leftTime;
        public String textColor;
        public String timerTextBgColor;
        public String timerTextColor;
    }

    public static class PackageInfo implements Serializable {
        private static final long serialVersionUID = 2736761246269933646L;
        public int height;
        public int length;
        public float weight;
        public int width;
    }

    public static class PlazaSellerServiceDTO implements Serializable {
        private static final long serialVersionUID = -6920796132697503089L;

        @Nullable
        public ServiceCardDTO plazaServiceDTO;

        @Nullable
        public ServiceCardDTO returnPolicyDTO;

        @Nullable
        public ServiceCardDTO warrantyDTO;
    }

    public static class PreSaleInfo implements Serializable {
        private static final long serialVersionUID = -6965040612338416027L;
        public String activityTips;
        public String balanceDescription;
        public String outOfStockTips;
    }

    public static class PriceDevice implements Serializable {
        private static final long serialVersionUID = -5683325560824066006L;
        public int deliveryTime;
        public int endNumber;
        public int index;
        public float price;
        public int startNumber;
    }

    public static class PriceUnit implements Serializable {
        private static final long serialVersionUID = -170016166589213576L;
        public BulkOption bulkOption;
        public boolean isActivity;
        public boolean isBulk;
        public Amount maxAmount;
        public int maxPurchaseNumber;
        public Amount minAmount;
        public int minPurchaseNumber;
        public Amount previewActMaxAmount;
        public Amount previewActMinAmount;
        public Amount previewMaxAmount;
        public Amount previewMinAmount;
        public ArrayList<PriceDevice> priceRangeList;
        public int processingTime;

        public static class BulkOption implements Serializable {
            private static final long serialVersionUID = 3185440886435917148L;
            public Amount skuBulkAmount;
            public int skuBulkDiscount;
            public int skuBulkOrder;
        }
    }

    public static class ProductMultiLangProps implements Serializable {
        private static final long serialVersionUID = 1337778741703170251L;
        public String productId;
        public String subject;
        public String translateSource;
    }

    public static final class ProductStatus {
        private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
        public static final int DELETED = 3;
        public static final int FORBID_SALE = 2;
        public static final int NORMAL = 0;
        public static final int NOT_EXIST = 4;
        public static final int OFFLINE = 1;
        public static final int OTHER_FORBID_SALE = 5;

        public static boolean contains(int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1189079616")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1189079616", new Object[]{Integer.valueOf(i12)})).booleanValue();
            }
            return i12 == 0 || i12 == 1 || i12 == 2 || i12 == 3 || i12 == 4 || i12 == 5;
        }

        public static String toString(int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1389236151")) {
                return (String) iSurgeon.surgeon$dispatch("1389236151", new Object[]{Integer.valueOf(i12)});
            }
            if (i12 == 0) {
                return "NORMAL";
            }
            if (i12 == 1) {
                return "OFFLINE";
            }
            if (i12 == 2) {
                return "FORBID_SALE";
            }
            if (i12 == 3) {
                return "DELETED";
            }
            if (i12 != 4) {
                return i12 != 5 ? "Illegal Status" : "OTHER_FORBID_SALE";
            }
            return "NOT_EXIST";
        }
    }

    public static final class ProductType {
        private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

        @Deprecated
        public static final int COINS_PRE_SALE_PRODUCT = 2;
        public static final int COINS_PRODUCT = 5;
        public static final int DEALS_PRODUCT = 3;
        public static final int GAGA_PRODUCT = 1;
        public static final int GROUP_BUY = 6;
        public static final int NORMAL_PRODUCT = 0;
        public static final int PRESALE = 7;
        public static final int VIRTUAL_PRODUCT = 4;

        public static boolean contains(int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1204154744")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1204154744", new Object[]{Integer.valueOf(i12)})).booleanValue();
            }
            switch (i12) {
                case 0:
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                    return true;
                default:
                    return false;
            }
        }

        public static String toString(int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1300759663")) {
                return (String) iSurgeon.surgeon$dispatch("1300759663", new Object[]{Integer.valueOf(i12)});
            }
            switch (i12) {
                case 0:
                    return "NORMAL_PRODUCT";
                case 1:
                    return "GAGA_PRODUCT";
                case 2:
                    return "COINS_PRE_SALE_PRODUCT";
                case 3:
                    return "DEALS_PRODUCT";
                case 4:
                    return "VIRTUAL_PRODUCT";
                case 5:
                    return "COINS_PRODUCT";
                case 6:
                    return "GROUP_BUY";
                case 7:
                    return "PRESALE";
                default:
                    return "Illegal Status";
            }
        }
    }

    public static class ProductVideo implements Serializable {
        private static final long serialVersionUID = -5315696465786132844L;
        public String posterUrl;
        public long videoId;
        public VideoPlayInfo videoPlayInfo;
    }

    public static class PromotionTag implements Serializable {
        private static final long serialVersionUID = 5136766475519144047L;
        public boolean coupon;
        public boolean fixedDiscount;
        public boolean fixedFreeShipping;
        public String fixedFreeShippingTip;
        public boolean hbaFreeShipping;
        public String hbaFreeShippingTip;
        public boolean platformCoupon;
        public boolean preSale;
        public boolean shoppingCoupon;
    }

    public static class SKUPropertySizeInfo implements Serializable {
        private static final long serialVersionUID = 2558894199685218486L;

        @org.jetbrains.annotations.Nullable
        public String name;

        @org.jetbrains.annotations.Nullable
        public String value;
    }

    public static class SellerBasicInfoDTO implements Serializable {
        private static final long serialVersionUID = -1887843753073189896L;
        public String email;
        public boolean isLocalSeller;
        public String loginId;
        public boolean plazaSellerElectronices;
        public boolean ruConsignmentAndMarketPlace;
        public boolean ruSelfOperation;
        public String storeChatPage;
        public String storeHomePage;
        public String storeName;
    }

    public static class ServiceCardDTO implements Serializable {
        private static final long serialVersionUID = 14933293473657292L;
        public String content;
        public String link;
        public String linkName;
        public String title;
    }

    public static class SizeInfo implements Serializable {
        private static final long serialVersionUID = 5176908416106972481L;
        public boolean hasSizeInfo;
        public String icon;
        public String sizeInfoUrl;
        public String title;
    }

    public static class SkuProperty implements Serializable {
        private static final long serialVersionUID = 2558897199685518486L;

        @Nullable
        public ArrayList<CountryItem> countryList;

        @Nullable
        public String defaultCountry;
        public boolean hasSkuImage;
        public boolean isShowTypeColor;
        public int order;

        @Nullable
        public String propertySizeChartInfoTitle;
        public String showType;
        public SizeInfo sizeInfo;
        public long skuPropertyId;
        public String skuPropertyName;
        public ArrayList<SkuPropertyValue> skuPropertyValues = new ArrayList<>();

        @Nullable
        public String skuSizePanelButton;

        @Nullable
        public String skuSizePanelTitle;
    }

    public static class SkuPropertyValue implements Serializable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
        private static final long serialVersionUID = 4235824636852146296L;

        @Nullable
        public String countryLocalSize;

        @Nullable
        public JSONObject country_size;
        public int isFake;

        @Nullable
        public List<String> propertyImages;

        @Nullable
        public String propertyMaterialImage;
        public String propertyValueDefinitionName;

        @Deprecated
        public long propertyValueId;
        public long propertyValueIdLong;
        public String propertyValueName;
        public String propertyValueTag;
        public String skuColorValue;
        public String skuPropertyImagePath;
        public String skuPropertyImageSummPath;
        public String skuPropertySendGoodsCountryCode;
        public String skuPropertyTips;
        public int skuPropertyValueShowOrder;
        public String skuPropertyValueTips;

        @org.jetbrains.annotations.Nullable
        public ArrayList<SKUPropertySizeInfo> propertySizeChartInfo = null;
        public boolean isValid = true;
        public boolean showHot = false;

        public long getPropertyValueId() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1975937653")) {
                return ((Long) iSurgeon.surgeon$dispatch("1975937653", new Object[]{this})).longValue();
            }
            long j12 = this.propertyValueIdLong;
            return j12 != 0 ? j12 : this.propertyValueId;
        }
    }

    public static class SupplierStoreCoupon implements Serializable {
        private static final long serialVersionUID = 8950132430984178933L;
        public String acquireEndDateString;
        public String acquireStartDate;
        public String activityDesc;
        public String activityName;
        public int availableNum;
        public long consumeValidTime;
        public Amount denominationAmount;
        public long id;
        public boolean isAcquirable;
        public int numPerBuyer;
        public long sellerAdminSeq;
    }

    public static class TimeRemaining implements Serializable {
        private static final long serialVersionUID = 20210962790077078L;
        public int days;
        public int hours;
        public int mins;
    }

    public static class Track implements Serializable {
        private static final long serialVersionUID = -5843611586127082451L;

        /* JADX INFO: renamed from: pv, reason: collision with root package name */
        public HashMap<String, String> f34723pv;
    }

    public static class Transaction implements Serializable {
        private static final long serialVersionUID = 8836717109992380918L;
        public String formatTradeCount;
        public int totalCount;
        public int tradeCount;
        public String tradeCountUnit;
    }

    public static class VideoPlayInfo implements Serializable {
        private static final long serialVersionUID = 4160060094611076091L;
        public String androidPhoneUrl;
        public String iphoneUrl;
        public String webUrl;
    }

    public String getVideoCoverUrl() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1034900826")) {
            return (String) iSurgeon.surgeon$dispatch("1034900826", new Object[]{this});
        }
        ProductVideo productVideo = this.productVideo;
        return (productVideo == null || productVideo.videoPlayInfo == null) ? "" : productVideo.posterUrl;
    }

    public String getVideoUrl() {
        VideoPlayInfo videoPlayInfo;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1959086595")) {
            return (String) iSurgeon.surgeon$dispatch("1959086595", new Object[]{this});
        }
        ProductVideo productVideo = this.productVideo;
        return (productVideo == null || (videoPlayInfo = productVideo.videoPlayInfo) == null) ? "" : videoPlayInfo.androidPhoneUrl;
    }

    public boolean isVirtualProduct() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-89342119")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-89342119", new Object[]{this})).booleanValue();
        }
        return this.isVoucherProduct || this.virtualProduct;
    }
}
