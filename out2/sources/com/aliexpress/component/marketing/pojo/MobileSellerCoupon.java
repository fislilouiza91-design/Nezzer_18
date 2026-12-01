package com.aliexpress.component.marketing.pojo;

import java.io.Serializable;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class MobileSellerCoupon extends MobileCoupon implements Serializable {
    public long activityId;

    @Nullable
    public String assignCode;
    public boolean expanded;
    public MobileSellerCouponCopy mobileSellerCouponCopy;
    public String mobileSellerCouponRangeUrl;
    public String msiteSellerCouponRangeUrl;

    @Nullable
    public String oldPromotionId;
    public long orderId;
    public boolean rangeType;
    public boolean received;
    public long sellerAdminId;
    public SellerShopSimpleInfo sellerShopSimpleInfo;
    public boolean showTargetURL;
}
