package com.aliexpress.module.placeorder;

import com.alibaba.droid.ripper.c;
import com.alibaba.fastjson.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public abstract class IPlaceOrderService extends c {
    public abstract void injectAddressData(JSONObject jSONObject);

    public abstract void injectPDPPoSession(String str, JSONObject jSONObject);

    public abstract void preFetchAddressData();
}
