package com.lazada.msg.ui.component.messageflow.message.wimocard;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.ripple.constant.ChannelConstants;
import gn1.i;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class WimoContent implements i, Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public String action;
    public String actionUrl;
    public String brandId;
    public String buyerUserId;
    public String moreOrderViewAPPUrl4Buyer;
    public String moreOrderViewPCUrl4Buyer;
    public String orderCount;
    public String orderDate;
    public String orderIcon;
    public String orderId;
    public String orderPrice;
    public String orderStatus;
    public String orderTitle;
    public String packageViewAPPUrl4Buyer;
    public String packageViewPCUrl4Buyer;
    public String pcTxt;
    public String sellerId;
    public String title;

    /* JADX INFO: renamed from: fromMap, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ i m164fromMap(Map map) {
        return fromMap((Map<String, Object>) map);
    }

    public HashMap<String, Object> toMap(HashMap<String, Object> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "196247552")) {
            return (HashMap) iSurgeon.surgeon$dispatch("196247552", new Object[]{this, map});
        }
        if (map == null) {
            map = new HashMap<>();
        }
        map.put("sellerId", this.sellerId);
        map.put(ChannelConstants.BUYER_USER_ID, this.buyerUserId);
        map.put("pcTxt", this.pcTxt);
        map.put("title", this.title);
        map.put("brandId", this.brandId);
        map.put("orderId", this.orderId);
        map.put("orderIcon", this.orderIcon);
        map.put("orderTitle", this.orderTitle);
        map.put("orderPrice", this.orderPrice);
        map.put("orderCount", this.orderCount);
        map.put("orderStatus", this.orderStatus);
        map.put("action", this.action);
        map.put("actionUrl", this.actionUrl);
        map.put("orderDate", this.orderDate);
        map.put("moreOrderViewAPPUrl4Buyer", this.moreOrderViewAPPUrl4Buyer);
        map.put("moreOrderViewPCUrl4Buyer", this.moreOrderViewPCUrl4Buyer);
        map.put("packageViewAPPUrl4Buyer", this.packageViewAPPUrl4Buyer);
        map.put("packageViewPCUrl4Buyer", this.packageViewPCUrl4Buyer);
        return map;
    }

    public WimoContent fromMap(Map<String, Object> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "865718642")) {
            return (WimoContent) iSurgeon.surgeon$dispatch("865718642", new Object[]{this, map});
        }
        if (map == null) {
            return null;
        }
        this.sellerId = (String) map.get("sellerId");
        this.buyerUserId = (String) map.get(ChannelConstants.BUYER_USER_ID);
        this.pcTxt = (String) map.get("pcTxt");
        this.title = (String) map.get("title");
        this.brandId = (String) map.get("brandId");
        this.orderId = (String) map.get("orderId");
        this.orderIcon = (String) map.get("orderIcon");
        this.orderTitle = (String) map.get("orderTitle");
        this.orderPrice = (String) map.get("orderPrice");
        this.orderCount = (String) map.get("orderCount");
        this.orderStatus = (String) map.get("orderStatus");
        this.action = (String) map.get("action");
        this.actionUrl = (String) map.get("actionUrl");
        this.orderDate = (String) map.get("orderDate");
        this.moreOrderViewAPPUrl4Buyer = (String) map.get("moreOrderViewAPPUrl4Buyer");
        this.moreOrderViewPCUrl4Buyer = (String) map.get("moreOrderViewPCUrl4Buyer");
        this.packageViewAPPUrl4Buyer = (String) map.get("packageViewAPPUrl4Buyer");
        this.packageViewPCUrl4Buyer = (String) map.get("packageViewPCUrl4Buyer");
        return this;
    }
}
