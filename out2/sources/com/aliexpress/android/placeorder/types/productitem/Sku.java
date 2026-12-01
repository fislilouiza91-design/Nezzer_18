package com.aliexpress.android.placeorder.types.productitem;

import androidx.annotation.Nullable;
import com.alibaba.fastjson.annotation.JSONField;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class Sku implements Serializable {

    @Nullable
    public String featureText;

    @Nullable
    @JSONField(alternateNames = {"imageUrl"}, name = "pictureUrl")
    public String pictureUrl;

    @Nullable
    public String productVariant;

    @Nullable
    public String skuId;

    @Nullable
    public String skuInfo;
}
