package com.aliexpress.module.shopcart.addOnMiniCart.api.pojo.result;

import com.aliexpress.module.shopcart.addOnMiniCart.api.pojo.result.cart.UpdateCartResult;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class ShopCartUpdateResultV2 implements Serializable {
    public ErrorCode errorCode;
    public String errorMessage;
    public UpdateCartResult result;
    public boolean success;
}
