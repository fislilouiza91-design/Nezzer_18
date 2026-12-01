package com.taobao.message.ripple.network.batchsendmessage;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.process.interaction.utils.MonitorContants;
import com.taobao.tao.messagekit.base.network.MtopConnection;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ImMessageBatchSendImMessageRequest {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String API_NAME;
    private String VERSION = "1.0";
    private boolean NEED_ECODE = true;
    private boolean NEED_SESSION = true;
    private String imMessages = null;
    private long templateId = 0;

    public String getAPI_NAME() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1729848112") ? (String) iSurgeon.surgeon$dispatch("1729848112", new Object[]{this}) : this.API_NAME;
    }

    public String getImMessages() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-269493520") ? (String) iSurgeon.surgeon$dispatch("-269493520", new Object[]{this}) : this.imMessages;
    }

    public long getTemplateId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-486874913") ? ((Long) iSurgeon.surgeon$dispatch("-486874913", new Object[]{this})).longValue() : this.templateId;
    }

    public String getVERSION() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1745701842") ? (String) iSurgeon.surgeon$dispatch("-1745701842", new Object[]{this}) : this.VERSION;
    }

    public boolean isNEED_ECODE() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1164166789") ? ((Boolean) iSurgeon.surgeon$dispatch("1164166789", new Object[]{this})).booleanValue() : this.NEED_ECODE;
    }

    public boolean isNEED_SESSION() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1037793855") ? ((Boolean) iSurgeon.surgeon$dispatch("-1037793855", new Object[]{this})).booleanValue() : this.NEED_SESSION;
    }

    public void setAPI_NAME(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2091611218")) {
            iSurgeon.surgeon$dispatch("-2091611218", new Object[]{this, str});
        } else {
            this.API_NAME = str;
        }
    }

    public void setImMessages(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1874247954")) {
            iSurgeon.surgeon$dispatch("-1874247954", new Object[]{this, str});
        } else {
            this.imMessages = str;
        }
    }

    public void setNEED_ECODE(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1180539081")) {
            iSurgeon.surgeon$dispatch("1180539081", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.NEED_ECODE = z;
        }
    }

    public void setNEED_SESSION(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1355873395")) {
            iSurgeon.surgeon$dispatch("-1355873395", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.NEED_SESSION = z;
        }
    }

    public void setTemplateId(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1146624837")) {
            iSurgeon.surgeon$dispatch("1146624837", new Object[]{this, Long.valueOf(j)});
        } else {
            this.templateId = j;
        }
    }

    public void setVERSION(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "101564168")) {
            iSurgeon.surgeon$dispatch("101564168", new Object[]{this, str});
        } else {
            this.VERSION = str;
        }
    }

    public Map<String, Object> toRequestMap() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-104246815")) {
            return (Map) iSurgeon.surgeon$dispatch("-104246815", new Object[]{this});
        }
        HashMap map = new HashMap();
        map.put("apiVersion", this.VERSION);
        map.put(MonitorContants.MonitorConstantsCallName, this.API_NAME);
        map.put("needEcode", Boolean.valueOf(this.NEED_ECODE));
        map.put("needSession", Boolean.valueOf(this.NEED_SESSION));
        map.put("requestMode", MtopConnection.REQ_MODE_POST);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("imMessages", this.imMessages);
        jSONObject.put("templateId", Long.valueOf(this.templateId));
        map.put("requestData", jSONObject.toJSONString());
        return map;
    }
}
