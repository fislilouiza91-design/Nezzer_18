package com.aliexpress.android.globalhouyiadapter.service.dxtool.getcoupon.data;

import com.aliexpress.component.marketing.pojo.PromotionBaseResult;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class PublicCodeResult extends PromotionBaseResult {
    public PublicCouponError errorCode;
    public PublicCouponModule module;
    public boolean notSuccess;
    public String showStatus;
    public String status;

    public static class PublicCouponError implements Serializable {
        public String displayMessage;
        public String key;
    }

    public static class PublicCouponModule implements Serializable {
        public String codeScope;
        public String couponCode;
        public String tips;
    }
}
