package com.aliexpress.module.product.service.pojo;

import java.io.Serializable;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class ProductShippingInfoVO implements Serializable {
    public String buyingUnit;
    public ProductDetail.PackageInfo packageInfo;
    public String processingTime;
    public String productId;
    public String sellerAdminSeq;
    public ArrayList<ProductDetail.SkuProperty> skuPropertyList;
}
