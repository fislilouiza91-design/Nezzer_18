package com.taobao.message.sync.network.uploadlog;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.util.Env;
import com.taobao.process.interaction.utils.MonitorContants;
import com.taobao.tao.messagekit.base.network.MtopConnection;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class LogServiceUploadLogRequest {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String API_NAME;
    private String VERSION = "1.0";
    private boolean NEED_ECODE = true;
    private boolean NEED_SESSION = true;
    private String accessKey = Env.getMtopAccessKey();
    private String logList = null;
    private String accessToken = Env.getMtopAccessToken();

    public String getAPI_NAME() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "246940223") ? (String) iSurgeon.surgeon$dispatch("246940223", new Object[]{this}) : this.API_NAME;
    }

    public String getAccessKey() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1992595010") ? (String) iSurgeon.surgeon$dispatch("1992595010", new Object[]{this}) : this.accessKey;
    }

    public String getAccessToken() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2063424220") ? (String) iSurgeon.surgeon$dispatch("2063424220", new Object[]{this}) : this.accessToken;
    }

    public String getLogList() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2146218857") ? (String) iSurgeon.surgeon$dispatch("2146218857", new Object[]{this}) : this.logList;
    }

    public String getVERSION() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1808693055") ? (String) iSurgeon.surgeon$dispatch("1808693055", new Object[]{this}) : this.VERSION;
    }

    public boolean isNEED_ECODE() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1239835540") ? ((Boolean) iSurgeon.surgeon$dispatch("1239835540", new Object[]{this})).booleanValue() : this.NEED_ECODE;
    }

    public boolean isNEED_SESSION() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1334568176") ? ((Boolean) iSurgeon.surgeon$dispatch("-1334568176", new Object[]{this})).booleanValue() : this.NEED_SESSION;
    }

    public void setAPI_NAME(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-817115521")) {
            iSurgeon.surgeon$dispatch("-817115521", new Object[]{this, str});
        } else {
            this.API_NAME = str;
        }
    }

    public void setAccessKey(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-324301708")) {
            iSurgeon.surgeon$dispatch("-324301708", new Object[]{this, str});
        } else {
            this.accessKey = str;
        }
    }

    public void setAccessToken(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1536657434")) {
            iSurgeon.surgeon$dispatch("1536657434", new Object[]{this, str});
        } else {
            this.accessToken = str;
        }
    }

    public void setLogList(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "492021549")) {
            iSurgeon.surgeon$dispatch("492021549", new Object[]{this, str});
        } else {
            this.logList = str;
        }
    }

    public void setNEED_ECODE(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "883764760")) {
            iSurgeon.surgeon$dispatch("883764760", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.NEED_ECODE = z;
        }
    }

    public void setNEED_SESSION(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1206812956")) {
            iSurgeon.surgeon$dispatch("1206812956", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.NEED_SESSION = z;
        }
    }

    public void setVERSION(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1381343721")) {
            iSurgeon.surgeon$dispatch("-1381343721", new Object[]{this, str});
        } else {
            this.VERSION = str;
        }
    }

    public Map<String, Object> toRequestMap() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-959420240")) {
            return (Map) iSurgeon.surgeon$dispatch("-959420240", new Object[]{this});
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
        jSONObject.put("logList", this.logList);
        map.put("requestData", jSONObject.toJSONString());
        return map;
    }
}
