package com.aliexpress.android.moduleaisku.legacy.detail.data.sku.dto;

import com.alibaba.fastjson.JSONObject;
import com.aliexpress.android.moduleaisku.legacy.detail.data.productdetail.GalaxyProductDetail;
import com.aliexpress.android.moduleaisku.legacy.detail.data.productdetail.GalaxySKUPrice;
import java.io.Serializable;
import java.util.ArrayList;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class GalaxySkuDTO implements Serializable {

    @Nullable
    public ArrayList<GalaxySKUPrice> priceList;

    @Nullable
    public ArrayList<GalaxyProductDetail.GalaxySkuProperty> productSKUProperties;

    @Nullable
    public JSONObject vehicleInfo;

    @Nullable
    public JSONObject vehicleModel;
}
