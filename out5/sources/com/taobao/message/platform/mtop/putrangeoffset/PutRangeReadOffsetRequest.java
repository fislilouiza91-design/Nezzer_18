package com.taobao.message.platform.mtop.putrangeoffset;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.util.Env;
import com.taobao.process.interaction.utils.MonitorContants;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class PutRangeReadOffsetRequest {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String API_NAME;
    private String VERSION = "1.0";
    private boolean NEED_ECODE = true;
    private boolean NEED_SESSION = true;
    private Map<String, Object> ext = null;
    private String accessKey = Env.getMtopAccessKey();
    private String sessionId = null;
    private String accessToken = Env.getMtopAccessToken();
    private long timestamp = 0;

    public String getAPI_NAME() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-151949200") ? (String) iSurgeon.surgeon$dispatch("-151949200", new Object[]{this}) : this.API_NAME;
    }

    public String getAccessKey() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1783042511") ? (String) iSurgeon.surgeon$dispatch("-1783042511", new Object[]{this}) : this.accessKey;
    }

    public String getAccessToken() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1371835637") ? (String) iSurgeon.surgeon$dispatch("-1371835637", new Object[]{this}) : this.accessToken;
    }

    public Map<String, Object> getExt() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1756819714") ? (Map) iSurgeon.surgeon$dispatch("-1756819714", new Object[]{this}) : this.ext;
    }

    public String getSessionId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1503579943") ? (String) iSurgeon.surgeon$dispatch("1503579943", new Object[]{this}) : this.sessionId;
    }

    public long getTimestamp() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1919226456") ? ((Long) iSurgeon.surgeon$dispatch("-1919226456", new Object[]{this})).longValue() : this.timestamp;
    }

    public String getVERSION() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1518730990") ? (String) iSurgeon.surgeon$dispatch("1518730990", new Object[]{this}) : this.VERSION;
    }

    public boolean isNEED_ECODE() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1266439109") ? ((Boolean) iSurgeon.surgeon$dispatch("1266439109", new Object[]{this})).booleanValue() : this.NEED_ECODE;
    }

    public boolean isNEED_SESSION() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1538342143") ? ((Boolean) iSurgeon.surgeon$dispatch("-1538342143", new Object[]{this})).booleanValue() : this.NEED_SESSION;
    }

    public void setAPI_NAME(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-297785746")) {
            iSurgeon.surgeon$dispatch("-297785746", new Object[]{this, str});
        } else {
            this.API_NAME = str;
        }
    }

    public void setAccessKey(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1404947867")) {
            iSurgeon.surgeon$dispatch("-1404947867", new Object[]{this, str});
        } else {
            this.accessKey = str;
        }
    }

    public void setAccessToken(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1877183029")) {
            iSurgeon.surgeon$dispatch("-1877183029", new Object[]{this, str});
        } else {
            this.accessToken = str;
        }
    }

    public void setExt(Map<String, Object> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "430778960")) {
            iSurgeon.surgeon$dispatch("430778960", new Object[]{this, map});
        } else {
            this.ext = map;
        }
    }

    public void setNEED_ECODE(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "679990793")) {
            iSurgeon.surgeon$dispatch("679990793", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.NEED_ECODE = z;
        }
    }

    public void setNEED_SESSION(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1346441011")) {
            iSurgeon.surgeon$dispatch("-1346441011", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.NEED_SESSION = z;
        }
    }

    public void setSessionId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1696100399")) {
            iSurgeon.surgeon$dispatch("1696100399", new Object[]{this, str});
        } else {
            this.sessionId = str;
        }
    }

    public void setTimestamp(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1197890044")) {
            iSurgeon.surgeon$dispatch("-1197890044", new Object[]{this, Long.valueOf(j)});
        } else {
            this.timestamp = j;
        }
    }

    public void setVERSION(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1780233144")) {
            iSurgeon.surgeon$dispatch("-1780233144", new Object[]{this, str});
        } else {
            this.VERSION = str;
        }
    }

    public Map<String, Object> toRequestMap() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-968773855")) {
            return (Map) iSurgeon.surgeon$dispatch("-968773855", new Object[]{this});
        }
        HashMap map = new HashMap();
        map.put("apiVersion", this.VERSION);
        map.put(MonitorContants.MonitorConstantsCallName, this.API_NAME);
        map.put("needEcode", Boolean.valueOf(this.NEED_ECODE));
        map.put("needSession", Boolean.valueOf(this.NEED_SESSION));
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("accessKey", this.accessKey);
        jSONObject.put("accessToken", this.accessToken);
        jSONObject.put("ext", JSON.toJSONString(this.ext));
        jSONObject.put("sessionId", this.sessionId);
        jSONObject.put("timestamp", Long.valueOf(this.timestamp));
        map.put("requestData", jSONObject.toJSONString());
        return map;
    }
}
