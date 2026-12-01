package com.alibaba.global.payment.sdk.pojo;

import com.alibaba.fastjson.annotation.JSONField;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class BillingAddressUserInputData implements Serializable {

    @JSONField(name = "address1")
    public String address1;

    @JSONField(name = "address2")
    public String address2;

    @JSONField(name = "city")
    public String city;

    @JSONField(name = "country")
    public String country;

    @JSONField(name = "state")
    public String state;

    @JSONField(name = "zipCode")
    public String zipCode;
}
