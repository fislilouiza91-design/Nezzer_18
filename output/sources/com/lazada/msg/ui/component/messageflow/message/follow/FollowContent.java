package com.lazada.msg.ui.component.messageflow.message.follow;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.module_store.SellerStoreActivity;
import gn1.i;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class FollowContent implements Serializable, i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public String action;
    public String actionUrl;
    public String desc;
    public String iconUrl;
    public String mallIconUrl;
    public String sellerId;
    public String sellerUserId;
    public String shopId;
    public String targetUserId;
    public String title;

    /* JADX INFO: renamed from: fromMap, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ i m153fromMap(Map map) {
        return fromMap((Map<String, Object>) map);
    }

    public HashMap<String, Object> toMap(HashMap<String, Object> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1612540432")) {
            return (HashMap) iSurgeon.surgeon$dispatch("-1612540432", new Object[]{this, map});
        }
        if (map == null) {
            map = new HashMap<>();
        }
        map.put("title", this.title);
        map.put("desc", this.desc);
        map.put("iconUrl", this.iconUrl);
        map.put("sellerId", this.sellerId);
        map.put(SellerStoreActivity.STORE_NO_V2, this.shopId);
        map.put("targetUserId", this.targetUserId);
        map.put("mallIconUrl", this.mallIconUrl);
        map.put("action", this.action);
        map.put("actionUrl", this.actionUrl);
        map.put("sellerUserId", this.sellerUserId);
        return map;
    }

    public FollowContent fromMap(Map<String, Object> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-182028494")) {
            return (FollowContent) iSurgeon.surgeon$dispatch("-182028494", new Object[]{this, map});
        }
        if (map == null) {
            return null;
        }
        this.desc = (String) map.get("desc");
        this.iconUrl = (String) map.get("iconUrl");
        this.title = (String) map.get("title");
        this.sellerId = (String) map.get("sellerId");
        this.shopId = (String) map.get(SellerStoreActivity.STORE_NO_V2);
        this.mallIconUrl = (String) map.get("mallIconUrl");
        this.targetUserId = (String) map.get("targetUserId");
        this.action = (String) map.get("action");
        this.actionUrl = (String) map.get("actionUrl");
        this.sellerUserId = (String) map.get("sellerUserId");
        return this;
    }
}
