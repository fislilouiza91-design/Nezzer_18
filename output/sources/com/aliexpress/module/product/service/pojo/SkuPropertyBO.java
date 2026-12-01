package com.aliexpress.module.product.service.pojo;

import java.io.Serializable;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class SkuPropertyBO implements Serializable {
    public long selectPropertyValueId;
    public ArrayList<ProductDetail.SkuPropertyValue> skuPropertyValues = new ArrayList<>();
    public int supportTabImgSelect;
}
