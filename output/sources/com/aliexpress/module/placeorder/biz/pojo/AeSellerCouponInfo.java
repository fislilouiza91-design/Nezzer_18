package com.aliexpress.module.placeorder.biz.pojo;

import java.io.Serializable;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class AeSellerCouponInfo implements Serializable {
    public Map<Long, Long> selectedSellerCouponMap;
    public long sellerAdminSeq;
    public Map<Long, List<MobileOrderCouponDTO>> sellerCouponMap;
}
