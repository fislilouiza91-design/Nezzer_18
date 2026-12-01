package com.aliexpress.module.shopcart.addOnMiniCart.api.pojo.result.cart.dto.price;

import com.aliexpress.module.shopcart.addOnMiniCart.api.pojo.result.common.Amount;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class CartPriceBlock implements Serializable {
    public Boolean checkoutButtonActive;
    public List<CartPriceOrderCharge> orders;
    public Amount previewTotal;
    public Amount subTotal;
    public Amount total;
    public Amount totalSaving;
}
