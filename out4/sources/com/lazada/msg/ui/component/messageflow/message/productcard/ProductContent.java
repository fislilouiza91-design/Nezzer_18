package com.lazada.msg.ui.component.messageflow.message.productcard;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.huawei.hms.support.feature.result.CommonConstant;
import gn1.i;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class ProductContent implements i, Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public String actionUrl;
    public String content;
    public String discount;
    public String iconUrl;
    public String itemId;
    public String oldPrice;
    public String orderId;
    public String price;
    public String productName;
    public String status;
    public String title;

    /* JADX INFO: renamed from: fromMap, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ i m74fromMap(Map map) {
        return fromMap((Map<String, Object>) map);
    }

    public HashMap<String, Object> toMap(HashMap<String, Object> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-416978270")) {
            return (HashMap) iSurgeon.surgeon$dispatch("-416978270", new Object[]{this, map});
        }
        map.put("title", this.title);
        map.put(FirebaseAnalytics.Param.PRICE, this.price);
        map.put("oldPrice", this.oldPrice);
        map.put(FirebaseAnalytics.Param.DISCOUNT, this.discount);
        map.put("iconUrl", this.iconUrl);
        map.put("itemId", this.itemId);
        map.put("actionUrl", this.actionUrl);
        map.put("content", this.content);
        map.put(CommonConstant.KEY_STATUS, this.status);
        map.put("orderId", this.orderId);
        map.put("productName", this.productName);
        return map;
    }

    public ProductContent fromMap(Map<String, Object> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-468011824")) {
            return (ProductContent) iSurgeon.surgeon$dispatch("-468011824", new Object[]{this, map});
        }
        if (map == null) {
            return null;
        }
        this.title = (String) map.get("title");
        this.price = (String) map.get(FirebaseAnalytics.Param.PRICE);
        this.oldPrice = (String) map.get("oldPrice");
        this.discount = (String) map.get(FirebaseAnalytics.Param.DISCOUNT);
        this.iconUrl = (String) map.get("iconUrl");
        this.itemId = (String) map.get("itemId");
        this.actionUrl = (String) map.get("actionUrl");
        this.content = (String) map.get("content");
        this.status = (String) map.get(CommonConstant.KEY_STATUS);
        this.orderId = (String) map.get("orderId");
        this.productName = (String) map.get("productName");
        return this;
    }
}
