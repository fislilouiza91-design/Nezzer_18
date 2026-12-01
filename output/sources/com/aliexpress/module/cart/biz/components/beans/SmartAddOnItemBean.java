package com.aliexpress.module.cart.biz.components.beans;

import com.alibaba.fastjson.JSONObject;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class SmartAddOnItemBean implements Serializable {
    public ImageBean image;
    public PriceBean prices;
    public String productClickUrl;
    public String productId;

    public static class ImageBean implements Serializable {
        public String imgUrl;
    }

    public static class PriceBean implements Serializable {
        public JSONObject salePrice;
        public String skuId;
    }
}
