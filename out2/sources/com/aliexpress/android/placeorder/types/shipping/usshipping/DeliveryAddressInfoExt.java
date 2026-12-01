package com.aliexpress.android.placeorder.types.shipping.usshipping;

import androidx.annotation.Nullable;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class DeliveryAddressInfoExt implements Serializable {

    @Nullable
    public String addressType;

    @Nullable
    public String selectedServiceGroupName;

    @Nullable
    public String shipToCity;

    @Nullable
    public String shipToCityId;

    @Nullable
    public String shipToCountry;

    @Nullable
    public String shipToProvince;

    @Nullable
    public String shipToProvinceId;
    public boolean supportPickup;
    public boolean supportPostOffice;
}
