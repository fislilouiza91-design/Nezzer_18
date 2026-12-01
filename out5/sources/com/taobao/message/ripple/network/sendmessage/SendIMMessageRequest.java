package com.taobao.message.ripple.network.sendmessage;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.util.Env;
import com.taobao.process.interaction.utils.MonitorContants;
import com.taobao.tao.messagekit.base.network.MtopConnection;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class SendIMMessageRequest {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String API_NAME;
    private String bizUnique;
    private String content;
    private Map<String, String> ext;
    private Map<String, String> extraAttr;
    private Integer templateId;
    private String VERSION = "1.0";
    private boolean NEED_ECODE = true;
    private boolean NEED_SESSION = true;
    private String sessionId = null;
    private String accessKey = Env.getMtopAccessKey();
    private String accessToken = Env.getMtopAccessToken();

    public String getAPI_NAME() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-805255623") ? (String) iSurgeon.surgeon$dispatch("-805255623", new Object[]{this}) : this.API_NAME;
    }

    public String getAccessKey() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-560705144") ? (String) iSurgeon.surgeon$dispatch("-560705144", new Object[]{this}) : this.accessKey;
    }

    public String getAccessToken() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "768302242") ? (String) iSurgeon.surgeon$dispatch("768302242", new Object[]{this}) : this.accessToken;
    }

    public String getBizUnique() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1203644559") ? (String) iSurgeon.surgeon$dispatch("-1203644559", new Object[]{this}) : this.bizUnique;
    }

    public String getContent() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1926081242") ? (String) iSurgeon.surgeon$dispatch("-1926081242", new Object[]{this}) : this.content;
    }

    public Map<String, String> getExt() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1017855431") ? (Map) iSurgeon.surgeon$dispatch("1017855431", new Object[]{this}) : this.ext;
    }

    public Map<String, String> getExtraAttr() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1504391353") ? (Map) iSurgeon.surgeon$dispatch("-1504391353", new Object[]{this}) : this.extraAttr;
    }

    public String getSessionId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1569049986") ? (String) iSurgeon.surgeon$dispatch("-1569049986", new Object[]{this}) : this.sessionId;
    }

    public Integer getTemplateId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "745279401") ? (Integer) iSurgeon.surgeon$dispatch("745279401", new Object[]{this}) : this.templateId;
    }

    public String getVERSION() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1220561925") ? (String) iSurgeon.surgeon$dispatch("1220561925", new Object[]{this}) : this.VERSION;
    }

    public boolean isNEED_ECODE() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "639261582") ? ((Boolean) iSurgeon.surgeon$dispatch("639261582", new Object[]{this})).booleanValue() : this.NEED_ECODE;
    }

    public boolean isNEED_SESSION() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1334443146") ? ((Boolean) iSurgeon.surgeon$dispatch("1334443146", new Object[]{this})).booleanValue() : this.NEED_SESSION;
    }

    public void setAPI_NAME(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "924551621")) {
            iSurgeon.surgeon$dispatch("924551621", new Object[]{this, str});
        } else {
            this.API_NAME = str;
        }
    }

    public void setAccessKey(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2127772142")) {
            iSurgeon.surgeon$dispatch("2127772142", new Object[]{this, str});
        } else {
            this.accessKey = str;
        }
    }

    public void setAccessToken(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "42581780")) {
            iSurgeon.surgeon$dispatch("42581780", new Object[]{this, str});
        } else {
            this.accessToken = str;
        }
    }

    public void setBizUnique(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-623480539")) {
            iSurgeon.surgeon$dispatch("-623480539", new Object[]{this, str});
        } else {
            this.bizUnique = str;
        }
    }

    public void setContent(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1195229936")) {
            iSurgeon.surgeon$dispatch("-1195229936", new Object[]{this, str});
        } else {
            this.content = str;
        }
    }

    public void setExt(Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "546362535")) {
            iSurgeon.surgeon$dispatch("546362535", new Object[]{this, map});
        } else {
            this.ext = map;
        }
    }

    public void setExtraAttr(Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "605998119")) {
            iSurgeon.surgeon$dispatch("605998119", new Object[]{this, map});
        } else {
            this.extraAttr = map;
        }
    }

    public void setNEED_ECODE(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-742191214")) {
            iSurgeon.surgeon$dispatch("-742191214", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.NEED_ECODE = z;
        }
    }

    public void setNEED_SESSION(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2031217686")) {
            iSurgeon.surgeon$dispatch("2031217686", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.NEED_SESSION = z;
        }
    }

    public void setSessionId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "933853112")) {
            iSurgeon.surgeon$dispatch("933853112", new Object[]{this, str});
        } else {
            this.sessionId = str;
        }
    }

    public void setTemplateId(Integer num) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-374851775")) {
            iSurgeon.surgeon$dispatch("-374851775", new Object[]{this, num});
        } else {
            this.templateId = num;
        }
    }

    public void setVERSION(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1861427729")) {
            iSurgeon.surgeon$dispatch("1861427729", new Object[]{this, str});
        } else {
            this.VERSION = str;
        }
    }

    public Map<String, Object> toRequestMap() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1099817770")) {
            return (Map) iSurgeon.surgeon$dispatch("1099817770", new Object[]{this});
        }
        HashMap map = new HashMap();
        map.put("apiVersion", this.VERSION);
        map.put(MonitorContants.MonitorConstantsCallName, this.API_NAME);
        map.put("needEcode", Boolean.valueOf(this.NEED_ECODE));
        map.put("needSession", Boolean.valueOf(this.NEED_SESSION));
        map.put("requestMode", MtopConnection.REQ_MODE_POST);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("accessKey", this.accessKey);
        jSONObject.put("accessToken", this.accessToken);
        jSONObject.put("sessionId", this.sessionId);
        jSONObject.put("content", this.content);
        jSONObject.put("templateId", this.templateId);
        jSONObject.put("extraAttr", JSON.toJSONString(this.extraAttr));
        jSONObject.put("ext", JSON.toJSONString(this.ext));
        jSONObject.put("bizUnique", this.bizUnique);
        map.put("requestData", jSONObject.toJSONString());
        return map;
    }
}
