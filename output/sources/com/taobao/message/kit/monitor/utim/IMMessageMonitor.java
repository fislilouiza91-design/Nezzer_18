package com.taobao.message.kit.monitor.utim;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class IMMessageMonitor extends UTMonitorHeader {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public String from;
    public String fromAccountType;
    public String to;
    public String toAccountType;

    public IMMessageMonitor() {
        this.bizDomain = "imMsg";
    }

    private void initValue(String str) {
        JSONObject jSONObjectOptJSONObject;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1310120363")) {
            iSurgeon.surgeon$dispatch("1310120363", new Object[]{this, str});
            return;
        }
        try {
            JSONObject jSONObjectOptJSONObject2 = new JSONObject(str).optJSONObject("body");
            if (jSONObjectOptJSONObject2 == null || (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("typeData")) == null) {
                return;
            }
            JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject.optJSONObject("ext");
            if (jSONObjectOptJSONObject3 != null) {
                this.from = jSONObjectOptJSONObject3.optString("fromAccountId");
                this.to = jSONObjectOptJSONObject3.optString("routeAccountId");
                this.fromAccountType = jSONObjectOptJSONObject3.optString("fromAccountType");
                this.toAccountType = jSONObjectOptJSONObject3.optString("fromAccountType");
            }
            this.id = jSONObjectOptJSONObject.optString("mid");
        } catch (Exception e12) {
            e12.printStackTrace();
        }
    }

    @Override // com.taobao.message.kit.monitor.utim.UTMonitorHeader
    public Map<String, String> getMonitorMap() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1223186847")) {
            return (Map) iSurgeon.surgeon$dispatch("1223186847", new Object[]{this});
        }
        Map<String, String> monitorMap = super.getMonitorMap();
        monitorMap.put("from", this.from);
        monitorMap.put("to", this.to);
        monitorMap.put("fromAccountType", this.fromAccountType);
        monitorMap.put("toAccountType", this.toAccountType);
        monitorMap.put("idList", this.id);
        return monitorMap;
    }

    public IMMessageMonitor(String str) {
        this.bizDomain = "imMsg";
        initValue(str);
    }
}
