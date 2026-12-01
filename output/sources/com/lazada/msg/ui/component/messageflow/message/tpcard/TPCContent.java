package com.lazada.msg.ui.component.messageflow.message.tpcard;

import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.ripple.constant.ChannelConstants;
import gn1.i;
import ho1.b;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class TPCContent implements i, Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public List<b> attributeInfos;
    public String attributeListJsonStr;
    public String brandId;
    public String buttonLeftLabel;
    public String buttonLeftUrlAPP;
    public String buttonLeftUrlPC;
    public String buttonRightLabel;
    public String buttonRightUrlAPP;
    public String buttonRightUrlPC;
    public String buyerUserId;
    public String iconUrl;
    public String itemSize;
    public String itemStr;
    public String itemTxt;
    public String masterUserId;
    public String orderDate;
    public String orderId;
    public String orderPrice;
    public String orderStatus;
    public String otherCount;
    public String pcTxt;
    public String priceLabel;
    public String priceStr;
    public String sellerId;
    public String subOrderCount;
    public String subOrderIcon;
    public String subOrderSKU;
    public String subOrderTitle;
    public String title;
    public String toPayAPPUrl4Buyer;
    public String toPayPCUrl4Buyer;
    public String totalItem;

    /* JADX INFO: renamed from: fromMap, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ i m161fromMap(Map map) {
        return fromMap((Map<String, Object>) map);
    }

    public HashMap<String, Object> toMap(HashMap<String, Object> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1450332333")) {
            return (HashMap) iSurgeon.surgeon$dispatch("-1450332333", new Object[]{this, map});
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
        map.put("subOrderIcon", this.subOrderIcon);
        map.put("subOrderTitle", this.subOrderTitle);
        map.put("subOrderSKU", this.subOrderSKU);
        map.put("subOrderCount", this.subOrderCount);
        map.put("totalItem", this.totalItem);
        map.put("otherCount", this.otherCount);
        map.put("orderStatus", this.orderStatus);
        map.put("orderDate", this.orderDate);
        map.put("orderPrice", this.orderPrice);
        map.put("toPayAPPUrl4Buyer", this.toPayAPPUrl4Buyer);
        map.put("toPayPCUrl4Buyer", this.toPayPCUrl4Buyer);
        map.put("masterUserId", this.masterUserId);
        map.put("iconUrl", this.iconUrl);
        map.put("itemSize", this.itemSize);
        map.put("itemStr", this.itemStr);
        map.put("itemTxt", this.itemTxt);
        map.put("priceLabel", this.priceLabel);
        map.put("priceStr", this.priceStr);
        map.put("attributeListJsonStr", this.attributeListJsonStr);
        map.put("buttonLeftLabel", this.buttonLeftLabel);
        map.put("buttonLeftUrlPC", this.buttonLeftUrlPC);
        map.put("buttonLeftUrlAPP", this.buttonLeftUrlAPP);
        map.put("buttonRightLabel", this.buttonRightLabel);
        map.put("buttonRightUrlPC", this.buttonRightUrlPC);
        map.put("buttonRightUrlAPP", this.buttonRightUrlAPP);
        return map;
    }

    public TPCContent fromMap(Map<String, Object> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2047955912")) {
            return (TPCContent) iSurgeon.surgeon$dispatch("2047955912", new Object[]{this, map});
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
        this.subOrderIcon = (String) map.get("subOrderIcon");
        this.subOrderTitle = (String) map.get("subOrderTitle");
        this.subOrderSKU = (String) map.get("subOrderSKU");
        this.subOrderCount = (String) map.get("subOrderCount");
        this.orderStatus = (String) map.get("orderStatus");
        this.orderDate = (String) map.get("orderDate");
        this.orderPrice = (String) map.get("orderPrice");
        this.toPayAPPUrl4Buyer = (String) map.get("toPayAPPUrl4Buyer");
        this.toPayPCUrl4Buyer = (String) map.get("toPayPCUrl4Buyer");
        this.totalItem = (String) map.get("totalItem");
        this.otherCount = (String) map.get("otherCount");
        this.masterUserId = (String) map.get("masterUserId");
        this.iconUrl = (String) map.get("iconUrl");
        this.itemSize = (String) map.get("itemSize");
        this.itemStr = (String) map.get("itemStr");
        this.itemTxt = (String) map.get("itemTxt");
        this.priceLabel = (String) map.get("priceLabel");
        this.priceStr = (String) map.get("priceStr");
        this.attributeListJsonStr = (String) map.get("attributeListJsonStr");
        this.buttonLeftLabel = (String) map.get("buttonLeftLabel");
        this.buttonLeftUrlPC = (String) map.get("buttonLeftUrlPC");
        this.buttonLeftUrlAPP = (String) map.get("buttonLeftUrlAPP");
        this.buttonRightLabel = (String) map.get("buttonRightLabel");
        this.buttonRightUrlPC = (String) map.get("buttonRightUrlPC");
        this.buttonRightUrlAPP = (String) map.get("buttonRightUrlAPP");
        try {
            if (!TextUtils.isEmpty(this.attributeListJsonStr)) {
                this.attributeInfos = JSON.parseArray(this.attributeListJsonStr, b.class);
            }
        } catch (Exception unused) {
        }
        return this;
    }
}
