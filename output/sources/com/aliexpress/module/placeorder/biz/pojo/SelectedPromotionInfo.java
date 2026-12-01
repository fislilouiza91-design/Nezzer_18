package com.aliexpress.module.placeorder.biz.pojo;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class SelectedPromotionInfo implements Serializable {
    public PromotionLine coinInfo;
    public Map<String, PromotionLine> couponInfoMap = new HashMap();
    public String promotionCode;
}
