package com.lazada.msg.ui.component.messageflow.message.rtmcard;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import gn1.i;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class RtmContent implements i, Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public String action;
    public String actionUrl;
    public String brandId;
    public String orderTotalCount;
    public String orderTotalPrice;
    public String orderTotalPriceUnit;
    public String refundOrderDate;
    public String refundOrderId;
    public String refundOrderReason;
    public String sellerId;
    public String subOrderCount;
    public String subOrderIcon;
    public String subOrderIcon2;
    public String subOrderPrice;
    public String subOrderPriceUnit;
    public String subOrderSKU;
    public String subOrderTitle;
    public String targetUserId;
    public String title;
    public String viewAPPUrl4Buyer;
    public String viewAPPUrl4Seller;
    public String viewUrl4Buyer;
    public String viewUrl4Seller;

    /* JADX INFO: renamed from: fromMap, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ i m159fromMap(Map map) {
        return fromMap((Map<String, Object>) map);
    }

    public HashMap<String, Object> toMap(HashMap<String, Object> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1266243046")) {
            return (HashMap) iSurgeon.surgeon$dispatch("-1266243046", new Object[]{this, map});
        }
        if (map == null) {
            map = new HashMap<>();
        }
        map.put("sellerId", this.sellerId);
        map.put("targetUserId", this.targetUserId);
        map.put("title", this.title);
        map.put("brandId", this.brandId);
        map.put("subOrderIcon", this.subOrderIcon);
        map.put("subOrderIcon2", this.subOrderIcon2);
        map.put("subOrderTitle", this.subOrderTitle);
        map.put("subOrderPrice", this.subOrderPrice);
        map.put("subOrderPriceUnit", this.subOrderPriceUnit);
        map.put("subOrderSKU", this.subOrderSKU);
        map.put("subOrderCount", this.subOrderCount);
        map.put("orderTotalCount", this.orderTotalCount);
        map.put("orderTotalPrice", this.orderTotalPrice);
        map.put("orderTotalPriceUnit", this.orderTotalPriceUnit);
        map.put("refundOrderId", this.refundOrderId);
        map.put("refundOrderDate", this.refundOrderDate);
        map.put("refundOrderReason", this.refundOrderReason);
        map.put("viewUrl4Buyer", this.viewUrl4Buyer);
        map.put("viewUrl4Seller", this.viewUrl4Seller);
        map.put("viewAPPUrl4Buyer", this.viewAPPUrl4Buyer);
        map.put("viewAPPUrl4Seller", this.viewAPPUrl4Seller);
        map.put("action", this.action);
        map.put("actionUrl", this.actionUrl);
        return map;
    }

    public RtmContent fromMap(Map<String, Object> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1270135728")) {
            return (RtmContent) iSurgeon.surgeon$dispatch("-1270135728", new Object[]{this, map});
        }
        if (map == null) {
            return null;
        }
        this.sellerId = (String) map.get("sellerId");
        this.targetUserId = (String) map.get("targetUserId");
        this.title = (String) map.get("title");
        this.brandId = (String) map.get("brandId");
        this.subOrderIcon = (String) map.get("subOrderIcon");
        this.subOrderIcon2 = (String) map.get("subOrderIcon2");
        this.subOrderTitle = (String) map.get("subOrderTitle");
        this.subOrderPrice = (String) map.get("subOrderPrice");
        this.subOrderPriceUnit = (String) map.get("subOrderPriceUnit");
        this.subOrderSKU = (String) map.get("subOrderSKU");
        this.subOrderCount = (String) map.get("subOrderCount");
        this.orderTotalCount = (String) map.get("orderTotalCount");
        this.orderTotalPrice = (String) map.get("orderTotalPrice");
        this.orderTotalPriceUnit = (String) map.get("orderTotalPriceUnit");
        this.refundOrderId = (String) map.get("refundOrderId");
        this.refundOrderDate = (String) map.get("refundOrderDate");
        this.refundOrderReason = (String) map.get("refundOrderReason");
        this.viewUrl4Buyer = (String) map.get("viewUrl4Buyer");
        this.viewUrl4Seller = (String) map.get("viewUrl4Seller");
        this.viewAPPUrl4Buyer = (String) map.get("viewAPPUrl4Buyer");
        this.viewAPPUrl4Seller = (String) map.get("viewAPPUrl4Seller");
        this.action = (String) map.get("action");
        this.actionUrl = (String) map.get("actionUrl");
        return this;
    }
}
