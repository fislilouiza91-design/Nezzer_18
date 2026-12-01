package com.aliexpress.module.placeorder.biz.ui.code_popup;

import androidx.annotation.Nullable;
import com.aliexpress.common.apibase.pojo.Amount;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class CouponCodePromotionInfo implements Serializable {
    public String couponCode;

    @Nullable
    public Integer maxCouponInputAttempts;
    public boolean selectedPlatformCoupon;
    public String tip;
    public Amount useCouponCodeAmount;
}
