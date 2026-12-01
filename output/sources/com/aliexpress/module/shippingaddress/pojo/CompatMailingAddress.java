package com.aliexpress.module.shippingaddress.pojo;

import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.framework.pojo.MailingAddress;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class CompatMailingAddress extends MailingAddress {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public String district;
    public String districtId;
    public AddressListTipInfo tipInfo;

    @JSONField(name = "cityId")
    public void setCityIdCompat(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-539862656")) {
            iSurgeon.surgeon$dispatch("-539862656", new Object[]{this, str});
        } else {
            this.cityCode = str;
        }
    }

    @JSONField(name = "provinceId")
    public void setProvinceIdCompat(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "695504219")) {
            iSurgeon.surgeon$dispatch("695504219", new Object[]{this, str});
        } else {
            this.provinceCode = str;
        }
    }
}
