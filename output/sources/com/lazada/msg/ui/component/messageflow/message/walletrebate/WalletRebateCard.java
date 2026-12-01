package com.lazada.msg.ui.component.messageflow.message.walletrebate;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.taobao.message.ripple.constant.ChannelConstants;
import gn1.i;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class WalletRebateCard implements i, Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public String amount;
    public String buyerUserId;
    public String currencyCode;
    public String description;
    public String expireTime;
    public String nation;
    public String rebateName;
    public String transId;

    /* JADX INFO: renamed from: fromMap, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ i m163fromMap(Map map) {
        return fromMap((Map<String, Object>) map);
    }

    public HashMap<String, Object> toMap(HashMap<String, Object> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-376894263")) {
            return (HashMap) iSurgeon.surgeon$dispatch("-376894263", new Object[]{this, map});
        }
        if (map == null) {
            map = new HashMap<>();
        }
        map.put("rebateName", this.rebateName);
        map.put("description", this.description);
        map.put("amount", this.amount);
        map.put("currencyCode", this.currencyCode);
        map.put("expireTime", this.expireTime);
        map.put("nation", this.nation);
        map.put(ChannelConstants.BUYER_USER_ID, this.buyerUserId);
        map.put(HiAnalyticsConstant.HaKey.BI_KEY_TRANSID, this.transId);
        return map;
    }

    public WalletRebateCard fromMap(Map<String, Object> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "841713780")) {
            return (WalletRebateCard) iSurgeon.surgeon$dispatch("841713780", new Object[]{this, map});
        }
        if (map == null) {
            return null;
        }
        this.rebateName = (String) map.get("rebateName");
        this.description = (String) map.get("description");
        this.amount = (String) map.get("amount");
        this.currencyCode = (String) map.get("currencyCode");
        this.expireTime = (String) map.get("expireTime");
        this.nation = (String) map.get("nation");
        this.buyerUserId = (String) map.get(ChannelConstants.BUYER_USER_ID);
        this.transId = (String) map.get(HiAnalyticsConstant.HaKey.BI_KEY_TRANSID);
        return this;
    }
}
