package com.aliexpress.module.product.service.pojo;

import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class ShippingDisplayData implements Serializable {
    private static final long serialVersionUID = -8448474545388945133L;
    public List<FastDelivery> highLight;
    public List<FastDelivery> serviceInfo;

    public static class DeliveryDisplayData implements Serializable {
    }

    public static class ShippingFeeData implements Serializable {
    }

    public static class TrackingServiceData implements Serializable {
    }
}
