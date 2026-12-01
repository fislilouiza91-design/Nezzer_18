package com.aliexpress.android.globalhouyiadapter.service.pojo;

import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class CouponRedeemResult implements Serializable {
    public Coupon coupon;
    public String errorCode;
    public String message;
    public String status;
    public boolean success;

    public static class Coupon implements Serializable {
        public String denominationText;
        public String orderAmountLimitText;
    }
}
