package com.lazada.msg.ui.component.messageflow.message.rich;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.huawei.hms.support.feature.result.CommonConstant;
import java.io.Serializable;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class RichContent implements Serializable {
    public static final int ITEM = 2;
    public static final int ORDER = 1;
    public String actionUrl;
    public String content;
    public int contentType;
    public String discount;
    public String iconUrl;
    public String itemId;
    public String oldPrice;
    public String orderId;
    public String price;
    public String productName;
    public String status;
    public String title;

    public RichContent(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.contentType = 2;
        this.title = str;
        this.price = str2;
        this.oldPrice = str3;
        this.discount = str4;
        this.iconUrl = str5;
        this.itemId = str6;
        this.actionUrl = str7;
    }

    public RichContent(String str, String str2, String str3, String str4, String str5, String str6) {
        this.contentType = 1;
        this.title = str;
        this.iconUrl = str2;
        this.actionUrl = str3;
        this.content = str4;
        this.status = str5;
        this.orderId = str6;
    }

    public RichContent(Map<String, Object> map) {
        this.contentType = 1;
        if (map == null) {
            return;
        }
        if (map.containsKey("itemId")) {
            this.contentType = 2;
            this.title = (String) map.get("title");
            this.price = (String) map.get(FirebaseAnalytics.Param.PRICE);
            this.oldPrice = (String) map.get("oldPrice");
            this.discount = (String) map.get(FirebaseAnalytics.Param.DISCOUNT);
            this.iconUrl = (String) map.get("iconUrl");
            this.itemId = (String) map.get("itemId");
            this.actionUrl = (String) map.get("actionUrl");
            return;
        }
        if (map.containsKey("orderId")) {
            this.contentType = 1;
            this.title = (String) map.get("title");
            this.iconUrl = (String) map.get("iconUrl");
            this.actionUrl = (String) map.get("actionUrl");
            this.content = (String) map.get("content");
            this.status = (String) map.get(CommonConstant.KEY_STATUS);
            this.orderId = (String) map.get("orderId");
            this.productName = (String) map.get("productName");
        }
    }
}
