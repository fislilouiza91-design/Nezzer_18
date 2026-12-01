package com.lazada.msg.ui.component.messageflow.message.voucher;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.google.firebase.analytics.FirebaseAnalytics;
import gn1.i;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class VoucherContent implements Serializable, i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public String actionCode;
    public String appBuyerUrl;
    public String appSellerUrl;
    public String cardType;
    public String currency;
    public String desc;
    public String discount;
    public String discountUnit;
    public String iconUrl;
    public String minOrderAmount;
    public String pcBuyerUrl;
    public String pcSellerUrl;
    public String period;
    public String sellerId;
    public String sellerMasterUserId;
    public String title;
    public String voucherId;

    /* JADX INFO: renamed from: fromMap, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ i m162fromMap(Map map) {
        return fromMap((Map<String, Object>) map);
    }

    public HashMap<String, Object> toMap(HashMap<String, Object> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1004907024")) {
            return (HashMap) iSurgeon.surgeon$dispatch("1004907024", new Object[]{this, map});
        }
        if (map == null) {
            map = new HashMap<>();
        }
        map.put("voucherId", this.voucherId);
        map.put("desc", this.desc);
        map.put("period", this.period);
        map.put("iconUrl", this.iconUrl);
        map.put("title", this.title);
        map.put(FirebaseAnalytics.Param.DISCOUNT, this.discount);
        map.put("discountUnit", this.discountUnit);
        map.put("sellerId", this.sellerId);
        map.put("cardType", this.cardType);
        map.put("pcSellerUrl", this.pcSellerUrl);
        map.put("appSellerUrl", this.appSellerUrl);
        map.put("pcBuyerUrl", this.pcBuyerUrl);
        map.put("appBuyerUrl", this.appBuyerUrl);
        map.put("actionCode", this.actionCode);
        map.put(FirebaseAnalytics.Param.CURRENCY, this.currency);
        map.put("minOrderAmount", this.minOrderAmount);
        map.put("sellerMasterUserId", this.sellerMasterUserId);
        return map;
    }

    public VoucherContent fromMap(Map<String, Object> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-455985904")) {
            return (VoucherContent) iSurgeon.surgeon$dispatch("-455985904", new Object[]{this, map});
        }
        if (map == null) {
            return null;
        }
        this.voucherId = (String) map.get("voucherId");
        this.desc = (String) map.get("desc");
        this.period = (String) map.get("period");
        this.iconUrl = (String) map.get("iconUrl");
        this.title = (String) map.get("title");
        this.discount = (String) map.get(FirebaseAnalytics.Param.DISCOUNT);
        this.discountUnit = (String) map.get("discountUnit");
        this.sellerId = (String) map.get("sellerId");
        this.cardType = (String) map.get("cardType");
        this.pcSellerUrl = (String) map.get("pcSellerUrl");
        this.pcBuyerUrl = (String) map.get("pcBuyerUrl");
        this.appSellerUrl = (String) map.get("appSellerUrl");
        this.appBuyerUrl = (String) map.get("appBuyerUrl");
        this.actionCode = (String) map.get("actionCode");
        this.currency = (String) map.get(FirebaseAnalytics.Param.CURRENCY);
        this.minOrderAmount = (String) map.get("minOrderAmount");
        this.sellerMasterUserId = (String) map.get("sellerMasterUserId");
        return this;
    }
}
