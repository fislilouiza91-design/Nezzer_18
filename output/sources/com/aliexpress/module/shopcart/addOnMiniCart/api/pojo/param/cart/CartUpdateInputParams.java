package com.aliexpress.module.shopcart.addOnMiniCart.api.pojo.param.cart;

import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class CartUpdateInputParams extends CartDetailsInputParams implements Serializable {
    public String action;
    public String actionCartItemIds;
    public String activityId;
    public String logisticsService;
    public String quantity;
    public String shipToCountry;
}
