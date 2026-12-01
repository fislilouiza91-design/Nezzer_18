package com.aliexpress.module.shopcart.addOnMiniCart.api.pojo.result.common;

import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class DiscountInfo implements Serializable {
    public Amount amount;
    public String description;
    public String icon;
    public String name;
    public DiscountType type;

    public enum DiscountType {
        DISCOUNT,
        COUPON,
        TAX,
        FEE,
        COIN
    }
}
