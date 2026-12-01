package com.aliexpress.android.placeorder.types.shipping;

import androidx.annotation.Nullable;
import com.alibaba.fastjson.JSONObject;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class ShippingMethodData implements Serializable {

    @Nullable
    public Long addressId;

    @Nullable
    public List<AddressType> addressTypes;

    @Nullable
    public String cornerMode;

    @Nullable
    public String expressCode;

    @Nullable
    public JSONObject pickupInfo;

    @Nullable
    public Long pickupPointAddressId;

    @Nullable
    public String selectedType;

    @Nullable
    public Long stationId;

    @Nullable
    public String title;
}
