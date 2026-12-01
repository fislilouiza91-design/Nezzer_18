package com.aliexpress.module.shopcart.addOnMiniCart.api.pojo.result.cart.dto;

import com.aliexpress.module.shopcart.addOnMiniCart.api.pojo.result.common.Amount;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class UpdatedItem implements Serializable {
    public Long cartId;
    public String logisticsServiceName;
    public Amount productPrice;
    public Long quantityAmount;
}
