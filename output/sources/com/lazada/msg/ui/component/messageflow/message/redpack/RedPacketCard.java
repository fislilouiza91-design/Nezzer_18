package com.lazada.msg.ui.component.messageflow.message.redpack;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import gn1.i;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class RedPacketCard implements i, Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public String actionCode;
    public String collected;
    public String seal;
    public String sellerId;
    public String sellerMasterUserId;
    public String text;
    public String title;

    /* JADX INFO: renamed from: fromMap, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ i m158fromMap(Map map) {
        return fromMap((Map<String, Object>) map);
    }

    public HashMap<String, Object> toMap(HashMap<String, Object> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2006742722")) {
            return (HashMap) iSurgeon.surgeon$dispatch("2006742722", new Object[]{this, map});
        }
        if (map == null) {
            map = new HashMap<>();
        }
        map.put("title", this.title);
        map.put("text", this.text);
        map.put("seal", this.seal);
        map.put("collected", this.collected);
        map.put("actionCode", this.actionCode);
        map.put("sellerId", this.sellerId);
        map.put("sellerMasterUserId", this.sellerMasterUserId);
        return map;
    }

    public RedPacketCard fromMap(Map<String, Object> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1657736696")) {
            return (RedPacketCard) iSurgeon.surgeon$dispatch("-1657736696", new Object[]{this, map});
        }
        if (map == null) {
            return null;
        }
        this.title = (String) map.get("title");
        this.text = (String) map.get("text");
        this.seal = (String) map.get("seal");
        this.collected = (String) map.get("collected");
        this.actionCode = (String) map.get("actionCode");
        this.sellerId = (String) map.get("sellerId");
        this.sellerMasterUserId = (String) map.get("sellerMasterUserId");
        return this;
    }
}
