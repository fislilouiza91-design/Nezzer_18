package com.lazada.msg.ui.component.messageflow.message.coicard;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import gn1.i;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class CoiContent implements i, Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public String action;
    public String actionUrl;
    public String addrCity;
    public String addrCountry;
    public String addrDetail1;
    public String addrDetail2;
    public String addrPhone;
    public String addrUserName;
    public String appActionUrl;
    public String brandId;
    public String buyserUserId;
    public String changeTxt;
    public boolean isConfirm = true;
    public String orderCount;
    public String orderIcon;
    public String orderId;
    public String orderPrice;
    public String orderTitle;
    public String pcTxt;
    public String sellerId;
    public String title;
    public String viewAPPUrl4Buyer;
    public String viewPCUrl4Buyer;

    /* JADX INFO: renamed from: fromMap, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ i m152fromMap(Map map) {
        return fromMap((Map<String, Object>) map);
    }

    public HashMap<String, Object> toMap(HashMap<String, Object> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "18744126")) {
            return (HashMap) iSurgeon.surgeon$dispatch("18744126", new Object[]{this, map});
        }
        if (map == null) {
            map = new HashMap<>();
        }
        map.put("sellerId", this.sellerId);
        map.put("buyserUserId", this.buyserUserId);
        map.put("pcTxt", this.pcTxt);
        map.put("title", this.title);
        map.put("brandId", this.brandId);
        map.put("changeTxt", this.changeTxt);
        map.put("orderId", this.orderId);
        map.put("orderIcon", this.orderIcon);
        map.put("orderTitle", this.orderTitle);
        map.put("orderPrice", this.orderPrice);
        map.put("orderCount", this.orderCount);
        map.put("addrUserName", this.addrUserName);
        map.put("addrDetail1", this.addrDetail1);
        map.put("addrDetail2", this.addrDetail2);
        map.put("addrCity", this.addrCity);
        map.put("addrCountry", this.addrCountry);
        map.put("addrPhone", this.addrPhone);
        map.put("viewAPPUrl4Buyer", this.viewAPPUrl4Buyer);
        map.put("viewPCUrl4Buyer", this.viewPCUrl4Buyer);
        map.put("action", this.action);
        map.put("actionUrl", this.actionUrl);
        map.put("isConfirm", Boolean.valueOf(this.isConfirm));
        map.put("appActionUrl", this.appActionUrl);
        return null;
    }

    public CoiContent fromMap(Map<String, Object> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-13269296")) {
            return (CoiContent) iSurgeon.surgeon$dispatch("-13269296", new Object[]{this, map});
        }
        if (map == null) {
            return null;
        }
        this.sellerId = (String) map.get("sellerId");
        this.buyserUserId = (String) map.get("buyserUserId");
        this.pcTxt = (String) map.get("pcTxt");
        this.title = (String) map.get("title");
        this.brandId = (String) map.get("brandId");
        this.changeTxt = (String) map.get("changeTxt");
        this.orderId = (String) map.get("orderId");
        this.orderIcon = (String) map.get("orderIcon");
        this.orderTitle = (String) map.get("orderTitle");
        this.orderPrice = (String) map.get("orderPrice");
        this.orderCount = (String) map.get("orderCount");
        this.addrUserName = (String) map.get("addrUserName");
        this.addrDetail1 = (String) map.get("addrDetail1");
        this.addrDetail2 = (String) map.get("addrDetail2");
        this.addrCity = (String) map.get("addrCity");
        this.addrCountry = (String) map.get("addrCountry");
        this.addrPhone = (String) map.get("addrPhone");
        this.viewAPPUrl4Buyer = (String) map.get("viewAPPUrl4Buyer");
        this.viewPCUrl4Buyer = (String) map.get("viewPCUrl4Buyer");
        this.action = (String) map.get("action");
        this.actionUrl = (String) map.get("actionUrl");
        this.appActionUrl = (String) map.get("appActionUrl");
        return this;
    }
}
