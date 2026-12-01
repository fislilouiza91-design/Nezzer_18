package com.aliexpress.module.notification.agoo.pojo;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class AgooMsgExtra implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final long serialVersionUID = -8078260744631489211L;
    private Map<String, Serializable> bizModelMap = new HashMap();
    private JSONObject exts;
    private String trace;

    public Map<String, Serializable> getBizModelMap() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1790874014") ? (Map) iSurgeon.surgeon$dispatch("-1790874014", new Object[]{this}) : this.bizModelMap;
    }

    public JSONObject getExts() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1758136261") ? (JSONObject) iSurgeon.surgeon$dispatch("1758136261", new Object[]{this}) : this.exts;
    }

    public String getTrace() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1019234574") ? (String) iSurgeon.surgeon$dispatch("-1019234574", new Object[]{this}) : this.trace;
    }

    public void setBizModelMap(Map<String, Serializable> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1827734380")) {
            iSurgeon.surgeon$dispatch("1827734380", new Object[]{this, map});
        } else {
            this.bizModelMap = map;
        }
    }

    public void setExts(JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-826366985")) {
            iSurgeon.surgeon$dispatch("-826366985", new Object[]{this, jSONObject});
        } else {
            this.exts = jSONObject;
        }
    }

    public void setTrace(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "959866820")) {
            iSurgeon.surgeon$dispatch("959866820", new Object[]{this, str});
        } else {
            this.trace = str;
        }
    }
}
