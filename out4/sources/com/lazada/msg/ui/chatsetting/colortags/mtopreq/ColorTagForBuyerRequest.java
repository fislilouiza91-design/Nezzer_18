package com.lazada.msg.ui.chatsetting.colortags.mtopreq;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.huawei.hms.support.feature.result.CommonConstant;
import com.iap.ac.android.rpc.constant.BodyFields;
import java.util.HashMap;
import java.util.Map;
import sx1.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class ColorTagForBuyerRequest implements a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String accessKey;
    private String accessToken;
    private String addTagCode;
    private String delTagCode;
    private String sessionId;
    private String API_NAME = "";
    private String VERSION = "1.0";
    private boolean NEED_ECODE = true;
    private boolean NEED_SESSION = true;

    public String getAPI_NAME() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-928643529") ? (String) iSurgeon.surgeon$dispatch("-928643529", new Object[]{this}) : this.API_NAME;
    }

    public String getAccessKey() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-90762934") ? (String) iSurgeon.surgeon$dispatch("-90762934", new Object[]{this}) : this.accessKey;
    }

    public String getAccessToken() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1411199972") ? (String) iSurgeon.surgeon$dispatch("1411199972", new Object[]{this}) : this.accessToken;
    }

    public String getVERSION() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1970006969") ? (String) iSurgeon.surgeon$dispatch("-1970006969", new Object[]{this}) : this.VERSION;
    }

    public boolean isNEED_ECODE() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1770739596") ? ((Boolean) iSurgeon.surgeon$dispatch("1770739596", new Object[]{this})).booleanValue() : this.NEED_ECODE;
    }

    public boolean isNEED_SESSION() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2058088712") ? ((Boolean) iSurgeon.surgeon$dispatch("2058088712", new Object[]{this})).booleanValue() : this.NEED_SESSION;
    }

    public void setAPI_NAME(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1394493831")) {
            iSurgeon.surgeon$dispatch("1394493831", new Object[]{this, str});
        } else {
            this.API_NAME = str;
        }
    }

    public void setAccessKey(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-483888532")) {
            iSurgeon.surgeon$dispatch("-483888532", new Object[]{this, str});
        } else {
            this.accessKey = str;
        }
    }

    public void setAccessToken(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1502425070")) {
            iSurgeon.surgeon$dispatch("-1502425070", new Object[]{this, str});
        } else {
            this.accessToken = str;
        }
    }

    public void setAddTagCode(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1049442833")) {
            iSurgeon.surgeon$dispatch("1049442833", new Object[]{this, str});
        } else {
            this.addTagCode = str;
        }
    }

    public void setDelTagCode(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-931962245")) {
            iSurgeon.surgeon$dispatch("-931962245", new Object[]{this, str});
        } else {
            this.delTagCode = str;
        }
    }

    public void setNEED_ECODE(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-18545648")) {
            iSurgeon.surgeon$dispatch("-18545648", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.NEED_ECODE = z;
        }
    }

    public void setNEED_SESSION(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1669904660")) {
            iSurgeon.surgeon$dispatch("1669904660", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.NEED_SESSION = z;
        }
    }

    public void setSessionId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1677807562")) {
            iSurgeon.surgeon$dispatch("-1677807562", new Object[]{this, str});
        } else {
            this.sessionId = str;
        }
    }

    public void setVERSION(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1738039823")) {
            iSurgeon.surgeon$dispatch("1738039823", new Object[]{this, str});
        } else {
            this.VERSION = str;
        }
    }

    public Map<String, Object> toRequestMap() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "165612200")) {
            return (Map) iSurgeon.surgeon$dispatch("165612200", new Object[]{this});
        }
        HashMap map = new HashMap();
        map.put("apiVersion", this.VERSION);
        map.put("apiName", this.API_NAME);
        map.put("needEcode", Boolean.valueOf(this.NEED_ECODE));
        map.put("needSession", Boolean.valueOf(this.NEED_SESSION));
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("accessKey", this.accessKey);
        jSONObject.put(CommonConstant.KEY_ACCESS_TOKEN, this.accessToken);
        jSONObject.put("sessionId", this.sessionId);
        jSONObject.put("addTagCode", this.addTagCode);
        jSONObject.put("delTagCode", this.delTagCode);
        map.put(BodyFields.REQUEST_DATA, jSONObject.toJSONString());
        return map;
    }
}
