package com.aliexpress.android.placeorder.types.popup;

import com.aliexpress.common.apibase.pojo.Amount;
import java.io.Serializable;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class CoinsPromotionInfo implements Serializable {
    public long coinNums;
    public Amount discountAmount;
    public boolean selected;
    public Map<String, List<Long>> sellerPromotionIds;
    public String toolCode;
}
