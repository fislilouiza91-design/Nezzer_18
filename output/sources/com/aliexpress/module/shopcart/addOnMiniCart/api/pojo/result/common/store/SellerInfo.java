package com.aliexpress.module.shopcart.addOnMiniCart.api.pojo.result.common.store;

import java.io.Serializable;
import java.util.Currency;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class SellerInfo implements Serializable {
    public String companyUrl;
    public SellerContact contactInfo;
    public Currency currency;
    public Boolean haveCoupons;
    public List<String> labels;
    public String logoImage;
    public String name;
    public Long sellerAdminSeq;
    public String sellerCountry;
    public String shipToCountry;
    public String type;
}
