package com.aliexpress.module.shopcart.addOnMiniCart.api.pojo.result.common.item;

import com.aliexpress.module.shopcart.addOnMiniCart.api.pojo.result.common.Amount;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class ItemPriceInfo implements Serializable {
    public Amount bigSalePrice;
    public List<ItemPriceDisplay> itemPriceDisplays;
    public Amount originalPrice;
    public Amount sellingPrice;
}
