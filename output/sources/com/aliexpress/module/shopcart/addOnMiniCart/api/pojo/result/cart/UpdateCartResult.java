package com.aliexpress.module.shopcart.addOnMiniCart.api.pojo.result.cart;

import com.aliexpress.module.shopcart.addOnMiniCart.api.pojo.result.common.store.StoreWithItems;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class UpdateCartResult implements Serializable {
    public CartResult cartResult;
    public List<StoreWithItems> updatedStoreItemsList;
}
