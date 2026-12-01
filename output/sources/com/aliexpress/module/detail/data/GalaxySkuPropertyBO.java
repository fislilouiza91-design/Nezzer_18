package com.aliexpress.module.detail.data;

import com.aliexpress.module.detail.data.productdetail.GalaxyProductDetail;
import java.io.Serializable;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class GalaxySkuPropertyBO implements Serializable {
    public long selectPropertyValueId;
    public ArrayList<GalaxyProductDetail.GalaxySkuPropertyValue> skuPropertyValues = new ArrayList<>();
    public int supportTabImgSelect;
}
