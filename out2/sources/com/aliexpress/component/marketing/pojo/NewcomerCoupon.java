package com.aliexpress.component.marketing.pojo;

import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class NewcomerCoupon implements Serializable {
    public String code;
    public String codeInfo;
    public CouponInfo returnObject;
    public boolean success;

    public class CouponInfo implements Serializable {
        public String couponImgUrl;
        public String denomination;
        public String failTip;
        public String orderAmountLimit;
        public String successTip;
        public String title;

        public CouponInfo() {
        }
    }
}
