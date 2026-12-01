package com.aliexpress.android.placeorder.types.popup;

import java.io.Serializable;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AeSellerCouponInfo implements Serializable {
    public Map<Long, Long> selectedSellerCouponMap;
    public long sellerAdminSeq;
    public Map<Long, List<MobileOrderCouponDTO>> sellerCouponMap;
}
