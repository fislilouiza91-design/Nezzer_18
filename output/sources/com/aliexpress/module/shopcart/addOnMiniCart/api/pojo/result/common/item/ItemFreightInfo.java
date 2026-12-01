package com.aliexpress.module.shopcart.addOnMiniCart.api.pojo.result.common.item;

import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class ItemFreightInfo implements Serializable {
    public List<ItemFreightService> availableFreightServices;
    public String deliveryDate;
    public DeliveryType deliveryType;
    public boolean freeShipping;
    public String freightCost;
    public String logisticsServiceName;
    public ItemFreightService recommendedFreightService;
    public String serviceHint;

    public enum DeliveryType {
        FLASH_DELIVERY,
        STANDARD_SHIPPING
    }
}
