package com.lazada.msg.ui.component.messageflow.message.presale;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import gn1.i;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class PreSaleContent implements i, Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public String button1Txt;
    public String button1UrlAppBuyer;
    public String button1UrlAppSeller;
    public String button2Txt;
    public String button2UrlAppBuyer;
    public String button2UrlAppSeller;
    public String cardType;
    public String fromAccountId;
    public String fromAccountType;
    public String imageUrl;
    public String itemSku;
    public String itemTitle;
    public String masterUserId;
    public String orderDepositeLabel;
    public String orderDepositeValue;
    public String orderId;
    public String orderRTimeLabel;
    public String orderRTimeValue;
    public String orderStatusLabel;
    public String orderStatusValue;
    public String orderValidUnitlLabel;
    public String orderValidUnitlValue;
    public String title;
    public String toAccountId;
    public String toAccountType;

    /* JADX INFO: renamed from: fromMap, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ i m155fromMap(Map map) {
        return fromMap((Map<String, Object>) map);
    }

    public HashMap<String, Object> toMap(HashMap<String, Object> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "126563752")) {
            return (HashMap) iSurgeon.surgeon$dispatch("126563752", new Object[]{this, map});
        }
        if (map == null) {
            map = new HashMap<>();
        }
        map.put("cardType", this.cardType);
        map.put("masterUserId", this.masterUserId);
        map.put("fromAccountId", this.fromAccountId);
        map.put("fromAccountType", this.fromAccountType);
        map.put("toAccountId", this.toAccountId);
        map.put("toAccountType", this.toAccountType);
        map.put("title", this.title);
        map.put("imageUrl", this.imageUrl);
        map.put("itemTitle", this.itemTitle);
        map.put("itemSku", this.itemSku);
        map.put("orderId", this.orderId);
        map.put("orderStatusLabel", this.orderStatusLabel);
        map.put("orderStatusValue", this.orderStatusValue);
        map.put("orderValidUnitlLabel", this.orderValidUnitlLabel);
        map.put("orderValidUnitlValue", this.orderValidUnitlValue);
        map.put("orderRTimeLabel", this.orderRTimeLabel);
        map.put("orderRTimeValue", this.orderRTimeValue);
        map.put("orderDepositeLabel", this.orderDepositeLabel);
        map.put("orderDepositeValue", this.orderDepositeValue);
        map.put("button1Txt", this.button1Txt);
        map.put("button1UrlAppBuyer", this.button1UrlAppBuyer);
        map.put("button1UrlAppSeller", this.button1UrlAppSeller);
        map.put("button2Txt", this.button2Txt);
        map.put("button2UrlAppBuyer", this.button2UrlAppBuyer);
        map.put("button2UrlAppSeller", this.button2UrlAppSeller);
        return map;
    }

    public PreSaleContent fromMap(Map<String, Object> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-141162480")) {
            return (PreSaleContent) iSurgeon.surgeon$dispatch("-141162480", new Object[]{this, map});
        }
        if (map == null) {
            return null;
        }
        this.cardType = (String) map.get("cardType");
        this.masterUserId = (String) map.get("masterUserId");
        this.fromAccountId = (String) map.get("fromAccountId");
        this.fromAccountType = (String) map.get("fromAccountType");
        this.toAccountId = (String) map.get("toAccountId");
        this.toAccountType = (String) map.get("toAccountType");
        this.title = (String) map.get("title");
        this.imageUrl = (String) map.get("imageUrl");
        this.itemTitle = (String) map.get("itemTitle");
        this.itemSku = (String) map.get("itemSku");
        this.orderId = (String) map.get("orderId");
        this.orderStatusLabel = (String) map.get("orderStatusLabel");
        this.orderStatusValue = (String) map.get("orderStatusValue");
        this.orderValidUnitlLabel = (String) map.get("orderValidUnitlLabel");
        this.orderValidUnitlValue = (String) map.get("orderValidUnitlValue");
        this.orderRTimeLabel = (String) map.get("orderRTimeLabel");
        this.orderRTimeValue = (String) map.get("orderRTimeValue");
        this.orderDepositeLabel = (String) map.get("orderDepositeLabel");
        this.orderDepositeValue = (String) map.get("orderDepositeValue");
        this.button1Txt = (String) map.get("button1Txt");
        this.button1UrlAppBuyer = (String) map.get("button1UrlAppBuyer");
        this.button1UrlAppSeller = (String) map.get("button1UrlAppSeller");
        this.button2Txt = (String) map.get("button2Txt");
        this.button2UrlAppBuyer = (String) map.get("button2UrlAppBuyer");
        this.button2UrlAppSeller = (String) map.get("button2UrlAppSeller");
        return this;
    }
}
