package com.lazada.msg.ui.component.messageflow.message.sharecard;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import gn1.i;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class ShareContent implements i, Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public String androidUrl;
    public String content;
    public String fromAccountId;
    public String imgUrl;
    public String iosUrl;
    public String title;
    public String toAccountId;

    /* JADX INFO: renamed from: fromMap, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ i m160fromMap(Map map) {
        return fromMap((Map<String, Object>) map);
    }

    public HashMap<String, Object> toMap(HashMap<String, Object> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1609967166")) {
            return (HashMap) iSurgeon.surgeon$dispatch("-1609967166", new Object[]{this, map});
        }
        if (map == null) {
            map = new HashMap<>();
        }
        map.put("fromAccountId", this.fromAccountId);
        map.put("toAccountId", this.toAccountId);
        map.put("title", this.title);
        map.put("content", this.content);
        map.put("imgUrl", this.imgUrl);
        map.put("androidUrl", this.androidUrl);
        map.put("iosUrl", this.iosUrl);
        return map;
    }

    public ShareContent fromMap(Map<String, Object> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-624042224")) {
            return (ShareContent) iSurgeon.surgeon$dispatch("-624042224", new Object[]{this, map});
        }
        if (map == null) {
            return null;
        }
        this.fromAccountId = (String) map.get("fromAccountId");
        this.toAccountId = (String) map.get("toAccountId");
        this.title = (String) map.get("title");
        this.content = (String) map.get("content");
        this.imgUrl = (String) map.get("imgUrl");
        this.androidUrl = (String) map.get("androidUrl");
        this.iosUrl = (String) map.get("iosUrl");
        return this;
    }
}
