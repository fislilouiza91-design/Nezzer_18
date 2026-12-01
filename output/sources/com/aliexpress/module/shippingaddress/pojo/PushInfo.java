package com.aliexpress.module.shippingaddress.pojo;

import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class PushInfo implements Serializable {
    public String actionType;
    public List<RecommendAddressResult.RecommendAddress> addressList;
    public List<String> aerCountries;
    public String buttonTxt;
    public Global global;
    public String shouldPush;

    public static class Global implements Serializable {
        public String customType;
    }
}
