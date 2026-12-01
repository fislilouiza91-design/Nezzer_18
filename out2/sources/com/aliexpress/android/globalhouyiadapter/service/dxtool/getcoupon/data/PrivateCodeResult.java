package com.aliexpress.android.globalhouyiadapter.service.dxtool.getcoupon.data;

import com.aliexpress.component.marketing.pojo.PromotionBaseResult;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class PrivateCodeResult extends PromotionBaseResult {
    public PrivateCouponModule module;

    public static class CouponExtraData implements Serializable {
        public String couponCode;
    }

    public static class PrivateCouponModule implements Serializable {
        public CouponExtraData extraData;
    }
}
