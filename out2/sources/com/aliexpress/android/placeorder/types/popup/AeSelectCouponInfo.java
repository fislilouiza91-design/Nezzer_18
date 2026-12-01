package com.aliexpress.android.placeorder.types.popup;

import com.aliexpress.common.apibase.pojo.Amount;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AeSelectCouponInfo implements Serializable {
    public List<MobileOrderCouponDTO> acrossStoreSelectCouponList;
    public boolean haveAcrossStoreSelectCoupon;
    public boolean haveShoppingCoupon;
    public Amount shoppingCouponAmount;
    public boolean useShoppingCoupon;
}
