package com.aliexpress.android.placeorder.types.shipping.usshipping;

import androidx.annotation.Nullable;
import com.alibaba.fastjson.annotation.JSONField;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class ProductInfoExt implements Serializable {

    @JSONField(alternateNames = {"itemCount"}, name = "productCount")
    public long productCount = 1;

    @Nullable
    @JSONField(alternateNames = {"itemId"}, name = "productId")
    public String productId;

    @Nullable
    @JSONField(alternateNames = {"itemMaxLimit"}, name = "productMaxLimit")
    public String productMaxLimit;

    @Nullable
    public POAmount sellingAmount;

    @Nullable
    public String shipFromCountry;

    @Nullable
    public String shipFromID;

    @Nullable
    public String shopCartId;
}
