package com.aliexpress.module.shopcart.addOnMiniCart.api.pojo.result.common.store;

import java.io.Serializable;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class SellerContact implements Serializable {
    public String actionName;
    public Map<String, String> actionParams;
    public String actionUrl;
    public ContactType type;

    public enum ContactType {
        CONTACT,
        CHAT
    }
}
