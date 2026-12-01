package com.aliexpress.android.moduleaisku.data.model.dto;

import androidx.annotation.Nullable;
import com.alibaba.fastjson.JSONObject;
import com.aliexpress.module.product.service.pojo.ProductDetail;
import com.aliexpress.module.product.service.pojo.SKUPrice;
import java.io.Serializable;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AISkuDTO implements Serializable {

    @Nullable
    public ArrayList<SKUPrice> priceList;

    @Nullable
    public ArrayList<ProductDetail.SkuProperty> productSKUProperties;

    @Nullable
    public JSONObject vehicleInfo;

    @Nullable
    public JSONObject vehicleModel;
}
