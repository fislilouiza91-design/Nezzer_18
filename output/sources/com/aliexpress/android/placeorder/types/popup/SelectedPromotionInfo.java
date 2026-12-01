package com.aliexpress.android.placeorder.types.popup;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class SelectedPromotionInfo implements Serializable {
    public PromotionLine coinInfo;
    public Map<String, PromotionLine> couponInfoMap = new HashMap();
    public String promotionCode;
}
