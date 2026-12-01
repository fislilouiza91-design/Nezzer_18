package com.aliexpress.module.shopcart.addOnMiniCart.api.pojo.result.common.item;

import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class ItemPriceDisplay implements Serializable {
    public String copyShowStr;
    public ItemPriceType itemPriceType;

    public enum ItemPriceType {
        DISCOUNT,
        NEW_USER,
        FIXED_PRICE,
        PLATFORM_ALLOWANCE
    }
}
